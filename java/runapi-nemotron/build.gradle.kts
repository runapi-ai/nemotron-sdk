plugins {
  `java-library`
  `maven-publish`
}

extra["runapiSlug"] = "nemotron"

description = "RunAPI Nemotron Java SDK for Nemotron workflows."

java {
  withSourcesJar()
  withJavadocJar()
}

dependencies {
  api("ai.runapi:runapi-core:0.12.0")

  testImplementation(platform("org.junit:junit-bom:5.10.3"))
  testImplementation("org.junit.jupiter:junit-jupiter")
}

publishing {
  publications {
    create<MavenPublication>("mavenJava") {
      from(components["java"])
      artifactId = "runapi-nemotron"
      pom {
        name = "RunAPI Nemotron Java SDK"
        description = "RunAPI Nemotron Java SDK for Nemotron workflows."
        url = "https://runapi.ai/models/nemotron"
        licenses {
          license {
            name = "Apache License, Version 2.0"
            url = "https://www.apache.org/licenses/LICENSE-2.0"
          }
        }
        developers {
          developer {
            id = "runapi"
            name = "RunAPI"
            email = "contact@runapi.ai"
          }
        }
        scm {
          url = "https://github.com/runapi-ai/nemotron-sdk"
          connection = "scm:git:https://github.com/runapi-ai/nemotron-sdk.git"
          developerConnection = "scm:git:ssh://git@github.com/runapi-ai/nemotron-sdk.git"
        }
      }
    }
  }
}
