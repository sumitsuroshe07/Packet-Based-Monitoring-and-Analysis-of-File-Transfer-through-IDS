<?php
require_once __DIR__ . '/config.php';
$conn = ids_db_connect('ids');

$senderName = ids_input('name');
$message = '';

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $toId = filter_var($_POST['user'] ?? null, FILTER_VALIDATE_INT);
    $postedName = trim((string) ($_POST['n1'] ?? $senderName));

    if ($toId === false || $toId === null || $toId < 1 || $postedName === '') {
        http_response_code(400);
        $message = 'Please select a valid receiver and sender name.';
    } elseif (!isset($_FILES['file']) || $_FILES['file']['error'] !== UPLOAD_ERR_OK) {
        http_response_code(400);
        $message = 'Please select a file to upload.';
    } else {
        $file = $_FILES['file'];
        $maxSize = 5 * 1024 * 1024;
        $allowed = [
            'jpg' => ['image/jpeg'],
            'jpeg' => ['image/jpeg'],
            'png' => ['image/png'],
            'pdf' => ['application/pdf'],
            'doc' => ['application/msword', 'application/x-ole-storage'],
            'docx' => ['application/vnd.openxmlformats-officedocument.wordprocessingml.document',
                       'application/zip', 'application/x-zip'],
        ];

        $originalName = (string) $file['name'];
        $extension = strtolower(pathinfo($originalName, PATHINFO_EXTENSION));
        $size = (int) $file['size'];
        $mime = '';

        if ($size < 1 || $size > $maxSize || !isset($allowed[$extension])) {
            http_response_code(400);
            $message = 'File type is not allowed or file size exceeds 5 MB.';
        } elseif (!is_uploaded_file($file['tmp_name'])) {
            http_response_code(400);
            $message = 'Invalid upload.';
        } else {
            $finfo = new finfo(FILEINFO_MIME_TYPE);
            $mime = $finfo->file($file['tmp_name']) ?: '';
            if (!in_array($mime, $allowed[$extension], true)) {
                http_response_code(400);
                $message = 'The file content does not match its extension.';
            } else {
                $uploadDir = __DIR__ . '/uploads';
                if (!is_dir($uploadDir) && !mkdir($uploadDir, 0750, true)) {
                    throw new RuntimeException('Could not create upload directory.');
                }

                // Random server-side name; never trust the original filename as a path.
                $storedName = bin2hex(random_bytes(16)) . '.' . $extension;
                $targetPath = $uploadDir . DIRECTORY_SEPARATOR . $storedName;

                if (move_uploaded_file($file['tmp_name'], $targetPath)) {
                    try {
                        $stmt = $conn->prepare(
                            'INSERT INTO files (fname, toid, filesize, byname) VALUES (?, ?, ?, ?)'
                        );
                        $stmt->bind_param('siis', $storedName, $toId, $size, $postedName);
                        $stmt->execute();
                        $stmt->close();
                        $message = 'File uploaded and shared successfully.';
                    } catch (Throwable $e) {
                        @unlink($targetPath);
                        error_log('File metadata insert failed: ' . $e->getMessage());
                        http_response_code(500);
                        $message = 'File upload could not be completed.';
                    }
                } else {
                    http_response_code(500);
                    $message = 'File upload failed.';
                }
            }
        }
    }
}

$usersResult = $conn->query('SELECT uid, Name FROM User ORDER BY Name');
?>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Upload &amp; Share File</title>
<style>
body{margin:0;font-family:Arial,sans-serif;background:linear-gradient(135deg,#4e73df,#1cc88a);display:flex;justify-content:center;align-items:center;min-height:100vh}
.card{background:#fff;padding:30px;border-radius:15px;width:90%;max-width:400px;text-align:center;box-shadow:0 10px 25px rgba(0,0,0,.2)}
select,input,button{box-sizing:border-box;width:100%;padding:10px;margin:10px 0}
button{border:0;border-radius:8px;background:#4e73df;color:#fff;font-size:16px;cursor:pointer}
.message{margin-top:15px;font-weight:bold}
</style>
</head>
<body>
<div class="card">
<h2>Upload &amp; Share File</h2>
<form method="POST" enctype="multipart/form-data">
<label for="sender">Sender name</label>
<input id="sender" type="text" name="n1" maxlength="100"
       value="<?= htmlspecialchars($senderName, ENT_QUOTES | ENT_SUBSTITUTE, 'UTF-8') ?>" required>
<label for="receiver">Select receiver</label>
<select id="receiver" name="user" required>
<option value="">Select User</option>
<?php while ($row = $usersResult->fetch_assoc()): ?>
<option value="<?= (int) $row['uid'] ?>"><?= htmlspecialchars($row['Name'], ENT_QUOTES | ENT_SUBSTITUTE, 'UTF-8') ?></option>
<?php endwhile; ?>
</select>
<label for="file">Choose file (JPG, PNG, PDF, DOC, DOCX; max 5 MB)</label>
<input id="file" type="file" name="file" accept=".jpg,.jpeg,.png,.pdf,.doc,.docx" required>
<button type="submit">Upload &amp; Share</button>
</form>
<?php if ($message !== ''): ?>
<div class="message" role="status"><?= htmlspecialchars($message, ENT_QUOTES | ENT_SUBSTITUTE, 'UTF-8') ?></div>
<?php endif; ?>
</div>
</body>
</html>
