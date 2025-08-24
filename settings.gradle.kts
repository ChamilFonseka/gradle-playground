rootProject.name = "gradle-playground"

include("app")
include("business-logic")
include("data-model")

pluginManagement {
    repositories.gradlePluginPortal()
    includeBuild("gradle/plugins")
}
