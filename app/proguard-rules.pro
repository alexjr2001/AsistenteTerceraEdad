-keep class com.asistente.** { *; }
-keep class androidx.** { *; }

# Keep all runtime exceptions
-keep public class * extends java.lang.Exception

# Preserve line numbers for debugging
-keepattributes SourceFile,LineNumberTable
