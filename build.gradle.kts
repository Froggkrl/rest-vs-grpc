plugins {
    id("org.springframework.boot") version "4.1.3" apply false
    id("com.google.protobuf") version "0.9.5" apply false
}

// Общие настройки всех модулей
subprojects {
    apply(plugin = "java")
    repositories { mavenCentral() }
    extensions.configure<JavaPluginExtension> {
        toolchain { languageVersion.set(JavaLanguageVersion.of(21)) }
    }
    tasks.withType<Test> { useJUnitPlatform() }
}
