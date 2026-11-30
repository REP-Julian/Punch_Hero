group = "app.morphe.patches.punchhero"

patches {
    about {
        name = "Punch Hero Patches"
        description = "Morphe patches for Punch Hero (com.gamevil.punchhero.glo v1.3.8, arm64-v8a)"
        source = "git@github.com:REP-Julian/Punch_Hero.git"
        author = "REP-Julian"
        contact = "na"
        website = "https://github.com/REP-Julian/Punch_Hero"
        license = "GPLv3"
    }
}

val patchListGeneratorClasspath = configurations.create("patchListGeneratorClasspath")

dependencies {
    compileOnly(libs.gson)
    patchListGeneratorClasspath(libs.gson)
}

tasks {
    val patchesFile = jar.flatMap { it.archiveFile }

    register<JavaExec>("generatePatchesList") {
        description = "Build patch with patch list"

        dependsOn(build)

        classpath = sourceSets["main"].runtimeClasspath + patchListGeneratorClasspath
        mainClass.set("util.PatchListGeneratorKt")
        argumentProviders.add(CommandLineArgumentProvider {
            listOf(patchesFile.get().asFile.absolutePath)
        })
    }

    publish {
        dependsOn("generatePatchesList")
    }
}
