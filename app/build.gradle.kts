
plugins {
    application
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation(libs.guava)
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

application {
<<<<<<< HEAD
    mainClass = "icc.pap.pl1.patrones.AppSnakeLab"
=======
    // Define the main class for the application.
    mainClass = "icc.pap.pl1.patrones.AppSnakeLab"
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = "icc.pap.pl1.patrones.AppSnakeLab"
    }

    duplicatesStrategy = DuplicatesStrategy.EXCLUDE

    from(configurations.runtimeClasspath.get().map {
        if (it.isDirectory) it else zipTree(it)
    })
>>>>>>> 6284d423b43352ee7ea4f006caffdfe618548f4a
}

tasks.named<Test>("test") {
    useJUnitPlatform()
}

// Crear un JAR ejecutable con las dependencias incluidas
tasks.jar {
    manifest {
        attributes["Main-Class"] = application.mainClass.get()
    }

    duplicatesStrategy = DuplicatesStrategy.EXCLUDE

    from(configurations.runtimeClasspath.get().map {
        if (it.isDirectory) it else zipTree(it)
    })
}
