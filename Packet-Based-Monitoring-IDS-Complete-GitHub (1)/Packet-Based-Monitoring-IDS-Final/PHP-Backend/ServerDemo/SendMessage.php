<?php
require_once __DIR__ . '/config.php';
$conn = ids_db_connect('ids');

$fromId = ids_input('fromid');
$toId = ids_input('toid');
$fromName = ids_input('fromname');
$toName = ids_input('toname');
$message = ids_input_raw('message');

if ($fromId === '' || $toId === '' || $fromName === '' || $toName === '' || $message === '') {
    http_response_code(400);
    exit('Missing message fields');
}

$stmt = $conn->prepare(
    'INSERT INTO Message (FromId, ToId, FromName, ToName, Message, AltMessage)
     VALUES (?, ?, ?, ?, ?, ?)'
);
$stmt->bind_param('ssssss', $fromId, $toId, $fromName, $toName, $message, $message);
$stmt->execute();
$stmt->close();

echo 'OK';
