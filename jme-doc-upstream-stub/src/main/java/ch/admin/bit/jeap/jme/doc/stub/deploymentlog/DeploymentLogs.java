package ch.admin.bit.jeap.jme.doc.stub.deploymentlog;

import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.ChangelogDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.ComponentFlowsDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.ComponentStateDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.CurrentStateDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.DeploymentDayDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.DeploymentPayloadDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.DeploymentUnitDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.EnvironmentDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.EnvironmentStateDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.EnvironmentsDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.FlowDeploymentDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.JiraIssueDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.JiraIssueRefDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.JiraProjectIssuesDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.LatestDeploymentDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.LinkDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.RemedyChangeDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.StatusDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.TargetDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.VersionDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.VersionFlowDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.VersionFlowsDto;
import ch.admin.bit.jeap.jme.doc.stub.fixture.DeploymentLogFixture;
import ch.admin.bit.jeap.jme.doc.stub.fixture.Landscape;
import ch.admin.bit.jeap.jme.doc.stub.http.ConditionalAnswers;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * The Deployment Log Service's records, computed from {@link DeploymentLogFixture} over the components of the
 * {@link Landscape}.
 * <p>
 * <b>The deployments are numbered</b> per component and environment in the order they started, as
 * {@code <component>-<environment>-<number>}. Each one is compared with the previous one there: the first is
 * {@code FIRST}, a new version {@code NEW}, the same version again {@code REPEATED}, and a repetition after a
 * failure is staged as a {@code RETRY}.
 * <p>
 * <b>The current state</b> of a component on an environment is its latest successful deployment there, and it
 * is marked the way the Deployment Log Service marks it: only the non-development environments are compared,
 * {@code CONSISTENT} where they all run the same version, and otherwise each against the next one - missing
 * there, or a lower version there. <b>The latency</b> of a version is the time from its first successful
 * deployment on the first environment to its first successful one on the last.
 * <p>
 * Everything is computed per request from the current day, so the days move with the calendar and a tag
 * changes at most once a day.
 */
@Component
class DeploymentLogs {

    /** The zone the Deployment Log Service writes its times in, and counts its days in. */
    static final ZoneId ZONE = ZoneId.of("Europe/Zurich");

    private static final Set<String> STATES = Set.of("SUCCESS", "FAILURE", "CANCELLED");
    private static final Pattern ISSUE_KEY = Pattern.compile("[A-Z][A-Z0-9_]*-\\d+");
    private static final List<String> FINAL_ENVIRONMENTS = List.of("PROD");

    private final Landscape landscape;
    private final DeploymentLogFixture fixture;
    private final ConditionalAnswers answers;

    DeploymentLogs(Landscape landscape, DeploymentLogFixture fixture, ConditionalAnswers answers) {
        this.landscape = landscape;
        this.fixture = fixture;
        this.answers = answers;
        check();
    }

    EnvironmentsDto environments() {
        List<DeploymentLogFixture.Environment> environments = fixture.environments();
        List<EnvironmentDto> dtos = new ArrayList<>();
        for (int order = 0; order < environments.size(); order++) {
            DeploymentLogFixture.Environment environment = environments.get(order);
            dtos.add(new EnvironmentDto(environment.name(), order, environment.development(),
                    environment.productive()));
        }
        return new EnvironmentsDto(dtos, environments.getFirst().name(), environments.getLast().name());
    }

    /** Every system of the landscape, by name. */
    List<Landscape.DocumentedSystem> systems() {
        return landscape.systems().stream()
                .sorted(Comparator.comparing(Landscape.DocumentedSystem::name))
                .toList();
    }

    Optional<Landscape.DocumentedSystem> system(String name) {
        return landscape.find(name);
    }

    CurrentStateDto currentState(Landscape.DocumentedSystem system) {
        List<Recorded> recorded = recorded();
        List<ComponentStateDto> components = componentsOf(system).stream()
                .map(component -> componentState(component, recorded))
                .toList();
        return new CurrentStateDto(system.name(), components);
    }

    VersionFlowsDto versionFlows(Landscape.DocumentedSystem system) {
        List<Recorded> recorded = recorded();
        List<ComponentFlowsDto> components = componentsOf(system).stream()
                .map(component -> new ComponentFlowsDto(component, versionFlows(component, recorded)))
                .toList();
        return new VersionFlowsDto(system.name(), components);
    }

    /** Every day a deployment started on, with its deployments in order. */
    Map<LocalDate, DeploymentDayDto> days() {
        Map<LocalDate, List<DeploymentPayloadDto>> byDay = new TreeMap<>();
        for (Recorded deployment : recorded()) {
            byDay.computeIfAbsent(deployment.startedAt().toLocalDate(), day -> new ArrayList<>())
                    .add(payloadOf(deployment));
        }
        Map<LocalDate, DeploymentDayDto> days = new LinkedHashMap<>();
        byDay.forEach((day, deployments) -> days.put(day, new DeploymentDayDto(day, List.copyOf(deployments))));
        return days;
    }

    Optional<DeploymentPayloadDto> deployment(String externalId) {
        return recorded().stream()
                .filter(deployment -> deployment.externalId().equals(externalId))
                .findFirst()
                .map(this::payloadOf);
    }

    /** Every Jira project an issue of a changelog belongs to, by key. */
    List<String> jiraProjects() {
        return issues(recorded()).keySet().stream()
                .map(DeploymentLogs::projectOf)
                .distinct()
                .sorted()
                .toList();
    }

    /** The issues of a project, matched ignoring case as the Deployment Log Service does. */
    Optional<JiraProjectIssuesDto> jiraIssues(String project) {
        String key = project.toUpperCase(Locale.ROOT);
        Map<String, List<Recorded>> issues = issues(recorded());
        List<JiraIssueDto> ofProject = issues.entrySet().stream()
                .filter(issue -> projectOf(issue.getKey()).equals(key))
                .sorted(Comparator.comparingInt(issue -> numberOf(issue.getKey())))
                .map(issue -> jiraIssue(issue.getKey(), issue.getValue()))
                .toList();
        return ofProject.isEmpty() ? Optional.empty() : Optional.of(new JiraProjectIssuesDto(key, ofProject));
    }

    private ComponentStateDto componentState(String component, List<Recorded> recorded) {
        List<DeploymentLogFixture.Environment> environments = fixture.environments();
        List<Recorded> deployed = environments.stream()
                .map(environment -> recorded.stream()
                        .filter(deployment -> deployment.component().equals(component)
                                              && deployment.environment().equals(environment.name())
                                              && deployment.succeeded())
                        .reduce((earlier, later) -> later)
                        .orElse(null))
                .toList();
        List<String> markings = driftMarkings(deployed);
        List<EnvironmentStateDto> cells = new ArrayList<>();
        for (int index = 0; index < environments.size(); index++) {
            Recorded deployment = deployed.get(index);
            if (deployment != null) {
                cells.add(new EnvironmentStateDto(deployment.environment(), deployment.version(),
                        timeOf(deployment.startedAt()), deployment.externalId(), markings.get(index)));
            }
        }
        return new ComponentStateDto(component, true, cells);
    }

    /** The markings of the Deployment Log Service's {@code DriftCalculator}, per environment in staging order. */
    private List<String> driftMarkings(List<Recorded> deployed) {
        List<DeploymentLogFixture.Environment> environments = fixture.environments();
        List<String> markings = new ArrayList<>(Collections.nCopies(environments.size(), "NONE"));
        List<Integer> compared = new ArrayList<>();
        for (int index = 0; index < environments.size(); index++) {
            if (!environments.get(index).development()) {
                compared.add(index);
            }
        }
        List<String> versions = compared.stream()
                .map(index -> deployed.get(index) == null ? null : deployed.get(index).version())
                .toList();
        boolean anyDeployed = versions.stream().anyMatch(Objects::nonNull);
        if (anyDeployed && versions.stream().distinct().count() <= 1) {
            compared.forEach(index -> markings.set(index, "CONSISTENT"));
            return markings;
        }
        for (int position = 0; position + 1 < compared.size(); position++) {
            String actual = versions.get(position);
            String next = versions.get(position + 1);
            String marking;
            if (actual == null) {
                marking = "NONE";
            } else if (next == null) {
                marking = "MISSING_NEXT_STAGE";
            } else {
                marking = compareVersions(next, actual) < 0 ? "LOWER_NEXT_STAGE" : "NONE";
            }
            markings.set(compared.get(position), marking);
        }
        return markings;
    }

    private List<VersionFlowDto> versionFlows(String component, List<Recorded> recorded) {
        Map<String, List<Recorded>> byVersion = new LinkedHashMap<>();
        recorded.stream()
                .filter(deployment -> deployment.component().equals(component))
                .forEach(deployment -> byVersion.computeIfAbsent(deployment.version(), version -> new ArrayList<>())
                        .add(deployment));
        String start = fixture.environments().getFirst().name();
        String end = fixture.environments().getLast().name();
        return byVersion.entrySet().stream()
                .sorted(Comparator.<Map.Entry<String, List<Recorded>>, ZonedDateTime>comparing(
                                version -> version.getValue().getLast().startedAt(), Comparator.reverseOrder())
                        .thenComparing(Map.Entry::getKey))
                .map(version -> {
                    List<Recorded> deployments = version.getValue();
                    List<FlowDeploymentDto> latestFirst = deployments.reversed().stream()
                            .map(deployment -> new FlowDeploymentDto(deployment.externalId(),
                                    deployment.environment(), timeOf(deployment.startedAt()), deployment.state(),
                                    deployment.stagingType(), FINAL_ENVIRONMENTS))
                            .toList();
                    return new VersionFlowDto(version.getKey(), timeOf(deployments.getLast().startedAt()),
                            latency(deployments, start, end), issueRefsOf(deployments.getFirst()), latestFirst);
                })
                .toList();
    }

    private static String latency(List<Recorded> deployments, String start, String end) {
        Optional<ZonedDateTime> onStart = firstSuccessOn(deployments, start);
        Optional<ZonedDateTime> onEnd = firstSuccessOn(deployments, end);
        return onStart.isPresent() && onEnd.isPresent()
                ? Duration.between(onStart.get(), onEnd.get()).toString()
                : null;
    }

    private static Optional<ZonedDateTime> firstSuccessOn(List<Recorded> deployments, String environment) {
        return deployments.stream()
                .filter(deployment -> deployment.environment().equals(environment) && deployment.succeeded())
                .map(Recorded::startedAt)
                .findFirst();
    }

    private JiraIssueDto jiraIssue(String key, List<Recorded> deployments) {
        Integer reached = deployments.stream()
                .filter(Recorded::succeeded)
                .map(Recorded::stagingOrder)
                .max(Comparator.naturalOrder())
                .orElse(null);
        Integer failedHigher = deployments.stream()
                .filter(deployment -> "FAILURE".equals(deployment.state()))
                .map(Recorded::stagingOrder)
                .filter(order -> reached == null || order > reached)
                .max(Comparator.naturalOrder())
                .orElse(null);
        Recorded latest = deployments.getLast();
        return new JiraIssueDto(key, issueUrlOf(key), new StatusDto(environmentAt(reached),
                environmentAt(failedHigher)),
                new LatestDeploymentDto(latest.externalId(), timeOf(latest.startedAt())),
                deployments.stream().map(Recorded::externalId).toList());
    }

    private String environmentAt(Integer stagingOrder) {
        return stagingOrder == null ? null : fixture.environments().get(stagingOrder).name();
    }

    private DeploymentPayloadDto payloadOf(Recorded deployment) {
        String component = deployment.component();
        String version = deployment.version();
        boolean productive = fixture.environments().get(deployment.stagingOrder()).productive();
        DeploymentPayloadDto payload = new DeploymentPayloadDto(
                deployment.externalId(),
                "DEPLOYMENT",
                deployment.state(),
                deployment.message(),
                timeOf(deployment.startedAt()),
                timeOf(deployment.startedAt().plusMinutes(4)),
                "jme-deploy-pipeline",
                deployment.system(),
                component,
                deployment.environment(),
                deployment.sequence(),
                List.of("CODE"),
                deployment.stagingType(),
                FINAL_ENVIRONMENTS,
                new VersionDto(version, timeOf(deployment.committedAt()),
                        "https://git.example.com/" + deployment.system() + "/" + component,
                        new DeploymentUnitDto("DOCKER_IMAGE", "registry.example.com/" + component + ":" + version,
                                "https://registry.example.com")),
                new TargetDto("CLUSTER", "https://console.example.com/" + deployment.environment().toLowerCase(Locale.ROOT),
                        "namespace: " + deployment.system() + "-" + deployment.environment().toLowerCase(Locale.ROOT)),
                productive ? remedyChangeOf(deployment) : null,
                List.of(new LinkDto("Pipeline Run",
                        "https://ci.example.com/" + component + "/runs/" + deployment.externalId())),
                Map.of(),
                List.of(),
                List.of(new LinkDto("Build", "https://ci.example.com/" + component + "/builds/" + version)),
                new ChangelogDto(null, deployment.comparedToVersion(), issueRefsOf(deployment)),
                null);
        return payload.withEtag(answers.bodyTagOf(payload));
    }

    private static RemedyChangeDto remedyChangeOf(Recorded deployment) {
        String id = "CRQ%012d".formatted(Math.abs(deployment.externalId().hashCode()));
        return new RemedyChangeDto(id, "https://remedy.example.com/" + id);
    }

    private List<JiraIssueRefDto> issueRefsOf(Recorded deployment) {
        return deployment.jiraIssues().stream()
                .map(key -> new JiraIssueRefDto(key, issueUrlOf(key)))
                .toList();
    }

    private String issueUrlOf(String key) {
        return fixture.jiraUrl() + key;
    }

    /** Every issue a changelog names, with the deployments naming it, oldest first. */
    private static Map<String, List<Recorded>> issues(List<Recorded> recorded) {
        Map<String, List<Recorded>> issues = new TreeMap<>();
        for (Recorded deployment : recorded) {
            for (String key : deployment.jiraIssues()) {
                issues.computeIfAbsent(key, issue -> new ArrayList<>()).add(deployment);
            }
        }
        return issues;
    }

    private static String projectOf(String issueKey) {
        return issueKey.substring(0, issueKey.lastIndexOf('-'));
    }

    private static int numberOf(String issueKey) {
        return Integer.parseInt(issueKey.substring(issueKey.lastIndexOf('-') + 1));
    }

    /** The components of a system, by name. */
    private static List<String> componentsOf(Landscape.DocumentedSystem system) {
        return system.components().stream().map(Landscape.DocumentedComponent::name).sorted().toList();
    }

    /**
     * Every deployment of the fixture as the Deployment Log Service recorded it, in the order they started,
     * dated back from the current day.
     */
    List<Recorded> recorded() {
        LocalDate today = LocalDate.now(ZONE);
        List<Planned> planned = new ArrayList<>();
        Map<String, ZonedDateTime> firstOfVersion = new HashMap<>();
        for (DeploymentLogFixture.DeployedComponent component : fixture.components()) {
            for (DeploymentLogFixture.Version version : component.versions()) {
                for (DeploymentLogFixture.Deployment deployment : version.deployments()) {
                    ZonedDateTime startedAt = today.minusDays(deployment.daysAgo()).atTime(deployment.at())
                            .atZone(ZONE);
                    planned.add(new Planned(component.name(), version, deployment, startedAt));
                    firstOfVersion.merge(component.name() + "@" + version.name(), startedAt,
                            (one, other) -> one.isBefore(other) ? one : other);
                }
            }
        }
        planned.sort(Comparator.comparing(Planned::startedAt)
                .thenComparing(Planned::component)
                .thenComparing(deployment -> deployment.deployment().environment()));

        Map<String, Integer> counts = new HashMap<>();
        Map<String, Recorded> previous = new HashMap<>();
        Map<String, String> lastSucceeded = new HashMap<>();
        List<Recorded> recorded = new ArrayList<>();
        for (Planned deployment : planned) {
            String environment = deployment.deployment().environment();
            String place = deployment.component() + "@" + environment;
            String version = deployment.version().name();
            int number = counts.merge(place, 1, Integer::sum);
            Recorded before = previous.get(place);
            String sequence = before == null ? "FIRST" : before.version().equals(version) ? "REPEATED" : "NEW";
            String stagingType = before != null && before.version().equals(version) && !before.succeeded()
                    ? "RETRY" : "NEW";
            Recorded current = new Recorded(
                    deployment.component() + "-" + environment + "-" + number,
                    ownerOf(deployment.component()),
                    deployment.component(),
                    version,
                    deployment.version().jiraIssues(),
                    environment,
                    stagingOrderOf(environment),
                    deployment.startedAt(),
                    firstOfVersion.get(deployment.component() + "@" + version).minusHours(2),
                    deployment.deployment().state(),
                    deployment.deployment().message(),
                    sequence,
                    stagingType,
                    lastSucceeded.get(place));
            recorded.add(current);
            previous.put(place, current);
            if (current.succeeded()) {
                lastSucceeded.put(place, version);
            }
        }
        return List.copyOf(recorded);
    }

    private String ownerOf(String component) {
        return landscape.systems().stream()
                .filter(system -> system.components().stream().anyMatch(c -> c.name().equals(component)))
                .map(Landscape.DocumentedSystem::name)
                .findFirst()
                .orElseThrow();
    }

    private int stagingOrderOf(String environment) {
        List<DeploymentLogFixture.Environment> environments = fixture.environments();
        for (int order = 0; order < environments.size(); order++) {
            if (environments.get(order).name().equals(environment)) {
                return order;
            }
        }
        throw new IllegalStateException("No environment " + environment);
    }

    private static String timeOf(ZonedDateTime time) {
        return time.toOffsetDateTime().format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }

    /** Compares dotted version numbers part by part, numerically where both parts are numbers. */
    static int compareVersions(String one, String other) {
        String[] ones = one.split("\\.");
        String[] others = other.split("\\.");
        for (int index = 0; index < Math.max(ones.length, others.length); index++) {
            String a = index < ones.length ? ones[index] : "0";
            String b = index < others.length ? others[index] : "0";
            int compared = a.matches("\\d+") && b.matches("\\d+")
                    ? Long.compare(Long.parseLong(a), Long.parseLong(b))
                    : a.compareTo(b);
            if (compared != 0) {
                return compared;
            }
        }
        return 0;
    }

    /**
     * A fixture that names a component the landscape does not hold, or an environment it does not list, would
     * document deployments of nothing - so the stub refuses to start with one, like the governance fixture.
     */
    private void check() {
        if (fixture.environments().isEmpty()) {
            throw new IllegalStateException("stub.deployment-log.environments lists no environment.");
        }
        Set<String> environments = fixture.environments().stream()
                .map(DeploymentLogFixture.Environment::name)
                .collect(Collectors.toCollection(TreeSet::new));
        for (DeploymentLogFixture.DeployedComponent component : fixture.components()) {
            ownerOfOrFail(component.name());
            for (DeploymentLogFixture.Version version : component.versions()) {
                for (String key : version.jiraIssues()) {
                    if (!ISSUE_KEY.matcher(key).matches()) {
                        throw new IllegalStateException("'%s' of %s %s is no Jira issue key."
                                .formatted(key, component.name(), version.name()));
                    }
                }
                for (DeploymentLogFixture.Deployment deployment : version.deployments()) {
                    if (!environments.contains(deployment.environment())) {
                        throw new IllegalStateException("%s %s is deployed to %s, which is not one of %s."
                                .formatted(component.name(), version.name(), deployment.environment(),
                                        environments));
                    }
                    if (!STATES.contains(deployment.state())) {
                        throw new IllegalStateException("%s %s on %s ended %s, which is not one of %s."
                                .formatted(component.name(), version.name(), deployment.environment(),
                                        deployment.state(), STATES));
                    }
                    if (deployment.daysAgo() < 1 || deployment.at() == null) {
                        throw new IllegalStateException(("%s %s on %s needs days-ago of at least 1 and a time: a "
                                + "deployment of the current day could lie in the future.")
                                .formatted(component.name(), version.name(), deployment.environment()));
                    }
                }
            }
        }
    }

    private void ownerOfOrFail(String component) {
        boolean known = landscape.systems().stream()
                .anyMatch(system -> system.components().stream().anyMatch(c -> c.name().equals(component)));
        if (!known) {
            throw new IllegalStateException(
                    "The deployment log names the component %s, which landscape.yml does not hold."
                            .formatted(component));
        }
    }

    private record Planned(String component, DeploymentLogFixture.Version version,
                           DeploymentLogFixture.Deployment deployment, ZonedDateTime startedAt) {
    }

    /**
     * One deployment as recorded.
     *
     * @param comparedToVersion the version last deployed successfully on the environment before, or null
     */
    record Recorded(String externalId, String system, String component, String version, List<String> jiraIssues,
                    String environment, int stagingOrder, ZonedDateTime startedAt, ZonedDateTime committedAt,
                    String state, String message, String sequence, String stagingType,
                    String comparedToVersion) {

        boolean succeeded() {
            return "SUCCESS".equals(state);
        }
    }
}
