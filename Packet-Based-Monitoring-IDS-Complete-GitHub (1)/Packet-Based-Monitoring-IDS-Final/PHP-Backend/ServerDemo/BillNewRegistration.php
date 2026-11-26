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


$uname=$_GET['uname'];
$number=$_GET['number'];
$buno=$_GET['buno'];
$consumerno=$_GET['sonsumer'];
$emailid=$_GET['emailid'];

$query="insert into BillUserData(name,Contact_Number,BU_Number,Consumer_Number,Emailid,Password) values('$uname','$number','$buno','$consumerno',
'$emailid','$password')";


$result=mysql_query($query);

if(!$result){
    
    echo mysql_error();
}else{
    echo 1;
}


?>
