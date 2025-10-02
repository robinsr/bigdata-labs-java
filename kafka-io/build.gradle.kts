plugins {
    id("java")
    application
    id("com.diffplug.spotless") version "6.25.0"
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.apache.kafka:kafka-clients:3.8.0")
    testImplementation("org.awaitility:awaitility:4.2.0")
    testImplementation(platform("org.junit:junit-bom:5.11.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}

spotless {
    java {
        googleJavaFormat()
    }
}

application {
    mainClass = "net.ryanryan.kafkaio.ProducerMain"
}

tasks.register<JavaExec>("runProducer") {
    group = "application"
    mainClass.set("net.ryanryan.kafkaio.ProducerMain")
    classpath = sourceSets["main"].runtimeClasspath
}

tasks.register<JavaExec>("runConsumer") {
    group = "application"
    mainClass.set("net.ryanryan.kafkaio.ConsumerMain")
    classpath = sourceSets["main"].runtimeClasspath
}