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

 $query="select * from LED where id=7";

$result=mysql_query($query);

$data1="";
while($record=mysql_fetch_array($result)){

//echo "Seat Belt Status : ". $record['Status']+"<br/>";
$data1=$record['Status'];
}

echo "<h4>Seat Belt Status :".$data1."</h4>";



//-------------------------------------------------------------
 $query2="select * from LED where id=13";

$result=mysql_query($query2);

$data2="";
while($record=mysql_fetch_array($result)){

//echo "Seat Belt Status : ". $record['Status']+"<br/>";
$data2=$record['Status'];
}

echo "<h4>Alcohol Level  :".$data2."</h4>";


//-----------------------------------------------------------------------

//-------------------------------------------------------------
$query3="select * from LED where id=8";

$result=mysql_query($query3);

$data3="";
while($record=mysql_fetch_array($result)){

//echo "Seat Belt Status : ". $record['Status']+"<br/>";
$data3=$record['Status'];
}

echo "<h4>Accident Status  :".$data3."</h4>";




//-------------------------------------------------------------
$query3="select * from LED where id=9";

$result=mysql_query($query3);

$lat="";
while($record=mysql_fetch_array($result)){

//echo "Seat Belt Status : ". $record['Status']+"<br/>";
$lat=$record['Status'];
}

//-------------------------------------------------------------
$query3="select * from LED where id=10";

$result=mysql_query($query3);

$lag="";
while($record=mysql_fetch_array($result)){

//echo "Seat Belt Status : ". $record['Status']+"<br/>";
$lag=$record['Status'];
}

?>
<a href="http://maps.google.com/maps?q=<?php echo $lat;?>,<?php echo $lag;?>"><input type="submit" value="Show on Google"></a>









