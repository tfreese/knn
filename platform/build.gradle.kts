plugins {
    id("java-platform")
}

javaPlatform {
    allowDependencies()
}

// https://docs.gradle.org/current/userguide/platforms.html
dependencies {
    api(platform("org.springframework.boot:spring-boot-dependencies:" + property("version_springBoot")))

    constraints {
        api("com.lmax:disruptor:" + property("version_disruptor"))
    }
}
