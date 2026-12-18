plugins {
    `java-library`
    id("io.papermc.paperweight.userdev")
}

repositories {
    maven(url = "https://central.sonatype.com/repository/maven-snapshots/") // MechanicsCore Snapshots
}

dependencies {
    compileOnly(project(":weaponmechanics-core"))

    compileOnly(files(rootProject.file("libs/MechanicsCore-4.3.1-kibi.jar")))
    compileOnly(libs.foliaScheduler)

    paperweight.paperDevBundle("1.21.10-R0.1-SNAPSHOT")
}
