# Packet-Based Monitoring and Analysis of File Transfer through IDS

This repository combines the Android application from the original `IDS` project folder with the recovered PHP backend from the BigRock server backup and the structure-only MySQL database export.

## What this project does

The Android application communicates with PHP endpoints hosted on a web server (the user's hosting provider is BigRock). The backend stores and retrieves message data from MySQL. The Android chat screen compares the received `Message` and `AltMessage` text values. When they differ, it displays an **Altered Message** warning and plays the bundled alert sound.

**Implementation accuracy:** In the reviewed Android source (`ShowChat.java`), the detection currently compares the two message strings after trimming whitespace. A cryptographic hash (for example SHA-256) comparison was not verified in the supplied source. The reviewed screen displays an alteration warning and plays a sound; a separate Android `AlertDialog` popup was not found. Do not claim hash-based verification or a separate popup as implemented unless you add and test them.

## Repository structure

```text
Packet-Based-Monitoring-IDS/
├── Android-App/                 # Android Studio project copied from IDS
│   ├── app/
│   ├── gradle/
│   ├── gradlew
│   └── build.gradle.kts
├── PHP-Backend/
│   └── ServerDemo/              # Recovered PHP backend from BigRock backup
├── Database/
│   └── schema_all_tables.sql    # Structure-only SQL export; no user records
├── Documentation/
│   ├── FEATURE_INVENTORY.md
│   ├── PHP_CONFIGURATION.md
│   ├── PRE_PUBLICATION_CHECKLIST.md
│   └── SECURITY_REVIEW.md
├── .gitignore
└── README.md
```

## Technology stack

- Android Studio, Java and XML
- PHP backend
- MySQL / phpMyAdmin
- HTTP API communication (use HTTPS when deployed)

## Configure the BigRock server URL

BigRock is the hosting provider; Android still needs the actual domain or subdomain connected to your BigRock hosting account.

1. Upload the contents of `PHP-Backend/ServerDemo/` to the intended server directory, for example `public_html/ServerDemo/`.
2. Configure the PHP database settings on the hosting account using the instructions in `Documentation/PHP_CONFIGURATION.md`.
3. Import `Database/schema_all_tables.sql` into the intended MySQL database. This export contains table structures only, not user accounts or messages.
4. In Android Studio, open `Android-App/`.
5. Open `app/src/main/java/com/example/hvpmapp/DbParameter.java`.
6. Replace `https://YOUR_DOMAIN/ServerDemo/` with the actual HTTPS URL of the deployed `ServerDemo` directory. Example format: `https://your-domain.example/ServerDemo/`.
7. Confirm endpoint paths and test the app against a staging database before using real data.

Do not put BigRock/cPanel passwords or MySQL credentials in Android source code or GitHub. Do not send credentials in chat.

## Backend and database notes

- The PHP backup contains 89 original PHP files. The prepared backend retains all of those PHP files and adds a shared `config.php` helper.
- The SQL file contains the six table definitions recovered from the supplied phpMyAdmin structure-only export.
- Some recovered PHP modules relate to LED, billing, sensor/voltage, vertical garden, face count, dustbin and motor features. They are preserved, but their integration with the Android IDS app has not been confirmed. See `Documentation/FEATURE_INVENTORY.md`.
- The original backend referenced more than one database configuration. Only configure a legacy database profile if you verify that a retained module needs it.

## Security and testing status

This is an academic project repository and a sanitized source-review package. It is **not certified as secure or production-ready**.

- Several important PHP database operations were changed to prepared statements.
- New registrations use password hashing. A temporary legacy plaintext-password compatibility path remains in the login endpoint.
- Known hardcoded database credentials and notification secrets from the supplied source were replaced with configuration placeholders.
- Selected Android requests now send form parameters in POST request bodies.
- Authentication and authorization are incomplete across all endpoints.
- Some peripheral/legacy PHP endpoints still require security review and modernization.
- File upload/download authorization and storage require further hardening.
- The Android upload client and PHP upload endpoint still need integration testing.
- The Android Gradle build and live Android-to-BigRock/MySQL behavior have not been verified in this environment.

Before deployment:
- Rotate any database passwords or API keys that appeared in the original source or hosting account.
- Keep real secrets and private user data out of GitHub.
- Use HTTPS and a staging database.
- Test login, registration, sending/receiving messages, alteration alert and sound, file transfer, and any peripheral modules you intend to demonstrate.

See `Documentation/PRE_PUBLICATION_CHECKLIST.md` for the source comparison and test results.
