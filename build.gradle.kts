plugins {
    id("dev.prism")
}

group = "com.leclowndu93150"
version = "1.1.0"

prism {
    metadata {
        modId = "hideattributetooltip"
        name = "Configurable Tooltips"
        description = "Lets you remove tooltip lines from any mod using text matching"
        license = "MIT"
        author("Leclowndu93150")
    }

    curseMaven()
    maven("Fuzs Mod Resources", "https://raw.githubusercontent.com/Fuzss/modresources/main/maven/")

    publishing {
        changelogFile = "CHANGELOG.md"
        type = STABLE

        curseforge {
            accessToken = providers.environmentVariable("CURSEFORGE_TOKEN")
            projectId = "1354967"
        }
    }

    sharedCommon {
        perTargetSources("src/minecraft/java")
        tests()
    }

    version("1.20.1") {
        common {
            modImplementation("curse.maven:forge-config-api-port-547434:7260491")
        }
        fabric {
            loaderVersion = "0.19.2"
            fabricApi("0.92.9+1.20.1")

            dependencies {
                modImplementation("curse.maven:forge-config-api-port-547434:7260491")
                modRuntimeOnly("curse.maven:modmenu-308702:5162837")
            }

            publishingDependencies {
                requires("fabric-api")
                requires("forge-config-api-port")
            }
        }
        forge {
            loaderVersion = "47.4.10"
        }
    }

    version("1.21.1") {
        common {
            compileOnly("fuzs.forgeconfigapiport:forgeconfigapiport-common-neoforgeapi:21.1.6")
        }
        fabric {
            loaderVersion = "0.19.2"
            fabricApi("0.116.12+1.21.1")

            dependencies {
                implementation("com.electronwill.night-config:core:3.8.1")
                implementation("com.electronwill.night-config:toml:3.8.1")
                modImplementation("curse.maven:forge-config-api-port-547434:7213608")
                modRuntimeOnly("curse.maven:modmenu-308702:7808443")
            }

            publishingDependencies {
                requires("fabric-api")
                requires("forge-config-api-port")
                optional("modmenu")
            }
        }
        neoforge {
            loaderVersion = "21.1.228"
        }
    }

    version("26.1.2") {
        minecraftVersions("26.1", "26.1.1", "26.1.2")
        common {
            compileOnly("fuzs.forgeconfigapiport:forgeconfigapiport-common-neoforgeapi:26.1.4")
        }
        fabric {
            loaderVersion = "0.19.2"
            fabricApi("0.148.0+26.1.2")

            dependencies {
                implementation("com.electronwill.night-config:core:3.8.3")
                implementation("com.electronwill.night-config:toml:3.8.3")
                implementation("curse.maven:forge-config-api-port-547434:7986992")
                runtimeOnly("curse.maven:modmenu-308702:8065321")
            }

            publishingDependencies {
                requires("fabric-api")
                requires("forge-config-api-port")
                optional("modmenu")
            }
        }
        neoforge {
            loaderVersion = "26.1.2.41-beta"
        }
    }
}
