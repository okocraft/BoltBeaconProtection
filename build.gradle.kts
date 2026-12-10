plugins {
    alias(libs.plugins.paperPlugin)
}

repositories {
    mavenCentral()
    maven("https://repo.codemc.io/repository/maven-releases/")
}

paperPlugin {
    paper(libs.platform.paper)
    jarName = "BoltBeaconProtection-${project.version}"
}

dependencies {
    compileOnly(libs.bolt.bukkit) {
        exclude(group = "net.kyori", module = "adventure-platform-bukkit")
    }
    compileOnly(libs.bolt.common)
    testImplementation(libs.bolt.common)
}

tasks.jar {
    // The plugin jar (the shadow jar) inherits this manifest.
    manifest {
        attributes("Automatic-Module-Name" to "net.okocraft.boltbeaconprotection")
    }
}
