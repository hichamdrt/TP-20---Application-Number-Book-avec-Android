plugins { // Opens the Gradle plugins block for this Android module.
    alias(libs.plugins.android.application) // Applies the Android application plugin from the version catalog.
} // Closes the Gradle plugins block.

android { // Opens the Android configuration block.
    namespace = "com.example.numberbook" // Defines the Java/Kotlin package namespace for generated Android classes.
    compileSdk { // Opens the compile SDK configuration block used by this project template.
        version = release(36) { // Keeps the existing Android 36 SDK release configuration.
            minorApiLevel = 1 // Keeps the existing minor API level selected by Android Studio.
        } // Closes the Android SDK release configuration.
    } // Closes the compile SDK configuration block.

    defaultConfig { // Opens the default application configuration block.
        applicationId = "com.example.numberbook" // Sets the package name installed on the Android device.
        minSdk = 24 // Allows the app to run on Android API 24 or newer.
        targetSdk = 36 // Targets the Android SDK version configured by the template.
        versionCode = 1 // Sets the internal version number for the first lab version.
        versionName = "1.0" // Sets the user-visible version name for the first lab version.

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner" // Keeps the default Android test runner.
    } // Closes the default application configuration block.

    buildTypes { // Opens the build types block.
        release { // Configures the release build type.
            isMinifyEnabled = false // Keeps code shrinking disabled for easier beginner debugging.
            proguardFiles( // Starts the list of ProGuard configuration files.
                getDefaultProguardFile("proguard-android-optimize.txt"), // Uses Android's default optimized ProGuard rules.
                "proguard-rules.pro" // Uses this module's custom ProGuard rules file.
            ) // Ends the list of ProGuard configuration files.
        } // Closes the release build type.
    } // Closes the build types block.
    compileOptions { // Opens Java compile options.
        sourceCompatibility = JavaVersion.VERSION_11 // Uses Java 11 source syntax for the Android Java code.
        targetCompatibility = JavaVersion.VERSION_11 // Produces Java 11-compatible bytecode for Android tooling.
    } // Closes Java compile options.
} // Closes the Android configuration block.

dependencies { // Opens the dependency list used by the app module.
    implementation(libs.appcompat) // Adds AppCompat so MainActivity can extend AppCompatActivity.
    implementation(libs.activity) // Adds AndroidX Activity APIs used by the permission launcher.
    implementation("com.squareup.retrofit2:retrofit:2.11.0") // Adds Retrofit for calling the PHP API.
    implementation("com.squareup.retrofit2:converter-gson:2.11.0") // Adds Gson conversion so Retrofit can read and write JSON.
    implementation("androidx.recyclerview:recyclerview:1.3.2") // Adds RecyclerView for displaying the contacts list.
    implementation("com.google.android.material:material:1.11.0") // Adds Material components used by Android UI dependencies.
    testImplementation(libs.junit) // Keeps the default local unit testing dependency.
    androidTestImplementation(libs.ext.junit) // Keeps the default Android JUnit testing dependency.
    androidTestImplementation(libs.espresso.core) // Keeps the default Espresso UI testing dependency.
} // Closes the dependency list.
