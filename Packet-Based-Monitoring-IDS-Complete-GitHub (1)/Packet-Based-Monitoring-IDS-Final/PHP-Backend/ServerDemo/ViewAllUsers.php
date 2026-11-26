<?php
require_once __DIR__ . '/config.php';
$conn = ids_db_connect('ids');

// Password hashes are intentionally excluded from this endpoint.
$result = $conn->query('SELECT uid, Name, Email, Contact FROM User ORDER BY uid');
$rows = [];
while ($row = $result->fetch_assoc()) {
    $rows[] = $row;
}

ids_json(['user_info' => $rows]);
