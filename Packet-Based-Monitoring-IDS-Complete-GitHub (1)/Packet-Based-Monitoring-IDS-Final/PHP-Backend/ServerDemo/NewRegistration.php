<?php
require_once __DIR__ . '/config.php';
$conn = ids_db_connect('ids');

$name = ids_input('name');
$email = ids_input('email');
$contact = ids_input('cnum');
$plainPassword = ids_input_raw('pass');

if ($name === '' || $email === '' || $contact === '' || $plainPassword === ''
    || !filter_var($email, FILTER_VALIDATE_EMAIL) || strlen($plainPassword) < 8) {
    http_response_code(400);
    exit('Invalid registration details');
}

$check = $conn->prepare('SELECT uid FROM User WHERE Email = ? LIMIT 1');
$check->bind_param('s', $email);
$check->execute();
$exists = $check->get_result()->fetch_assoc();
$check->close();

if ($exists) {
    http_response_code(409);
    exit('Email already registered');
}

$passwordHash = password_hash($plainPassword, PASSWORD_DEFAULT);
$stmt = $conn->prepare(
    'INSERT INTO User (Name, Email, Contact, Password) VALUES (?, ?, ?, ?)'
);
$stmt->bind_param('ssss', $name, $email, $contact, $passwordHash);
$stmt->execute();
$stmt->close();

// Preserve the legacy plain-text success response expected by the current app.
echo 'Hello';
