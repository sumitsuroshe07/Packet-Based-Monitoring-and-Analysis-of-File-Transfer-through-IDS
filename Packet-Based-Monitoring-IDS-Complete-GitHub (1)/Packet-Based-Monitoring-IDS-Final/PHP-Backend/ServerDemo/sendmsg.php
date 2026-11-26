<?php
// please enter the api_key you received from google console
	$api_key = getenv('GCM_API_KEY') ?: '';
        $name = $_POST['name'];
        $deal = $_POST['deal'];
        $valid = $_POST['valid'];
        $address = $_POST['address'];
	
	// please enter the registration id of the device on which you want to send the message
	$registrationId = getenv('GCM_REGISTRATION_ID') ?: '';
        $registrationIDs = ($registrationId !== '') ? [$registrationId] : [];
	$message = array("name" => $name, "deal" => $deal, "valid" => $valid, "address" => $address);
        if ($api_key === '' || count($registrationIDs) === 0) {
            http_response_code(503);
            exit('Notification service is not configured.');
        }
	$url = 'https://android.googleapis.com/gcm/send'; // Legacy GCM endpoint; deprecated.
	$fields = array(
                'registration_ids'  => $registrationIDs,
                'data'              => array( "message" => $message ),
                );

	$headers = array(
					'Authorization: key=' . $api_key,
					'Content-Type: application/json');
					
					
					
	$ch = curl_init();
	curl_setopt($ch, CURLOPT_URL, $url);
	curl_setopt( $ch, CURLOPT_POST, true );
	curl_setopt( $ch, CURLOPT_HTTPHEADER, $headers);
	curl_setopt( $ch, CURLOPT_RETURNTRANSFER, true );
	curl_setopt( $ch, CURLOPT_POSTFIELDS, json_encode( $fields ) );
	$result = curl_exec($ch);
	curl_close($ch);
	
echo $result;
?>