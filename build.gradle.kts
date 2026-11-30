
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

        property("sonar.sourceEncoding", "UTF-8")

        property(
            "sonar.exclusions",
            "**/*.webp,**/*.png,**/*.jpg,**/*.jpeg,**/*.gif,**/*.ico,**/*.ttf,**/*.otf"
        )

        // Temporary JVM coverage scope.
        // Compose UI coverage requires separate UI tests.
        // TODO: Add UI tests and remove these exclusions.
        property(
            "sonar.coverage.exclusions",
            "**/inventory/presentation/TaskPartsAvailabilityPanel.kt," +
                "**/shared/management/ManagementScreen.kt"
        )
    }
}

project(":app") {
    sonar {
        properties {
            property(
                "sonar.androidLint.reportPaths",
                layout.buildDirectory.file(
                    "reports/lint-results-debug.xml"
                ).get().asFile.absolutePath
            )
            property(
                "sonar.coverage.jacoco.xmlReportPaths",
                layout.buildDirectory.file(
                    "reports/coverage/test/debug/report.xml"
                ).get().asFile.absolutePath
            )
        }
    }
}

																																																																																																																																																																																																																																																																										tasks.register<Exec>("startApi") { workingDir = rootProject.projectDir; val os = org.gradle.internal.os.OperatingSystem.current(); if (os.isWindows) { commandLine("cmd", "/c", "start", "", "cmd", "/k", "node", "service") } else { commandLine("sh", "-c", "nohup node service >/dev/null 2>&1 &") } }
