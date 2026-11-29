
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.hilt.android) apply false
    alias(libs.plugins.ksp) apply false

    id("org.sonarqube") version "7.6.0.18749"
}

sonar {
    properties {
        property(
            "sonar.projectKey",
            "upc-shift-tech-solutions-team-1_autoservice-mobile"
        )
        property(
            "sonar.organization",
            "upc-shift-tech-solutions-team-1"
        )
        property(
            "sonar.host.url",
            "https://sonarcloud.io"
        )
    }
}
