import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

plugins {
    id("dev.architectury.loom-no-remap")
}

repositories {
    maven("https://jitpack.io") // YamlAssist
    maven("https://repo.opencollab.dev/maven-snapshots/")
    maven("https://repo.viaversion.com/")
    maven("https://oss.sonatype.org/content/repositories/snapshots")
    maven("https://maven.nucleoid.xyz/")
    maven("https://repo.papermc.io/repository/maven-public/") // Adventure
}

val minecraftVersion = "26.4.1"

dependencies {
    minecraft("com.mojang:minecraft:${minecraftVersion}")
    api(projects.shared)
    implementation("net.fabricmc:fabric-loader:0.20.1")
}

loom.accessWidenerPath.set(file("src/main/resources/resources/tab.classtweaker"))

tasks {
    compileJava {
        options.release.set(25)
    }
    validateAccessWidener {
        enabled = true
    }
    withType<ShadowJar>().configureEach {
        enabled = false
    }
}
