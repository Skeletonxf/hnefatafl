# Manually applying rules due to bugs with inheriting them
# https://github.com/gobley/gobley/issues/285
-keep class com.sun.jna.** { *; }
-keep class * implements com.sun.jna.** { *; }
-keep class * extends com.sun.jna.Structure { *; }
-keepclassmembers class * extends com.sun.jna.** { *; }
-keepclassmembers class * implements com.sun.jna.** { *; }
-keep class uniffi.hnefatafl.** { *; }
-dontwarn java.awt.**
