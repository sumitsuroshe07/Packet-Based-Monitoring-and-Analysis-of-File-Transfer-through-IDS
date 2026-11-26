<?php
require_once __DIR__ . '/config.php';
$conn = ids_db_connect('ids');

$result = $conn->query('SELECT fid, fname, toid, filesize, byname FROM files ORDER BY fid DESC');
$rows = [];

while ($record = $result->fetch_assoc()) {
    $fileName = basename((string) $record['fname']);
    $filePath = __DIR__ . '/uploads/' . $fileName;

    if (is_file($filePath)) {
        $actualSize = filesize($filePath);
        $attackStatus = ((int) $actualSize === (int) $record['filesize'])
            ? 'No Attack'
            : 'Attack Done';
    } else {
        $actualSize = 0;
        $attackStatus = 'File Missing';
    }

    $record['actual_size'] = $actualSize;
    $record['attack'] = $attackStatus;
    $rows[] = $record;
}

ids_json(['user_info' => $rows]);
