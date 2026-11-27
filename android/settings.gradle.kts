pluginManagement {
    repositories {
        // 国内镜像优先，未命中时自动回落到下方官方源
        maven { url = uri("https://maven.aliyun.com/repository/google") }
        maven { url = uri("https://maven.aliyun.com/repository/gradle-plugin") }
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
        repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
        repositories {
            // 国内镜像优先，未命中时自动回落到下方官方源
            maven { url = uri("https://maven.aliyun.com/repository/google") }
            maven { url = uri("https://maven.aliyun.com/repository/public") }
            google()
            mavenCentral()
            maven { url = uri("https://jitpack.io") }
        }
    }

rootProject.name = "MeloX-Android"
include(":app")
include(":hidden-api")
include(":baselineprofile")
include(":innertube")
