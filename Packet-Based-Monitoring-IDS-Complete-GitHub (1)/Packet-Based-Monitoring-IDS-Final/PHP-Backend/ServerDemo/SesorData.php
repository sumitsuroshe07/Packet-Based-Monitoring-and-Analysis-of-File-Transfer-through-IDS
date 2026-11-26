<?php
// Credentials are supplied through server environment variables; see .env.example.
require_once __DIR__ . '/config.php';
$dbConfig = ids_database_config('legacy');
$servername = $dbConfig['host'];
$username = $dbConfig['user'];
$password = $dbConfig['password'];
$dbname = $dbConfig['name'];

 $conn=mysqli_connect("localhost",$username,$password,$dbname);
 

date_default_timezone_set('Asia/Kolkata');
$distance= $_GET['dist'];
$vibration= $_GET['vib'];
$date=date("Y/m/d");
$time=date("h:i:sa");



$query = "insert into SensorData(datetime,distance,vibrations) values('$date','$distance','$vibration')";


$result1=mysqli_query($conn,$query);

if(!$result1){

echo mysql_error();

}else{

$status=1;
}
echo $status;


?>
