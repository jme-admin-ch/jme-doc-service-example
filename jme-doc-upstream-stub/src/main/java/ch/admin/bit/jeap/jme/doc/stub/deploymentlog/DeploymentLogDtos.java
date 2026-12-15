package ch.admin.bit.jeap.jme.doc.stub.deploymentlog;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * The payloads of the Deployment Log Service's {@code /docs-api}, with the field names it puts on the wire (see
 * its {@code docs/docs-api.md}).
 * <p>
 * <b>Times are text</b>, written with the offset of the zone the Deployment Log Service writes in: the doc
 * service files a deployment under the day its start falls on in that offset, and a date-time Jackson moved to
 * UTC would land a late deployment on the next day. The {@code etag} fields carry the tag without the quotes of
 * the {@code ETag} header.
 */
final class DeploymentLogDtos {

    private DeploymentLogDtos() {
    }

    record EnvironmentsDto(List<EnvironmentDto> environments, String versionFlowStart, String versionFlowEnd) {
    }

    record EnvironmentDto(String name, int stagingOrder, boolean development, boolean productive) {
    }

    record ResourceRefDto(String etag, String contentUrl) {
    }

    record SystemIndexDto(List<SystemIndexEntryDto> systems) {
    }

    record SystemIndexEntryDto(String name, String group, List<String> aliases, List<ComponentRefDto> components,
                               ResourceRefDto currentState, ResourceRefDto versionFlows) {
    }

    record ComponentRefDto(String name, boolean active) {
    }

    record CurrentStateDto(String system, List<ComponentStateDto> components) {
    }

    record ComponentStateDto(String name, boolean active, List<EnvironmentStateDto> environments) {
    }

    record EnvironmentStateDto(String environment, String version, String deployedAt, String externalId,
                               String drift) {
    }

    record VersionFlowsDto(String system, List<ComponentFlowsDto> components) {
    }

    record ComponentFlowsDto(String name, List<VersionFlowDto> versions) {
    }

    record VersionFlowDto(String name, String latestDeploymentAt, String latency, List<JiraIssueRefDto> jiraIssues,
                          List<FlowDeploymentDto> deployments) {
    }

    record FlowDeploymentDto(String externalId, String environment, String startedAt, String state,
                             String stagingType, List<String> finalDeploymentEnvironments) {
    }

    record JiraIssueRefDto(String key, String url) {
    }

    record DayIndexDto(List<DayDto> days) {
    }

    record DayDto(LocalDate day, int deployments, String etag, String contentUrl) {
    }

    record DeploymentDayDto(LocalDate day, List<DeploymentPayloadDto> deployments) {
    }

    /**
     * One deployment in full. Its {@code etag} is taken over the payload without it, so that the same deployment
     * carries the same tag in a day and on its own.
     */
    record DeploymentPayloadDto(String externalId, String kind, String state, String message, String startedAt,
                                String endedAt, String startedBy, String system, String component,
                                String environment, String sequence, List<String> deploymentTypes,
                                String stagingType, List<String> finalDeploymentEnvironments, VersionDto version,
                                TargetDto target, RemedyChangeDto remedyChange, List<LinkDto> links,
                                Map<String, String> properties, List<String> references,
                                List<LinkDto> buildJobLinks, ChangelogDto changelog, String etag) {

        DeploymentPayloadDto withEtag(String newEtag) {
            return new DeploymentPayloadDto(externalId, kind, state, message, startedAt, endedAt, startedBy, system,
                    component, environment, sequence, deploymentTypes, stagingType, finalDeploymentEnvironments,
                    version, target, remedyChange, links, properties, references, buildJobLinks, changelog, newEtag);
        }
    }

    record VersionDto(String name, String committedAt, String versionControlUrl, DeploymentUnitDto deploymentUnit) {
    }

    record DeploymentUnitDto(String type, String coordinates, String artifactRepositoryUrl) {
    }

    record TargetDto(String type, String url, String details) {
    }

    record RemedyChangeDto(String id, String url) {
    }

    record LinkDto(String label, String url) {
    }

    record ChangelogDto(String comment, String comparedToVersion, List<JiraIssueRefDto> jiraIssues) {
    }

    record JiraProjectIndexDto(List<JiraProjectEntryDto> projects) {
    }

    record JiraProjectEntryDto(String key, int issues, String etag, String contentUrl) {
    }

    record JiraProjectIssuesDto(String project, List<JiraIssueDto> issues) {
    }

    record JiraIssueDto(String key, String url, StatusDto status, LatestDeploymentDto latestDeployment,
                        List<String> deployments) {
    }

    record StatusDto(String reached, String failedHigher) {
    }

    record LatestDeploymentDto(String externalId, String startedAt) {
    }
}
