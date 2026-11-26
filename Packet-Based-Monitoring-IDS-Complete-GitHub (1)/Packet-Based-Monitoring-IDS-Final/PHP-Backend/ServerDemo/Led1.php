<?php
// Credentials are supplied through server environment variables; see .env.example.
require_once __DIR__ . '/config.php';
$dbConfig = ids_database_config('legacy');
$servername = $dbConfig['host'];
$username = $dbConfig['user'];
$password = $dbConfig['password'];
$dbname = $dbConfig['name'];

 mysql_connect("localhost",$username,$password);
 @mysql_select_db($dbname);

date_default_timezone_set('Asia/Kolkata');
$data= $_GET['data'];
$date=date("Y/m/d");
$time=date("h:i:sa");



$query = "insert into sound(data,date,time) values('$data','$date','$time')";


$result1=mysql_query($query);

if(!$result1){

echo mysql_error();

}else{

$status=1;
}
echo $status;


?>
