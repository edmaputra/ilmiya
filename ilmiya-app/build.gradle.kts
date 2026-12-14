plugins {
    id("org.springframework.boot")
    id("com.google.cloud.tools.jib")
}

springBoot {
    mainClass.set("io.github.edmaputra.ilmiya.IlmiyaApplicationKt")
    buildInfo()
}

jib {
    from {
        image = "eclipse-temurin:25-jre"            // same runtime base as the Dockerfile
    }
    to {
        image = "ilmiya-backend"                    // CI overrides this with the full registry path
    }
    container {
        ports = listOf("8080")
        environment = mapOf("SERVER_PORT" to "8080")
        user = "1000:1000"                          // non-root, like the Dockerfile's appuser
        creationTime.set("USE_CURRENT_TIMESTAMP")
    }
}


dependencies {
    // All modules
    implementation(project(":ilmiya-common"))
    implementation(project(":ilmiya-core"))
    implementation(project(":ilmiya-academic"))
    implementation(project(":ilmiya-student"))
    implementation(project(":ilmiya-attendance"))
    implementation(project(":ilmiya-hr"))
    implementation(project(":ilmiya-timetable"))
    implementation(project(":ilmiya-exam"))
    implementation(project(":ilmiya-finance"))

    // Web & Actuator
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.springframework.boot:spring-boot-starter-security")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    runtimeOnly("io.micrometer:micrometer-registry-prometheus")
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // Database & Migrations
    runtimeOnly("org.postgresql:postgresql")
    runtimeOnly("com.h2database:h2")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-flyway")
    implementation("org.flywaydb:flyway-database-postgresql")

    // OpenAPI / Swagger Documentation
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:3.3.0")

    // HashiCorp Vault & Consul Configuration & Discovery
    implementation("org.springframework.cloud:spring-cloud-starter-vault-config")
    implementation("org.springframework.cloud:spring-cloud-starter-consul-config")
    implementation("org.springframework.cloud:spring-cloud-starter-consul-discovery")

    // Test dependencies
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testImplementation("org.springframework.security:spring-security-test")
    testImplementation("org.springframework.boot:spring-boot-testcontainers")
    testImplementation("org.testcontainers:testcontainers-junit-jupiter")
    testImplementation("org.testcontainers:testcontainers-postgresql")
}
