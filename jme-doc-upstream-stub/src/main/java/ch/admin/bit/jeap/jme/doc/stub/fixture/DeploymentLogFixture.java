package ch.admin.bit.jeap.jme.doc.stub.fixture;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.LocalTime;
import java.util.List;

/**
 * What the stubbed Deployment Log Service recorded about the landscape, read from {@code deployment-log.yml}.
 * <p>
 * <b>Only the deployments are written down</b>, per component and version, on the components of the
 * {@link Landscape}. The identifiers, the current state, the version flows, the Jira issues and the days follow
 * from them, so the deployment site, the architecture pages and their excerpts tell the same story.
 * <p>
 * Days are counted back from the current day rather than written as dates, for the same reason
 * {@link Landscape.DocumentedComponent} has no {@code lastSeen}.
 *
 * @param jiraUrl      what an issue key is appended to for its link
 * @param environments the environments in staging order: the version flows run from the first to the last
 * @param components   the components that were deployed, each by its name in the landscape
 */
@ConfigurationProperties("stub.deployment-log")
public record DeploymentLogFixture(String jiraUrl, List<Environment> environments, List<DeployedComponent> components) {

    public DeploymentLogFixture {
        environments = environments == null ? List.of() : List.copyOf(environments);
        components = components == null ? List.of() : List.copyOf(components);
    }

    public record Environment(String name, Boolean development, Boolean productive) {

        public Environment {
            development = development != null && development;
            productive = productive != null && productive;
        }
    }

    public record DeployedComponent(String name, List<Version> versions) {

        public DeployedComponent {
            versions = versions == null ? List.of() : List.copyOf(versions);
        }
    }

    /**
     * @param jiraIssues the issues the version's changelog names, on every deployment of it
     */
    public record Version(String name, List<String> jiraIssues, List<Deployment> deployments) {

        public Version {
            jiraIssues = jiraIssues == null ? List.of() : List.copyOf(jiraIssues);
            deployments = deployments == null ? List.of() : List.copyOf(deployments);
        }
    }

    /**
     * One code deployment of a version.
     *
     * @param daysAgo the day it started on, counted back from the current day
     * @param at      the time it started at, in the zone the Deployment Log Service writes its times in
     * @param state   {@code SUCCESS} unless given
     * @param message why it failed, or null
     */
    public record Deployment(String environment, int daysAgo, LocalTime at, String state, String message) {

        public Deployment {
            state = state == null ? "SUCCESS" : state;
        }
    }
}
