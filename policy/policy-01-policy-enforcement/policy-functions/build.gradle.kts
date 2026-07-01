plugins {
    `java-library`
    id("application")
}

dependencies {
    api(libs.edc.data.plane.spi)
    api(libs.edc.json.ld.spi)

    compileOnly(libs.jakarta.rsApi)
    implementation(libs.edc.control.plane.core)
    implementation(libs.edc.web.spi)

}
