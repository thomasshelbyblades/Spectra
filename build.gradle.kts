buildscript {
    dependencies {
        constraints {
            classpath("org.apache.commons:commons-lang3:3.21.0") {
                because("Fixes CVE-2025-48924 and CVE-2026-159123")
            }
            classpath("org.apache.httpcomponents:httpclient:4.5.14") {
                because("Fixes CVE-2020-13956")
            }
            classpath("org.bitbucket.b_c:jose4j:0.9.6") {
                because("Fixes CVE-2024-29371")
            }
            classpath("org.bouncycastle:bcprov-jdk18on:1.87") {
                because("Fixes CVE-2026-0636, CVE-2025-14813, and Bouncy Castle timing issues")
            }
            classpath("org.bouncycastle:bcpkix-jdk18on:1.87") {
                because("Keep Bouncy Castle modules aligned at 1.87")
            }
            classpath("org.bouncycastle:bcutil-jdk18on:1.87") {
                because("Keep Bouncy Castle modules aligned at 1.87")
            }
            classpath("org.jdom:jdom2:2.0.6.1") {
                because("Fixes CVE-2021-33813")
            }
        }
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
}
