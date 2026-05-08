# ProGuard Rules for HANJA App

-keep class com.hanja.** { *; }
-keepclassmembers class com.hanja.** { *; }
-keepattributes Signature
-keepattributes *Annotation
-dontwarn com.hanja.**