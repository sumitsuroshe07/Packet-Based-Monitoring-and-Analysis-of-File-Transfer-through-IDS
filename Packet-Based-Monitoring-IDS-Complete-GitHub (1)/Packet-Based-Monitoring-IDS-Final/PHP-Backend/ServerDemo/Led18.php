<?php
// Credentials are supplied through server environment variables; see .env.example.
require_once __DIR__ . '/config.php';
$dbConfig = ids_database_config('legacy');
$servername = $dbConfig['host'];
$username = $dbConfig['user'];
$password = $dbConfig['password'];
$dbname = $dbConfig['name'];



$conn=mysqli_connect("localhost",$username,$password,$dbname);

$status= $_GET['status'];
$temp= $_GET['temp'];

$query = "UPDATE LED SET Status='$status',IP='$temp' WHERE id=18";


$result1=mysqli_query($conn,$query);

if(!$result1){

echo mysql_error();

}else{

$status=1;
}
echo $status;


?>
