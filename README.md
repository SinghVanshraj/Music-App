# Music App

A native Android music streaming app written in Kotlin with Jetpack Compose. It uses Supabase for authentication and music data, and Media3 for playback. The app follows Clean Architecture with MVVM, repositories, use cases, and dependency injection.

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [Backend (Supabase)](#backend-supabase)
- [Getting Started](#getting-started)
- [Screenshots](#screenshots)
- [Known Limitations](#known-limitations)
- [Upcoming Features](#upcoming-features)
- [License](#license)

## Features

- **Authentication:** Email and password sign-up and sign-in, email verification through a browser link, guest mode, and session-based screen gating.
- **Home:** Paginated song list using Paging 3.
- **Player:** Media3 playback service, mini player, full player, progress bar, queue of random songs, repeat modes, and notification controls.
- **Search:** Search the music catalog.
- **Recently played:** Local listening history stored with Room.
- **Likes:** Like and unlike songs.
- **Playlists:** Create playlists, add songs from lists and the player, view playlist contents, swipe to remove songs, and delete playlists.
- **Reviews and ratings:** View and submit song reviews and ratings.
- **Artists:** Browse an artist list and artist screens.
- **Profile:** View profile name and email.

Follow and album features are not included.

## Tech Stack

Versions are from the Gradle version catalog (`gradle/libs.versions.toml`). Compose UI and Material 3 versions are managed by the Compose BOM.

| Library or tool | Version |
| --- | --- |
| Kotlin | 2.4.20 |
| Compose BOM | 2026.09.00 |
| Hilt | 2.60.1 |
| Paging 3 | 3.5.1 |
| Media3 | 1.11.1 |
| Room | 2.8.5 |
| DataStore Preferences | 1.2.1 |
| Coil | 3.6.2 |
| Supabase Kotlin (Auth, PostgREST, Storage) | 3.8.0 |
| Ktor | 3.5.2 |
| kotlinx.serialization | 1.11.0 |
| Android Gradle Plugin | 9.2.1 |
| KSP | 2.3.12 |

Other project dependencies include Navigation Compose, Retrofit, OkHttp, WorkManager, and AndroidX Lifecycle.

- Minimum SDK: 26
- Compile SDK: 37
- Target SDK: 34
- Java compatibility: 17

## Architecture

The app uses Clean Architecture with MVVM, repositories, and use cases:

- **Domain** (`app/src/main/java/com/example/music_app/domain`): App models, repository interfaces, and use cases. This layer describes app operations without tying them to the UI or backend implementation.
- **Data** (`app/src/main/java/com/example/music_app/data`): Repository implementations, Supabase access, paging, Room persistence, and model mappers.
- **Presentation** (`app/src/main/java/com/example/music_app/presentation`): Compose screens and ViewModels that present state and handle user actions.
- **App and shared UI** (`app/src/main/java/com/example/music_app/app`, `.../components`): App navigation and reusable UI components.
- **Dependency injection** (`app/src/main/java/com/example/music_app/di`): Hilt modules. Hilt code generation uses KSP.

```text
com/example/music_app/
├── app/             # App shell and Navigation Compose setup
├── components/      # Shared UI components
├── data/
│   ├── local/       # Room database and local persistence
│   ├── mapper/      # Data-to-domain mapping
│   ├── paging/      # Paging source
│   ├── remote/      # Media3 service and controller
│   └── repository/  # Repository implementations
├── di/              # Hilt modules
├── domain/
│   ├── model/       # Domain models
│   ├── repository/  # Repository interfaces
│   └── usecases/    # App use cases
├── presentation/    # Screens and ViewModels
├── theme/           # Compose theme, colors, and typography
└── utils/           # Responsive layout helpers
```

## Backend (Supabase)

The Android app initializes Supabase Auth, PostgREST, and Storage. Repository code accesses these database resources:

- `music` and its related `media` data
- `music_singers` and `singers`
- `likes`
- `playlists` and `playlist_songs`
- `reviews`

The seed file also creates a public Storage bucket named `songs`.

### Row Level Security

**TODO:** The repository does not currently contain a populated schema or migration defining database policies. Confirm that Row Level Security (RLS) is enabled and appropriate policies are configured for the tables and Storage bucket before using a hosted project. In particular, verify that user-owned likes, playlists, playlist songs, and reviews are restricted to their owners where appropriate.

### Supabase CLI files

The `supabase/` directory contains the Supabase CLI configuration and `seed.sql`. The CLI config enables seeding from `seed.sql` during a local database reset. The checked-in `supabase/schema.sql` is currently empty, and there are no schema migrations in the repository.

**TODO:** Add the database schema and policies before attempting to initialize a database from this repository. The seed contains local development Storage URLs (`127.0.0.1`), so update the song URLs or seed data before using it with a hosted project.

## Getting Started

### Prerequisites

- Android Studio with support for the project’s Android Gradle Plugin and Android SDK 37.
- JDK 17.
- Supabase CLI.
- A Supabase project.

**TODO:** Add a tested Android Studio version.

### Clone the repository

```bash
git clone https://github.com/SinghVanshraj/Music-App.git
cd Music-App
```

### Configure Supabase

1. Create a Supabase project.
2. Configure email authentication in the project’s Auth settings:
   - Set the **Site URL** to the URL for your verification page.
   - Enable **Confirm email** to require email confirmation.
3. Add the database schema and RLS policies before seeding. The checked-in `supabase/schema.sql` is empty, so the schema must be supplied before this step can succeed.
4. For local Supabase development, after adding the schema and confirming the seed data is suitable, start the local stack and apply the configured seed:

   ```bash
   supabase start
   supabase db reset
   ```

   `supabase db reset` applies local migrations and runs the configured `supabase/seed.sql`. The current seed references local Storage URLs and is intended for local development.

5. To link the CLI to a hosted project:

   ```bash
   supabase login
   supabase link --project-ref <your-project-ref>
   ```

   **TODO:** Add and review database migrations before using `supabase db push` to apply schema changes to a hosted project. The current repository does not include populated migrations. Do not assume the local seed is suitable for the hosted database.

### Add app configuration

The app’s Gradle configuration reads `SUPABASE_URL` and `SUPABASE_KEY` from `local.properties` and exposes them through `BuildConfig`. Create or update `local.properties` in the project root:

```properties
SUPABASE_URL=your_supabase_project_url
SUPABASE_KEY=your_supabase_publishable_key
```

Use the project’s publishable client key; never put a `service_role` key or other secret in the Android app. Do not commit real credentials. Keep `local.properties` out of version control.

### Run the app

Open the project in Android Studio, sync Gradle, and run the `app` configuration on an Android 8.0 (API 26) or later emulator or device.

## Screenshots

| Screen | Screenshot |
| --- | --- |
| Home | TODO |
| Search | TODO |
| Player | TODO |
| Library | TODO |

## Known Limitations

- Supabase’s built-in email service is limited to 2 emails per hour and sends only to organization team members. Configure a custom SMTP provider for broader email delivery.
- The checked-in `supabase/schema.sql` is empty; database schema and RLS policies need to be supplied before setting up a database from this repository.
- The checked-in seed data uses local Storage URLs and must be adapted before use with a hosted project.

## Upcoming Features

### Playback
- Download songs for offline listening
- Offline library support
- Lyrics support

### Queue
- Reshuffle queued songs
- Advanced queue editing

### Customization
- Additional UI and theme customization

### Administration
- Admin tools for managing music and users

## License

TODO: Add a license.
