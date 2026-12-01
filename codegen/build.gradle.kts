import org.jetbrains.kotlin.gradle.utils.extendsFrom

plugins {
    id("java")
    id("io.papermc.paperweight.userdev")
}

group = "net.cafestube"
version = "1.0.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    paperweight.paperDevBundle("26.3.build.+")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("io.github.classgraph:classgraph:4.8.158")


}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

configurations.runtimeClasspath.extendsFrom(configurations.mojangMappedServerRuntime)

tasks.register<JavaExec>("runCodegen") {
    workingDir = rootProject.projectDir
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set("net.cafestube.EntityDataAccessorsCodegen")
}

tasks.test {
    useJUnitPlatform()
}