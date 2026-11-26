<html>
<head>
<link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css" integrity="sha384-BVYiiSIFeK1dGmJRAkycuHAHRg32OmUcww7on3RYdg4Va+PmSTsz/K68vbdEjh4u" crossorigin="anonymous">
</head>
<body>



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

$query=mysql_query("select * from LED2");
$result=mysql_query($query);
$motor1="";
$motor2="";
$motor3="";
$motor4="";

while($record=mysql_fetch_array($result)){

$motor1=$record['Motor1'];
$motor2=$record['Motor2'];;
$motor3=$record['Motor3'];;
$motor4=$record['Motor4'];;

}
?>
<div class="container">
<div class="row">
<div class="col-md-4">

</div>

<div class="col-md-4">
<form>
<?php if($motor1=="0"){  ?>
<input type="submit" value="On First Motor" name="button">

<?php }  ?>
<br/>
<input type="submit" value="On First Motor" name="button">
<br/>
<input type="submit" value="On First Motor" name="button">

</form>
</div>
<div class="col-md-4">

</div>
</div>

</div>

</body>

</html>
