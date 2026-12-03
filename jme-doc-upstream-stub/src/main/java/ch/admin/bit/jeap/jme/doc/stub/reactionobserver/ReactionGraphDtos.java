package ch.admin.bit.jeap.jme.doc.stub.reactionobserver;

import java.util.List;

/**
 * The payload of the reaction observer's graph API in its second version, as far as the doc service reads it.
 * <p>
 * <b>The field names are the observer's own</b>, discriminator included: its nodes carry {@code nodeType} and
 * its edges {@code edgeType}, and a consumer reads the polymorphism by hand off that field. A stub that
 * spelled a field differently would be a stub that passes where the real observer would not.
 * <p>
 * <b>The discriminator is a component of the record</b> rather than a method answering a constant, because
 * what is serialized of a record is its components - a kind that is only a method is a kind that never
 * reaches the wire, and every node would then be rejected as one of a kind nobody knows.
 * <p>
 * <b>Ids are strings, and every edge names its two ends the same way.</b> The first version addressed nodes by
 * number and named the reaction end of an edge differently from the message end; the second one addresses any
 * node by an opaque id, because a reaction can also follow another reaction and not only a message.
 * <p>
 * Only the node and edge kinds the doc service reads are here: what is not read is not stubbed.
 */
final class ReactionGraphDtos {

    static final String MESSAGE = "MESSAGE";
    static final String REACTION = "REACTION";
    static final String TRIGGER = "TRIGGER";
    static final String ACTION = "ACTION";
    /** What the observer saw a reaction doing, as far as the stub's landscape knows it: nothing superseded it. */
    static final String ACTIVE = "ACTIVE";

    private ReactionGraphDtos() {
    }

    /** The graph with the fingerprint of its content, which is what the graph resource answers. */
    record GraphWithFingerprintDto(GraphDto graph, String fingerprint) {
    }

    record GraphDto(List<NodeDto> nodes, List<EdgeDto> edges) {
    }

    sealed interface NodeDto permits MessageNodeDto, ReactionNodeDto {
    }

    /**
     * A message that was seen arriving, with its variant where it has one.
     *
     * @param interfaceType what kind of interface the message is, in lower case: {@code event} or {@code command}
     * @param fqn           how the observer names the message: its type, followed by {@code /variant} where it has one
     */
    record MessageNodeDto(String nodeType, String id, String interfaceType, String fqn, String messageType,
                          String variant) implements NodeDto {

        MessageNodeDto(String id, String interfaceType, String fqn, String messageType, String variant) {
            this(MESSAGE, id, interfaceType, fqn, messageType, variant);
        }
    }

    /**
     * A component that was seen reacting.
     *
     * @param system the system the reaction was published under
     * @param median how often it was seen reacting per day, which is what a runtime view's table shows
     */
    record ReactionNodeDto(String nodeType, String id, String system, String component, int median,
                           String status) implements NodeDto {

        ReactionNodeDto(String id, String system, String component, int median) {
            this(REACTION, id, system, component, median, ACTIVE);
        }
    }

    /**
     * An edge of the graph: a message triggering a reaction ({@code TRIGGER}), or a reaction publishing a message
     * in answer ({@code ACTION}).
     */
    record EdgeDto(String edgeType, String sourceId, String targetId) {

        static EdgeDto triggered(String messageId, String reactionId) {
            return new EdgeDto(TRIGGER, messageId, reactionId);
        }

        static EdgeDto published(String reactionId, String messageId) {
            return new EdgeDto(ACTION, reactionId, messageId);
        }
    }
}
