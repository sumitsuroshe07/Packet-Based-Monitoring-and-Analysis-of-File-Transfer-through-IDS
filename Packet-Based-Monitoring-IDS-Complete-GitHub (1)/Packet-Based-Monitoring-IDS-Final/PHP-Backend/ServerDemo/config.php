<?php
declare(strict_types=1);

/**
 * Database connection helper.
 * Configure IDS_DB_* and (only if required) LEGACY_DB_* as server environment
 * variables. Never commit real credentials or a .env file.
 */
function ids_db_connect(string $profile = 'ids'): mysqli
{
    mysqli_report(MYSQLI_REPORT_ERROR | MYSQLI_REPORT_STRICT);

    $prefix = ($profile === 'legacy') ? 'LEGACY_DB_' : 'IDS_DB_';
    $host = getenv($prefix . 'HOST') ?: 'localhost';
    $user = getenv($prefix . 'USER') ?: '';
    $pass = getenv($prefix . 'PASSWORD') ?: '';
    $name = getenv($prefix . 'NAME') ?: '';

    if ($user === '' || $pass === '' || $name === '') {
        error_log('Missing database environment configuration for profile: ' . $profile);
        http_response_code(500);
        exit('Server configuration error.');
    }

    try {
        $conn = new mysqli($host, $user, $pass, $name);
        $conn->set_charset('utf8mb4');
        return $conn;
    } catch (mysqli_sql_exception $e) {
        error_log('Database connection failed (' . $profile . '): ' . $e->getMessage());
        http_response_code(500);
        exit('Database connection failed.');
    }
}

/**
 * Temporary compatibility helper: the current Android app sends parameters
 * in the URL even though it uses HTTP POST. Prefer POST; GET remains supported
 * until the Android client is migrated to request bodies.
 */
function ids_database_config(string $profile = 'ids'): array
{
    $prefix = ($profile === 'legacy') ? 'LEGACY_DB_' : 'IDS_DB_';
    return [
        'host' => getenv($prefix . 'HOST') ?: 'localhost',
        'user' => getenv($prefix . 'USER') ?: '',
        'password' => getenv($prefix . 'PASSWORD') ?: '',
        'name' => getenv($prefix . 'NAME') ?: '',
    ];
}

function ids_input(string $key, string $default = ''): string
{
    $value = $_POST[$key] ?? $_GET[$key] ?? $default;
    return is_scalar($value) ? trim((string) $value) : $default;
}

function ids_input_raw(string $key, string $default = ''): string
{
    $value = $_POST[$key] ?? $_GET[$key] ?? $default;
    return is_scalar($value) ? (string) $value : $default;
}

function ids_json(array $payload, int $status = 200): void
{
    http_response_code($status);
    header('Content-Type: application/json; charset=utf-8');
    echo json_encode($payload, JSON_UNESCAPED_UNICODE | JSON_INVALID_UTF8_SUBSTITUTE);
}
