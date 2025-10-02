// gclab/build.gradle.kts (example)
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
  mainClass = "net.ryanryan.gclab.Allocator"
}