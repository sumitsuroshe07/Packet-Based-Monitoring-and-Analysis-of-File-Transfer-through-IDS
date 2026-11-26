<?php
	$id = $_POST["regid"];
	$con = mysql_connect("localhost","username","password");
	mysql_select_db("database_name",$con);
// replace sql query according to your mysql table
	mysql_query("INSERT INTO gcmreguser VALUES('".$id."')");
        echo "successs";

	
	
	
?>