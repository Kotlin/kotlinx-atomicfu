plugins {
    id("kotlin-multiplatform-conventions")
    alias(libs.plugins.kotlinx.benchmark)
}

kotlin {
    jvmToolchain(8)

    jvm()
    macosArm64()
    linuxX64()
    mingwX64()

    sourceSets {
        commonMain {
            dependencies {
                implementation(project(":atomicfu"))
                implementation(libs.kotlinx.benchmark.runtime)
            }
        }
    }
}

benchmark {
    targets {
        register("jvm")
        register("macosArm64")
        register("linuxX64")
        register("mingwX64")
    }

    configurations {
        named("main") {
            project.findProperty("benchmark.threads")?.let {
                threads = it.toString().toInt()
            }
        }
    }
}
