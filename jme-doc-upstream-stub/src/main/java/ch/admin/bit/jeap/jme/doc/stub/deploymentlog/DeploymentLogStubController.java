package ch.admin.bit.jeap.jme.doc.stub.deploymentlog;

import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.ComponentRefDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.CurrentStateDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.DayDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.DayIndexDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.DeploymentDayDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.DeploymentPayloadDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.EnvironmentsDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.JiraProjectEntryDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.JiraProjectIndexDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.JiraProjectIssuesDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.ResourceRefDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.SystemIndexDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.SystemIndexEntryDto;
import ch.admin.bit.jeap.jme.doc.stub.deploymentlog.DeploymentLogDtos.VersionFlowsDto;
import ch.admin.bit.jeap.jme.doc.stub.fixture.Landscape;
import ch.admin.bit.jeap.jme.doc.stub.http.ConditionalAnswers;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.UriUtils;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/**
 * The documentation API of the Deployment Log Service: the environments, an index of the systems with the
 * current state and the version flows of each, an index of the deployment days with each day in full, each
 * deployment on its own, and an index of the Jira projects with the issues of each.
 * <p>
 * <b>It is served below {@code /deploymentlog}</b>, for the same reason as the governance stub: the
 * architecture repository stub already answers {@code /docs-api} at the root of this service.
 * <p>
 * <b>An index carries the tag of each resource it lists</b>, without the quotes of the {@code ETag} header that
 * resource answers with. A deployment is tagged over its payload without its own {@code etag} field, so that
 * it carries the same tag in its day and on its own. The role is the real one:
 * {@code hasRole('deployment-documentation', 'read')}.
 */
@RestController
@RequestMapping(DeploymentLogStubController.ROOT)
@PreAuthorize("hasRole('deployment-documentation', 'read')")
class DeploymentLogStubController {

    static final String ROOT = "/deploymentlog/docs-api";
    private static final String SYSTEMS = "/systems";
    private static final String DAYS = "/deployment-days";
    private static final String JIRA_PROJECTS = "/jira-projects";

    private final DeploymentLogs logs;
    private final ConditionalAnswers answers;

    DeploymentLogStubController(DeploymentLogs logs, ConditionalAnswers answers) {
        this.logs = logs;
        this.answers = answers;
    }

    @GetMapping(path = "/environments", produces = "application/json")
    ResponseEntity<EnvironmentsDto> environments(
            @RequestHeader(value = HttpHeaders.IF_NONE_MATCH, required = false) String ifNoneMatch) {
        return answers.answer(logs.environments(), ifNoneMatch);
    }

    @GetMapping(path = SYSTEMS, produces = "application/json")
    ResponseEntity<SystemIndexDto> systemIndex(
            HttpServletRequest request,
            @RequestHeader(value = HttpHeaders.IF_NONE_MATCH, required = false) String ifNoneMatch) {
        List<SystemIndexEntryDto> entries = logs.systems().stream()
                .map(system -> new SystemIndexEntryDto(system.name(), null, system.aliases(),
                        system.components().stream()
                                .map(component -> new ComponentRefDto(component.name(), true))
                                .sorted(Comparator.comparing(ComponentRefDto::name))
                                .toList(),
                        new ResourceRefDto(answers.bodyTagOf(logs.currentState(system)),
                                pathOf(request, SYSTEMS, system.name(), "/current-state")),
                        new ResourceRefDto(answers.bodyTagOf(logs.versionFlows(system)),
                                pathOf(request, SYSTEMS, system.name(), "/version-flows"))))
                .toList();
        return answers.answer(new SystemIndexDto(entries), ifNoneMatch);
    }

    @GetMapping(path = SYSTEMS + "/{system}/current-state", produces = "application/json")
    ResponseEntity<CurrentStateDto> currentState(
            @PathVariable String system,
            @RequestHeader(value = HttpHeaders.IF_NONE_MATCH, required = false) String ifNoneMatch) {
        return answers.answer(logs.currentState(systemNamed(system)), ifNoneMatch);
    }

    @GetMapping(path = SYSTEMS + "/{system}/version-flows", produces = "application/json")
    ResponseEntity<VersionFlowsDto> versionFlows(
            @PathVariable String system,
            @RequestHeader(value = HttpHeaders.IF_NONE_MATCH, required = false) String ifNoneMatch) {
        return answers.answer(logs.versionFlows(systemNamed(system)), ifNoneMatch);
    }

    @GetMapping(path = DAYS, produces = "application/json")
    ResponseEntity<DayIndexDto> dayIndex(
            HttpServletRequest request,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestHeader(value = HttpHeaders.IF_NONE_MATCH, required = false) String ifNoneMatch) {
        List<DayDto> days = logs.days().entrySet().stream()
                .filter(day -> from == null || !day.getKey().isBefore(from))
                .map(day -> new DayDto(day.getKey(), day.getValue().deployments().size(),
                        answers.bodyTagOf(day.getValue()), pathOf(request, DAYS, day.getKey().toString(), "")))
                .toList();
        return answers.answer(new DayIndexDto(days), ifNoneMatch);
    }

    @GetMapping(path = DAYS + "/{day}", produces = "application/json")
    ResponseEntity<DeploymentDayDto> day(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate day,
            @RequestHeader(value = HttpHeaders.IF_NONE_MATCH, required = false) String ifNoneMatch) {
        Map<LocalDate, DeploymentDayDto> days = logs.days();
        DeploymentDayDto found = days.get(day);
        if (found == null) {
            throw notFound("deployment day", day.toString());
        }
        return answers.answer(found, ifNoneMatch);
    }

    @GetMapping(path = "/deployments/{externalId}", produces = "application/json")
    ResponseEntity<DeploymentPayloadDto> deployment(
            @PathVariable String externalId,
            @RequestHeader(value = HttpHeaders.IF_NONE_MATCH, required = false) String ifNoneMatch) {
        DeploymentPayloadDto deployment = logs.deployment(externalId)
                .orElseThrow(() -> notFound("deployment", externalId));
        return answers.answer(deployment, "\"%s\"".formatted(deployment.etag()), ifNoneMatch);
    }

    @GetMapping(path = JIRA_PROJECTS, produces = "application/json")
    ResponseEntity<JiraProjectIndexDto> jiraProjectIndex(
            HttpServletRequest request,
            @RequestHeader(value = HttpHeaders.IF_NONE_MATCH, required = false) String ifNoneMatch) {
        List<JiraProjectEntryDto> projects = logs.jiraProjects().stream()
                .map(key -> {
                    JiraProjectIssuesDto issues = logs.jiraIssues(key).orElseThrow();
                    return new JiraProjectEntryDto(key, issues.issues().size(), answers.bodyTagOf(issues),
                            pathOf(request, JIRA_PROJECTS, key, "/issues"));
                })
                .toList();
        return answers.answer(new JiraProjectIndexDto(projects), ifNoneMatch);
    }

    @GetMapping(path = JIRA_PROJECTS + "/{project}/issues", produces = "application/json")
    ResponseEntity<JiraProjectIssuesDto> jiraIssues(
            @PathVariable String project,
            @RequestHeader(value = HttpHeaders.IF_NONE_MATCH, required = false) String ifNoneMatch) {
        return answers.answer(logs.jiraIssues(project).orElseThrow(() -> notFound("Jira project", project)),
                ifNoneMatch);
    }

    private Landscape.DocumentedSystem systemNamed(String name) {
        return logs.system(name).orElseThrow(() -> notFound("system", name));
    }

    /** Where a resource is served, with the context path, as the Deployment Log Service's own index names it. */
    private static String pathOf(HttpServletRequest request, String resource, String name, String suffix) {
        return request.getContextPath() + ROOT + resource + "/"
               + UriUtils.encodePathSegment(name, StandardCharsets.UTF_8) + suffix;
    }

    private static ResponseStatusException notFound(String kind, String name) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND,
                "The Deployment Log Service knows no %s %s.".formatted(kind, name));
    }
}
