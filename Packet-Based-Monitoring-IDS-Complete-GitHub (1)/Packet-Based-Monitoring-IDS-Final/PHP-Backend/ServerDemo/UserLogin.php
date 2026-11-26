<?php
require_once __DIR__ . '/config.php';
$conn = ids_db_connect('ids');

$email = ids_input('uname');
$plainPassword = ids_input_raw('pass');

if ($email === '' || $plainPassword === '') {
    ids_json(['user_info' => []], 400);
    exit;
}

$stmt = $conn->prepare(
    'SELECT uid, Name, Email, Contact, Password FROM User WHERE Email = ? LIMIT 1'
);
$stmt->bind_param('s', $email);
$stmt->execute();
$result = $stmt->get_result();
$user = $result->fetch_assoc();
$stmt->close();

if (!$user) {
    ids_json(['user_info' => []]);
    exit;
}

$storedPassword = (string) $user['Password'];
$isModernHash = password_get_info($storedPassword)['algo'] !== null;
$valid = $isModernHash
    ? password_verify($plainPassword, $storedPassword)
    : hash_equals($storedPassword, $plainPassword);

/*
 * Transitional migration: when an existing plaintext password is used
 * successfully, replace it with a password_hash() value. New registrations
 * are hashed immediately. Remove this legacy branch after all accounts have
 * migrated or users have reset their passwords.
 */
if ($valid && !$isModernHash) {
    $newHash = password_hash($plainPassword, PASSWORD_DEFAULT);
    $update = $conn->prepare('UPDATE User SET Password = ? WHERE uid = ?');
    $update->bind_param('si', $newHash, $user['uid']);
    $update->execute();
    $update->close();
}

if (!$valid) {
    ids_json(['user_info' => []]);
    exit;
}

// Never return the password hash to the Android client.
unset($user['Password']);
ids_json(['user_info' => [$user]]);
