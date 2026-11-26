
<!DOCTYPE HTML>
<html>
<head>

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
    
  
        
   
         
        
  </head>
  
   <body>
       <table>
           <tr>
               <td>Date</td>
               <td>Sound Value</td>
               <td>Time</td>
           </tr>
  <?php 
header("Content-type: text/csv");
header("Content-Disposition: attachment; filename=file.csv");
header("Pragma: no-cache");
header("Expires: 0");
     while($record=mysql_fetch_array($result)){
     ?>

     
        <tr>
               <td><?php echo $record['date'];   ?></td>
               <td><?php echo $record['data'];   ?></td>
               <td><?php echo $record['time'];   ?></td>
           </tr>
       
       <?php

     }

     ?>
     </table>
    
</body>
</body>
</html>
