<?php
require_once __DIR__ . '/config.php';
$conn = ids_db_connect('ids');

$toId = ids_input('toid');
if ($toId === '') {
    ids_json(['user_info' => []], 400);
    exit;
}

$stmt = $conn->prepare('SELECT * FROM Message WHERE ToId = ? ORDER BY mid DESC');
$stmt->bind_param('s', $toId);
$stmt->execute();
$result = $stmt->get_result();

$rows = [];
while ($row = $result->fetch_assoc()) {
    $rows[] = $row;
}
$stmt->close();

ids_json(['user_info' => $rows]);
