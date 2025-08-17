plugins {
	id("com.android.application")
	id("org.jetbrains.kotlin.android")
	id("com.google.dagger.hilt.android")
	kotlin("kapt")
}

android {
	namespace = "com.dubairealty.ai"
	compileSdk = 35

	defaultConfig {
		applicationId = "com.dubairealty.ai"
		minSdk = 24
		targetSdk = 35
		versionCode = 1
		versionName = "1.0.0"

		vectorDrawables.useSupportLibrary = true

		buildConfigField("String", "AGGREGATOR_BASE_URL", '"https://your-aggregator.example.com/"')
		buildConfigField("String", "OPENAI_BASE_URL", '"https://api.openai.com"')
	}

	buildTypes {
		release {
			isMinifyEnabled = true
			proguardFiles(
				getDefaultProguardFile("proguard-android-optimize.txt"),
				"proguard-rules.pro"
			)
		}
		debug {
			isMinifyEnabled = false
		}
	}

	compileOptions {
		sourceCompatibility = JavaVersion.VERSION_17
		targetCompatibility = JavaVersion.VERSION_17
	}

	kotlinOptions {
		jvmTarget = "17"
	}

	buildFeatures {
		compose = true
	}

	composeOptions {
		kotlinCompilerExtensionVersion = "1.5.14"
	}

	packaging {
		resources {
			excludes += "/META-INF/{AL2.0,LGPL2.1}"
		}
	}
}

dependencies {
	implementation(platform("androidx.compose:compose-bom:2024.06.00"))
	implementation("androidx.compose.ui:ui")
	implementation("androidx.compose.ui:ui-tooling-preview")
	implementation("androidx.compose.material3:material3")
	debugImplementation("androidx.compose.ui:ui-tooling")
	implementation("androidx.activity:activity-compose:1.9.1")

	implementation("androidx.navigation:navigation-compose:2.7.7")
	implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
	implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
	implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

	implementation("com.squareup.retrofit2:retrofit:2.11.0")
	implementation("com.squareup.retrofit2:converter-moshi:2.11.0")
	implementation("com.squareup.okhttp3:okhttp:4.12.0")
	implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
	implementation("com.squareup.moshi:moshi-kotlin:1.15.1")

	implementation("io.coil-kt:coil-compose:2.6.0")

	implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

	implementation("com.google.dagger:hilt-android:2.51.1")
	kapt("com.google.dagger:hilt-compiler:2.51.1")
}