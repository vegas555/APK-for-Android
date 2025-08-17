# Dubai Realty AI (Android)

Android app (Kotlin + Jetpack Compose, Material 3) for discovering Dubai real estate rentals and sales with AI legal Q&A for UAE.

## Features
- Modern Material 3 UI with rounded buttons
- Search listings (pluggable providers for Property Finder, Bayut, Dubizzle via aggregator API)
- Property details with photos
- AI chat that answers UAE legal questions (pluggable LLM service)

## Build
1. Open the project in Android Studio (Giraffe+).
2. Build and run the `app` module.

## Configuration
- Aggregator API base URL is set via `BuildConfig.AGGREGATOR_BASE_URL`. Provide a backend that aggregates Property Finder, Bayut, and Dubizzle, or swap to mock data in `ListingsRepository`.
- AI provider uses `OpenAiService` (disabled by default). Provide an API key at runtime or wire your preferred model provider.

## Notes
- Some providers require ToS-compliant backend integration. Avoid scraping directly in the client app.