# Keep Moshi generated adapters
-keep class com.squareup.moshi.** { *; }
-dontwarn com.squareup.moshi.**

# Retrofit/Rx/Coroutine warnings suppression
-dontwarn okio.**

# Hilt keeps
-keep class dagger.hilt.internal.** { *; }
-keep class * extends android.app.Application