enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        maven("https://raw.githubusercontent.com/HighCapable/maven-repository/main/repository/releases") {
            content { includeGroupByRegex("com\\.highcapable(\\..*)?") }
        }
        mavenCentral()
        gradlePluginPortal()
        maven("https://jitpack.io") {
            content { includeGroupByRegex("com\\.github\\..*") }
        }
        maven("https://api.xposed.info") {
            content { includeGroup("de.robv.android.xposed") }
        }
    }
}

plugins {
    id("com.highcapable.gropify") version "1.0.2"
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

gropify {
    isEnabled = true
    debugMode = false
    global {
        sourceCode {
            includeKeys("^project\\..*$".toRegex())
            isRestrictedAccessEnabled = true
        }
    }
    rootProject {
        common {
            isEnabled = true
        }
    }
    projects(":app", ":hidden-api-stub") {
        common {
            isEnabled = true
        }
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenLocal {
            content { includeGroup("com.highcapable.kavaref") }
        }
        google()
        mavenCentral()
        maven("https://raw.githubusercontent.com/HighCapable/maven-repository/main/repository/releases") {
            content { includeGroupByRegex("com\\.highcapable(\\..*)?") }
        }
        maven("https://jitpack.io") {
            content { includeGroupByRegex("com\\.github\\..*") }
        }
        maven("https://api.xposed.info") {
            content { includeGroup("de.robv.android.xposed") }
        }
    }
}

rootProject.name = "LuckyTool"
include(":app", ":hidden-api-stub")
