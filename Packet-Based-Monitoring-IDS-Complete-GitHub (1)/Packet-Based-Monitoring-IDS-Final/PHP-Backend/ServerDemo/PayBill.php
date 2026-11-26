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


$cons=$_GET['cons'];
$amount=$_GET['amount'];
$date="".date("Y/m/d") ." " . date("h:i:sa");

$query="insert into PaidBill(Consume,Amount,TDate) values('$cons','$amount','$date')";


$result=mysql_query($query);

if(!$result){
    
    echo mysql_error();
}else{
    echo 1;
}


?>
