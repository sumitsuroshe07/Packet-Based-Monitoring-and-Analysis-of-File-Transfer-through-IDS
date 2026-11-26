<?php
// Credentials are supplied through server environment variables; see .env.example.
require_once __DIR__ . '/config.php';
$dbConfig = ids_database_config('legacy');
$servername = $dbConfig['host'];
$username = $dbConfig['user'];
$password = $dbConfig['password'];
$dbname = $dbConfig['name'];

 $conn=mysqli_connect("localhost",$username,$password,$dbname);

$result=mysql_query($query);


while($record=mysql_fetch_array($result)){

echo $record['Status'];

}

if(!$result){

echo mysql_error();

}else{

$status=1;
}

?>
