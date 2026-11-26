# BigRock hosting and Android URL configuration

BigRock is the hosting provider, not the API URL itself. The Android app needs the domain/subdomain attached to the BigRock hosting account and the directory where the PHP files are deployed.

## Deploy PHP

1. Sign in to your BigRock hosting control panel.
2. Open the file manager (or use SFTP) and locate the website document root, commonly `public_html`.
3. Upload the contents of `PHP-Backend/ServerDemo/` into a directory such as `public_html/ServerDemo/`.
4. Ensure PHP is enabled for the hosting plan.
5. Create or select the MySQL database and database user in the hosting control panel.
6. Import `Database/schema_all_tables.sql` using phpMyAdmin.
7. Configure the PHP environment values described in `PHP_CONFIGURATION.md`. If your hosting plan does not support environment variables, store secrets in a configuration file outside the public web root with restrictive permissions and include it securely from the PHP configuration helper. Do not publish that file.

## Configure Android

Edit:

`Android-App/app/src/main/java/com/example/hvpmapp/DbParameter.java`

Replace:

`https://YOUR_DOMAIN/ServerDemo/`

with the real HTTPS base URL for the deployed PHP folder, for example:

`https://your-domain.example/ServerDemo/`

The example domain above is illustrative only. Do not use it as your actual server address.

## Verify before demo

- Open a harmless PHP health/test endpoint or a known endpoint in a browser to confirm the domain and folder path resolve.
- Test login and registration with test accounts.
- Send a message between two test accounts.
- Verify the altered-message scenario and confirm the Android alert sound plays.
- Test upload/download only after configuring safe storage and access controls.

Never commit BigRock/cPanel passwords, MySQL credentials, API keys, user records, uploaded documents, or production backups to GitHub.
