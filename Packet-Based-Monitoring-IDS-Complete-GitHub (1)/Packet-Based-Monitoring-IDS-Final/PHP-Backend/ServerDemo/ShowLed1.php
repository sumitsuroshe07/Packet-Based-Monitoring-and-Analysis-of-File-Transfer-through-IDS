<?php
// Credentials are supplied through server environment variables; see .env.example.
require_once __DIR__ . '/config.php';
$dbConfig = ids_database_config('legacy');
$servername = $dbConfig['host'];
$username = $dbConfig['user'];
$password = $dbConfig['password'];
$dbname = $dbConfig['name'];

$page = $_SERVER['PHP_SELF'];
$sec = "4";
?>
<!DOCTYPE HTML>
<html>
<head>
 <meta http-equiv="refresh" content="<?php echo $sec?>;URL='<?php echo $page?>'">
 
 </head>
<body>
    
    <?php
    
 mysql_connect("localhost",$username,$password);
 @mysql_select_db($dbname);
    
    
$query = "select * from sound";


$result=mysql_query($query);



$result1=mysql_query($query);

if(!$result1){

echo mysql_error();

}else{

$status=1;
}
    
    
    ?>
    
    
  <head>
    
    <script type="text/javascript" src="https://www.gstatic.com/charts/loader.js"></script>
    <script type="text/javascript">
      google.charts.load('current', {'packages':['corechart']});
      google.charts.setOnLoadCallback(drawChart);

      function drawChart() {
        var data = google.visualization.arrayToDataTable([
          ['Time', 'Frequency', ''],
        
     <?php 
     
     while($record=mysql_fetch_array($result)){
     ?>

     
        ['<?php   echo $record['time'];?>', <?php   echo $record['data'];?>, 0],
       
       <?php

     }

     ?>
         
        ]);

        var options = {
          title: 'Voice Performance',
          curveType: 'function',
          legend: { position: 'bottom' }
        };

        var chart = new google.visualization.LineChart(document.getElementById('curve_chart'));

        chart.draw(data, options);
      }
    </script>
  </head>
  
    <div id="curve_chart" style="width: 900px; height: 500px"></div>
 <?php
 if(isset($_GET['sub'])){
 mysql_connect("localhost",$username,$password);
 @mysql_select_db($dbname);
    
    $query="delete from sound";
    
    $result1=mysql_query($query);

if(!$result1){

echo mysql_error();

}else{

?>
<script>

alert("Records Deleted Sucessfully");

</script>
<?php
}
 }
 
 ?>
<form >
<input type="submit" value="Clear All Recorded Data" name="sub">
</form>
    
</body>
</body>
</html>
