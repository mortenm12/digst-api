plugins {
    `java-library`
    `maven-publish`
    id("org.openapi.generator") version "7.14.0"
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

val openapiSpec = layout.projectDirectory.file("src/main/openapi/digital-post-api.json")
val openapiOutputDir = layout.buildDirectory.dir("generated/openapi")

openApiGenerate {
    generatorName.set("java")
    inputSpec.set(openapiSpec.asFile.path)
    outputDir.set(openapiOutputDir.get().asFile.path)
    apiPackage.set("dk.tinker.digstapi.client.api")
    modelPackage.set("dk.tinker.digstapi.client.model")
    invokerPackage.set("dk.tinker.digstapi.client.invoker")
    library.set("native")
    configOptions.set(
        mapOf(
            "dateLibrary" to "java8",
            "serializationLibrary" to "jackson",
            "useJakartaEe" to "true",
            "hideGenerationTimestamp" to "true",
            "openApiNullable" to "false",
            "supportUrlQuery" to "false",
        )
    )
    generateApiTests.set(false)
    generateModelTests.set(false)
    generateApiDocumentation.set(false)
    generateModelDocumentation.set(false)
}

sourceSets {
    main {
        java {
            srcDir(openapiOutputDir.map { it.dir("src/main/java") })
        }
    }
}

tasks.named("compileJava") {
    dependsOn("openApiGenerate")
}

tasks.named("sourcesJar") {
    dependsOn("openApiGenerate")
}

dependencies {
    api("dk.tinker:memo:1.0.1")

    implementation("com.fasterxml.jackson.core:jackson-databind:2.18.2")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.18.2")
    implementation("jakarta.annotation:jakarta.annotation-api:2.1.1")
    implementation("org.apache.httpcomponents:httpclient:4.5.14")
    implementation("org.apache.httpcomponents:httpmime:4.5.14")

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
