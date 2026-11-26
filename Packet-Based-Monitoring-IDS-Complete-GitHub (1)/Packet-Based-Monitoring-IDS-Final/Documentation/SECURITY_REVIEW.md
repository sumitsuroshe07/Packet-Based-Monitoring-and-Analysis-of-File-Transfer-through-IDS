# Security review notes

## Applied in this revision
- Android login, registration, send-message, alter-message, received-message lookup and LED 10 requests now send URL-encoded form parameters in POST request bodies rather than URL query strings. Configure and verify HTTPS on the deployed host.
- Shared `mysqli` connection helper with strict error reporting and `utf8mb4`.
- Environment-variable database credentials (`IDS_DB_*`, `LEGACY_DB_*`); no real credentials committed.
- Prepared statements for request-driven SQL in `UserLogin.php`, `NewRegistration.php`, `SendMessage.php`, `ViewMessages.php`, `AlterMessage11.php`, and `upload.php`.
- Static SELECT operations in `ViewAllMessages.php`, `ViewAllUsers.php`, and `DownloadFile.php` use the shared database helper; password hashes are excluded from user listing.
- New registrations use `password_hash()`.
- Login verifies modern hashes and temporarily upgrades legacy plaintext passwords after successful login. This compatibility path must be removed after migration.
- Uploads use generated filenames, extension/size/MIME checks, safer directory permissions, and prepared metadata inserts.
- Known exposed database credentials, embedded GCM API keys and hardcoded device registration ID were removed from the repository copy; server log, registration-token file and uploaded file payloads were excluded. The legacy notification endpoint now reads notification values from environment variables and fails closed when absent.
- PHP syntax lint passed for all 90 PHP files in this prepared copy.

## Important remaining risks — do not deploy as production-secure yet
1. **HTTP parameter transport:** The reviewed Android login, registration, send-message, alter-message, received-message lookup and LED 10 requests now send URL-encoded POST bodies. PHP retains GET fallback for backward compatibility; remove it after confirming no older clients depend on it. Use HTTPS in deployment.
2. **Authentication/authorization:** Several endpoints do not verify the caller's identity or permissions. A prepared query does not prevent IDOR or unauthorized data access. Add authenticated sessions/tokens and per-user authorization.
3. **Legacy endpoints:** The full server archive includes peripheral modules not refactored in this pass. Search and replace deprecated `mysql_*` calls and dynamic SQL across every endpoint before deployment.
4. **Password migration:** New registrations are hashed. Existing plaintext passwords are rehashed on successful login. Users who never log in need a password-reset process before removing plaintext compatibility.
5. **Upload/download:** Store uploaded files outside the public web root where possible; the included uploads `.htaccess` blocks script execution and directory listing on Apache, but verify the host honors it; authorize every download; add malware/content scanning and robust file type validation. The current upload form and Retrofit upload client have mismatched parameter contracts.
6. **Secrets rotation:** Change the database password exposed in the original source and revoke/reissue any exposed GCM key. Do this on the hosting/provider side; do not put replacement secrets in Git.
7. **GCM:** Legacy Google Cloud Messaging is deprecated; replace it with a currently supported push-notification service if notifications are still required.
8. **Testing:** Test all Android screens and PHP endpoints against a staging database before deployment. Do not test changes directly against production data.

## Compatibility notes
- PHP endpoints prefer POST values but temporarily accept GET values because the current Android client places parameters in the URL.
- Existing response formats are retained where the app relies on them (`user_info` JSON, `Hello`, and message ID response).
- `UserLogin.php` no longer returns the password field.


## IDS alert behavior verified in Android source

`ShowChat.java` compares the received original message and alternate message strings after trimming whitespace. When they differ, it displays the text `Altered Message` and starts the bundled `R.raw.danger` audio. The source reviewed here does not establish a separate `AlertDialog` popup or cryptographic hash verification; document those as implemented only after adding and testing them.
