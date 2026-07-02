plugins {
    `java-library`
    `maven-publish`
}

group = "dk.tinker"
version = "0.1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
    withJavadocJar()
    withSourcesJar()
}

repositories {
    mavenCentral()
    maven {
        name = "MemoGitHubPackages"
        url = uri("https://maven.pkg.github.com/mortenm12/memo")
        credentials {
            username = System.getenv("GITHUB_ACTOR") ?: project.findProperty("gpr.user") as String?
            password = System.getenv("GITHUB_TOKEN") ?: project.findProperty("gpr.key") as String?
        }
    }
}

dependencies {
    api("dk.tinker:memo:1.0.0")

    testImplementation(platform("org.junit:junit-bom:5.11.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            artifactId = "digst-api"
            from(components["java"])

            pom {
                name = "DIGST API Library"
                description = "Java library for DIGST API, depending on the memo library"
                url = "https://github.com/mortenm12/digst-api"

                licenses {
                    license {
                        name = "MIT License"
                        url = "https://opensource.org/licenses/MIT"
                    }
                }

                developers {
                    developer {
                        id = "mortenm12"
                        name = "Morten"
                        email = "mortenm14@gmail.com"
                    }
                }

                scm {
                    connection = "scm:git:git://github.com/mortenm12/digst-api.git"
                    developerConnection = "scm:git:ssh://github.com/mortenm12/digst-api.git"
                    url = "https://github.com/mortenm12/digst-api"
                }
            }
        }
    }

    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/mortenm12/digst-api")
            credentials {
                username = System.getenv("GITHUB_ACTOR") ?: project.findProperty("gpr.user") as String?
                password = System.getenv("GITHUB_TOKEN") ?: project.findProperty("gpr.key") as String?
            }
        }
    }
}
