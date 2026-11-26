<?php
// Credentials are supplied through server environment variables; see .env.example.
require_once __DIR__ . '/config.php';
$dbConfig = ids_database_config('legacy');
$servername = $dbConfig['host'];
$username = $dbConfig['user'];
$password = $dbConfig['password'];
$dbname = $dbConfig['name'];

$page = $_SERVER['PHP_SELF'];
$sec = "5";
?>
<html>
    <head>
         <meta http-equiv="refresh" content="<?php echo $sec?>;URL='<?php echo $page?>'"
        <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.0/css/bootstrap.min.css">
    </head>
    
    <body>
        <div class="container">
            
            <?php
            
           
 mysql_connect("localhost",$username,$password);
 @mysql_select_db($dbname);
            
$query="select * from Voltage";

$result=mysql_query($query);
/*
while($record=mysql_fetch_array($result)){

echo $record['Voltage'];

}
      */      
   ?>
            
            <script type="text/javascript" src="https://www.gstatic.com/charts/loader.js"></script>
    <script type="text/javascript">
      google.charts.load('current', {'packages':['corechart']});
      google.charts.setOnLoadCallback(drawChart);

      function drawChart() {
        var data = google.visualization.arrayToDataTable([
          ['Time', 'Consumption', 'Expenses'],
          <?php
          while($record=mysql_fetch_array($result)){
              
              $expenses=(int)$record['Voltage']*5;
              
           ?>
          ['<?php echo $record['TDate'];?>', <?php echo $record['Voltage'];?>,     <?php echo $expenses;?>],
          
          <?php }?>

          ['2016',  1030,      540]
        ]);

        var options = {
          title: 'Company Performance',
          hAxis: {title: 'Date Time',  titleTextStyle: {color: '#333'}},
          vAxis: {minValue: 0}
        };

        var chart = new google.visualization.AreaChart(document.getElementById('chart_div'));
        chart.draw(data, options);
      }
    </script>
    <form>
        <input type="submit" value="Clear All Data" name="sub">
        
    </form>
    
    <?php
    if(isset($_GET['sub'])){
        
        $query="delete from  Voltage";

        $result=mysql_query($query);
        
        
    }
    
    
    
    
    ?>
    
     <div id="chart_div" style="width: 100%; height: 500px;"></div>
            
            
            
            
            
        </div>
        
        
        
        
        
    </body>
    
    
    
    
</html>
