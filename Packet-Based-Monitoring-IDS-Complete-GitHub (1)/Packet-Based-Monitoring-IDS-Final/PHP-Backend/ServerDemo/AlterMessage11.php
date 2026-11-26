<?php
require_once __DIR__ . '/config.php';
$conn = ids_db_connect('ids');

$messageId = filter_var(ids_input('mid'), FILTER_VALIDATE_INT);
$message = ids_input_raw('message');

if ($messageId === false || $messageId === null || $messageId < 1) {
    http_response_code(400);
    exit('Invalid message ID');
}

$stmt = $conn->prepare('UPDATE Message SET AltMessage = ? WHERE mid = ?');
$stmt->bind_param('si', $message, $messageId);
$stmt->execute();
$stmt->close();

// Preserve the message ID response expected by the existing Android activity.
echo (string) $messageId;
