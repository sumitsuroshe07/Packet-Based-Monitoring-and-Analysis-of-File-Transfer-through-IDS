<?php
require_once __DIR__ . '/config.php';
$conn = ids_db_connect('ids');

$result = $conn->query('SELECT * FROM Message ORDER BY mid DESC');
$rows = [];
while ($row = $result->fetch_assoc()) {
    $rows[] = $row;
}

ids_json(['user_info' => $rows]);
