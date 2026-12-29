plugins {
    id("com.skillsjars.gradle-plugin") version "0.2.1"
    java
    id("org.springframework.boot") version "4.2.1"
    id("io.spring.dependency-management") version "1.1.7"
    id("gg.jte.gradle") version("3.3.0")
}

jte {
    generate()
    binaryStaticContent = true
    jteExtension("gg.jte.models.generator.ModelExtension")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

dependencies {
    implementation(platform("org.springframework.ai:spring-ai-bom:2.1.1"))
    implementation("org.springframework.ai:spring-ai-starter-mcp-server-webflux")
    implementation("gg.jte:jte-runtime:3.3.0")
    implementation("gg.jte:jte-models:3.3.0")
    jteGenerate("gg.jte:jte-models:3.3.0")

    implementation("org.webjars:webjars-locator-lite:1.1.5")
    runtimeOnly("org.webjars.npm:modelcontextprotocol__ext-apps:1.5.0")
}

// Agent Skills, extracted with ./gradlew extractSkillsJars
dependencies {
    skill("com.jamesward:skills:0.0.35")
}

skillsjars {
    outputDir.set(layout.projectDirectory.dir(".kiro/skills"))
}

tasks.withType<JavaCompile> {
    options.compilerArgs.addAll(listOf("-Xlint:all", "-Werror"))
}
