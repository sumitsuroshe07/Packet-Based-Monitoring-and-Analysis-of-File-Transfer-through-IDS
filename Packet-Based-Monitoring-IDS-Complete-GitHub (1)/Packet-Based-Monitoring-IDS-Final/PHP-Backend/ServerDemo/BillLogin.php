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
 $pass=$_GET['pass'];
 $query="select * from BillUserData where Emailid='$uname' and Password='$pass'";

$result=mysql_query($query);

if(!$result){
    
    echo mysql_error();
}else{
    while($record=mysql_fetch_array($result)){
        
        $json['user_info'][]=$record;
    }
    
    echo json_encode($json);
}

?>
