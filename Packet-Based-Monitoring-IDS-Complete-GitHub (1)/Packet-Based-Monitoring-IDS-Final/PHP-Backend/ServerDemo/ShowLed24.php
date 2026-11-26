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
 $query="select * from LED Where id='24' ";

$result=mysql_query($query);


while($record=mysql_fetch_array($result)){

echo $record['Status'];

}
if(!$result1){

echo mysql_error();

}else{

$status=1;
}
echo $status;


?>
