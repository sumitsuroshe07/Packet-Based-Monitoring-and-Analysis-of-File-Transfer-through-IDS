<?php
// Credentials are supplied through server environment variables; see .env.example.
require_once __DIR__ . '/config.php';
$dbConfig = ids_database_config('legacy');
$servername = $dbConfig['host'];
$username = $dbConfig['user'];
$password = $dbConfig['password'];
$dbname = $dbConfig['name'];

 $conn=mysqli_connect("localhost",$username,$password,$dbname);

 
$query="select * from VerticalGarden where did='1'";

$result=mysqli_query($conn,$query);


while($record=mysqli_fetch_assoc($result)){

$json['user_info'][]=$record;

}

echo json_encode($json);


?>
