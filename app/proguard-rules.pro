# Drone Fly BD - R8 / ProGuard Release Rules
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Keep ViewModel constructors used by ViewModelProvider
-keepclassmembers class * extends androidx.lifecycle.ViewModel {
    <init>(...);
}

# Preserve Compose runtime stability annotations & coroutine debug symbols where needed
-dontwarn kotlinx.coroutines.debug.**
