# EveryShop ProGuard Rules

# Keep Shopify API models
-keep class io.everytech.every_app.data.api.dto.** { *; }
-keep class io.everytech.every_app.domain.model.** { *; }

# Kotlinx Serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class io.everytech.every_app.**$$serializer { *; }
-keepclassmembers class io.everytech.every_app.** {
    *** Companion;
}
-keepclasseswithmembers class io.everytech.every_app.** {
    kotlinx.serialization.KSerializer serializer(...);
}

# Ktor
-keep class io.ktor.** { *; }
-keep class kotlinx.coroutines.** { *; }
-dontwarn kotlinx.atomicfu.**
-dontwarn io.netty.**
-dontwarn com.typesafe.**
-dontwarn org.slf4j.**

# Coil
-keep class coil3.** { *; }
-dontwarn coil3.**
