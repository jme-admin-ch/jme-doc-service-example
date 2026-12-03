package ch.admin.bit.jeap.jme.doc.stub.reactionobserver;

import ch.admin.bit.jeap.jme.doc.stub.fixture.Landscape;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * The reactions of the landscape, as the one graph of everything the reaction observer has seen.
 * <p>
 * <b>One graph, whole.</b> The observer serves the complete graph of its environment, and the doc service cuts
 * the views of a system, a component and a message out of it itself. A message that triggers two reactions is
 * one node with two edges out of it, which is the whole point of drawing a graph rather than a list.
 * <p>
 * <b>One reaction node per observed reaction.</b> A reaction has exactly one trigger, so a component that
 * reacts to two messages is two reactions, and the doc service refuses a graph in which one has two.
 * <p>
 * Node ids are handed out for this graph, which is what the observer does too: they address the nodes of the
 * payload they are in and nothing beyond it.
 */
@Component
class ReactionGraphs {

    /** The interface type of a message the landscape gives no kind. */
    private static final String EVENT = "event";

    private final Landscape landscape;

    ReactionGraphs(Landscape landscape) {
        this.landscape = landscape;
    }

    /** Everything that was observed, which is an empty graph where nothing was. */
    ReactionGraphDtos.GraphDto complete() {
        GraphBuilder graph = new GraphBuilder(interfaceTypes());
        for (Landscape.ObservedReaction reaction : landscape.reactions()) {
            String trigger = graph.message(reaction.messageType(), reaction.variant());
            String reacted = graph.reaction(reaction.system(), reaction.component(), reaction.observed());
            graph.triggered(trigger, reacted);
            for (String published : reaction.publishes()) {
                graph.published(reacted, graph.message(published, null));
            }
        }
        return graph.build();
    }

    /**
     * The kind of every message the landscape defines, in the observer's spelling. The landscape says
     * {@code EVENT} or {@code COMMAND}; the observer names the interface type in lower case.
     */
    private Map<String, String> interfaceTypes() {
        Map<String, String> kinds = new HashMap<>();
        for (Landscape.DocumentedSystem system : landscape.systems()) {
            for (Landscape.Message message : system.messages()) {
                kinds.put(message.name(), message.kind() == null ? EVENT : message.kind().toLowerCase(Locale.ROOT));
            }
        }
        return kinds;
    }

    private static String fqnOf(String messageType, String variant) {
        return variant == null || variant.isBlank() ? messageType : messageType + "/" + variant;
    }

    /** Collects the nodes and edges of the graph, giving each message node an id once. */
    private static final class GraphBuilder {

        private final Map<String, String> interfaceTypes;
        private final Map<String, String> messageIds = new LinkedHashMap<>();
        private final List<ReactionGraphDtos.NodeDto> nodes = new ArrayList<>();
        private final List<ReactionGraphDtos.EdgeDto> edges = new ArrayList<>();
        private long lastId;

        GraphBuilder(Map<String, String> interfaceTypes) {
            this.interfaceTypes = interfaceTypes;
        }

        String message(String messageType, String variant) {
            return messageIds.computeIfAbsent(fqnOf(messageType, variant), fqn -> {
                String id = "I" + (++lastId);
                String interfaceType = interfaceTypes.getOrDefault(messageType, EVENT);
                nodes.add(new ReactionGraphDtos.MessageNodeDto(id, interfaceType, fqn, messageType, variant));
                return id;
            });
        }

        String reaction(String system, String component, Integer observed) {
            String id = "R" + (++lastId);
            nodes.add(new ReactionGraphDtos.ReactionNodeDto(id, system, component, observed == null ? 0 : observed));
            return id;
        }

        void triggered(String message, String reaction) {
            edges.add(ReactionGraphDtos.EdgeDto.triggered(message, reaction));
        }

        void published(String reaction, String message) {
            edges.add(ReactionGraphDtos.EdgeDto.published(reaction, message));
        }

        ReactionGraphDtos.GraphDto build() {
            return new ReactionGraphDtos.GraphDto(List.copyOf(nodes), List.copyOf(edges));
        }
    }
}
