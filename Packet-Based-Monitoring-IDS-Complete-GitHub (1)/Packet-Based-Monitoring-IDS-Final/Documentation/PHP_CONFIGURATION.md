# PHP backend configuration

The PHP backend reads database credentials from environment variables. The helper is in `PHP-Backend/ServerDemo/config.php`.

## Main IDS database
Set on the hosting account:
- `IDS_DB_HOST`
- `IDS_DB_USER`
- `IDS_DB_PASSWORD`
- `IDS_DB_NAME`

## Legacy database profile
Only configure `LEGACY_DB_*` if you verify that a retained legacy module belongs to the project and is authorized to use that separate database.

## Important
- Do not upload a real `.env` file to GitHub.
- Do not paste replacement passwords or API keys into chat.
- Rotate credentials that appeared in the original PHP source.
- On shared hosting where environment variables cannot be set in the control panel, use a configuration file outside `public_html` with restrictive permissions, and include it from `config.php`. Do not place secrets in a publicly served file.
