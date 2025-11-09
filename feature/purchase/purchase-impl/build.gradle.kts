plugins {
    alias(libs.plugins.kotlin.compose) // <--- подключаем Compose здесь
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    id("wallee.tech.android.library")
}

dependencies{
    implementation(platform(libs.androidx.compose.bom))
}
