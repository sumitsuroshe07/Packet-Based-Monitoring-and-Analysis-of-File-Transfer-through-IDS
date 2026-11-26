<?php
require_once __DIR__ . '/config.php';
$conn = ids_db_connect('legacy');

$statusValue = ids_input('status');
$temp = ids_input('temp');

if ($statusValue === '') {
    http_response_code(400);
    exit('Missing LED status');
}

if ($temp !== '') {
    $stmt = $conn->prepare('UPDATE LED SET Status = ?, IP = ? WHERE id = 10');
    $stmt->bind_param('ss', $statusValue, $temp);
} else {
    // Preserve the current IP value when the Android client does not send one.
    $stmt = $conn->prepare('UPDATE LED SET Status = ? WHERE id = 10');
    $stmt->bind_param('s', $statusValue);
}
$stmt->execute();
$stmt->close();

echo '1';
