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

date_default_timezone_set("America/New_York");
//echo "The time is " . date("h:i:sa");


$date11= "". date("Y/m/d") ."". date("h:i:sa");

$status= $_GET['voltage'];


$query = "insert into Voltage(Voltage,TDate)values('$status','$date11')";


$result1=mysql_query($query);

if(!$result1){

echo mysql_error();

}else{

$status=1;
}
echo $status;


?>
