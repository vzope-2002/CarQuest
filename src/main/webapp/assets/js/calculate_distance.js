


var rentValue;
var totalRent;
var dt;
 window.onload = function() {
	   
	   var ownerName = sessionStorage.getItem('ownerName');
		//console.log(ownerName);
		document.getElementById("ownerName").value=ownerName;
		console.log(document.getElementById("ownerName").value);
       rentValue = parseInt(sessionStorage.getItem('rent'));
		console.log(rentValue);
        };

let distance1;
let totalDistance;

// Function to fetch coordinates for a given city name
function fetchCoordinates(cityName) {
    const url = `https://nominatim.openstreetmap.org/search.php?q=${cityName}&format=json`;

    return fetch(url)
        .then(response => {
            if (!response.ok) {
                throw new Error('Network response was not ok');
            }
            return response.json();
        })
        .then(data => {
            if (data.length > 0) {
                const latitude = parseFloat(data[0].lat);
                const longitude = parseFloat(data[0].lon);
                return { latitude, longitude };
            } else {
                throw new Error('City not found');
            }
        });
}

// Function to calculate distance between two points using Vincenty's formula
function calculateDistance(lat1, lon1, lat2, lon2) {
    const a = 6378137; // Equatorial radius in meters
    const f = 1 / 298.257223563; // Flattening of the ellipsoid
    const b = (1 - f) * a; // Polar radius in meters
    const phi1 = lat1 * Math.PI / 180;
    const phi2 = lat2 * Math.PI / 180;
    const lambda1 = lon1 * Math.PI / 180;
    const lambda2 = lon2 * Math.PI / 180;

    const L = lambda2 - lambda1;
    const tanU1 = (1 - f) * Math.tan(phi1);
    const cosU1 = 1 / Math.sqrt((1 + tanU1 * tanU1));
    const sinU1 = tanU1 * cosU1;
    const tanU2 = (1 - f) * Math.tan(phi2);
    const cosU2 = 1 / Math.sqrt((1 + tanU2 * tanU2));
    const sinU2 = tanU2 * cosU2;

    let lambda = L;
    let iterLimit = 100;
    let cosSqAlpha;
    let sinSigma;
    let cos2SigmaM;
    let cosSigma;
    let sigma;
    let lambdaP; // Define lambdaP here

    do {
        const sinLambda = Math.sin(lambda);
        const cosLambda = Math.cos(lambda);
        sinSigma = Math.sqrt((cosU2 * sinLambda) * (cosU2 * sinLambda) +
            (cosU1 * sinU2 - sinU1 * cosU2 * cosLambda) *
            (cosU1 * sinU2 - sinU1 * cosU2 * cosLambda));
        if (sinSigma === 0) {
            return 0; // Co-incident points
        }
        cosSigma = sinU1 * sinU2 + cosU1 * cosU2 * cosLambda;
        sigma = Math.atan2(sinSigma, cosSigma);
        const sinAlpha = cosU1 * cosU2 * sinLambda / sinSigma;
        cosSqAlpha = 1 - sinAlpha * sinAlpha;
        cos2SigmaM = cosSigma - 2 * sinU1 * sinU2 / cosSqAlpha;
        const C = f / 16 * cosSqAlpha * (4 + f * (4 - 3 * cosSqAlpha));
        lambdaP = lambda; // Update lambdaP
        lambda = L + (1 - C) * f * sinAlpha *
            (sigma + C * sinSigma * (cos2SigmaM + C * cosSigma * (-1 + 2 * cos2SigmaM * cos2SigmaM)));
        iterLimit--;
        if (iterLimit === 0) {
            return NaN; // Formula failed to converge
        }
    } while (Math.abs(lambda - lambdaP) > 1e-12 && iterLimit > 0);

    const uSq = cosSqAlpha * (a * a - b * b) / (b * b);
    const A = 1 + uSq / 16384 * (4096 + uSq * (-768 + uSq * (320 - 175 * uSq)));
    const B = uSq / 1024 * (256 + uSq * (-128 + uSq * (74 - 47 * uSq)));
    const deltaSigma = B * sinSigma * (cos2SigmaM + B / 4 * (cosSigma * (-1 + 2 * cos2SigmaM * cos2SigmaM) -
        B / 6 * cos2SigmaM * (-3 + 4 * sinSigma * sinSigma) * (-3 + 4 * cos2SigmaM * cos2SigmaM)));
    const s = b * A * (sigma - deltaSigma);

    return s; // Distance in meters
}

// Function to handle form submission
function calculate_lat_long() {
    const city1 = document.getElementById('pick-up-location').value; // Get city name from input field
    const city2 = document.getElementById('drop-location').value; // Get city name from input field

    // Fetch coordinates for both cities
    Promise.all([
        fetchCoordinates(city1),
        fetchCoordinates(city2)
    ])
    .then(([coord1, coord2]) => {
        console.log(`Coordinates for ${city1}: Latitude = ${coord1.latitude}, Longitude = ${coord1.longitude}`);
        console.log(`Coordinates for ${city2}: Latitude = ${coord2.latitude}, Longitude = ${coord2.longitude}`);

        // Calculate distance between the two cities
        distance1 = calculateDistance(coord1.latitude, coord1.longitude, coord2.latitude, coord2.longitude);
        dt = (distance1/1000).toFixed(2)*rentValue;
        
        console.log("Amount ="+dt);
       // firstamt.disabled = false;
       var firstamt=document.getElementById("first-total-amount");
       firstamt.value = (dt+dt);
        console.log(`Distance between ${city1} and ${city2}: ${(distance1/1000).toFixed(2)} Km`);
    })
    .catch(error => {
        console.error('Error:', error.message);
    });
}

// Function to handle the second journey calculation
function calculate_second_journey() {
    const city3 = document.getElementById('feFirstName').value; // Get city name from input field
    const city4 = document.getElementById('feLastName').value; // Get city name from input field

    // Fetch coordinates for the second journey
    Promise.all([
        fetchCoordinates(city3),
        fetchCoordinates(city4)
    ])
    .then(([coord3, coord4]) => {
        console.log(`Coordinates for ${city3}: Latitude = ${coord3.latitude}, Longitude = ${coord3.longitude}`);
        console.log(`Coordinates for ${city4}: Latitude = ${coord4.latitude}, Longitude = ${coord4.longitude}`);

        // Calculate distance between the second two cities
        const distance2 = calculateDistance(coord3.latitude, coord3.longitude, coord4.latitude, coord4.longitude);
        console.log(`Distance between ${city3} and ${city4}: ${(distance2/1000).toFixed(2)} Km`);

        // Calculate total distance
        totalDistance = (distance1 + distance2);
        totalRent = ((totalDistance/1000).toFixed(2)*rentValue)+dt;
        var second_total_amt = document.getElementById("second-total-amount");
        second_total_amt.value = totalRent;
        console.log(`Total Distance: ${(totalDistance/1000).toFixed(2)} Km`);
        console.log("Amount:" +totalRent);
    })
    .catch(error => {
        console.error('Error:', error.message);
    });
}

// Function to add or remove the blur event listener based on checkbox status
function toggleBlurEventListener() {
    var drop_location = document.getElementById("drop-location");
    var feLastName = document.getElementById("feLastName");
    var check = document.getElementById("check");
    
    // If checkbox is checked, remove blur event listener from drop-location and add it to feLastName
    if (check.checked) {
        drop_location.removeEventListener('blur', calculate_lat_long);
        feLastName.addEventListener('blur', calculate_second_journey);
       
    } else { // If checkbox is unchecked, remove blur event listener from feLastName and add it to drop-location
        feLastName.removeEventListener('blur', calculate_second_journey);
        drop_location.addEventListener('blur', calculate_lat_long);
       
    }
}
// Add event listener to checkbox for change event
//document.getElementById("check").addEventListener("change", toggleBlurEventListener);

// Add event listener to input fields for the first journey
document.getElementById("pick-up-location").addEventListener("blur", calculate_lat_long);
document.getElementById("drop-location").addEventListener("blur", calculate_lat_long);








/*if(check_sign.checked) {
	second_total_amt.disabled = false;
	second_total_amt.value = totalRent;
	second_total_amt.disabled = true;
} else {
	first_total_amt.disabled = false;
	first_total_amt.value = dt;
	first_total_amt.disabled = true;
}*/






/*function calculate_lat_long() {
	
	 var check = document.getElementById("check");
			if(check.checked) {
				console.log("Check box Checked.............");
			}
           // event.preventDefault(); // Prevent form submission
            const city1 = document.getElementById('pick-up-location').value; // Get city name from input field
            const city2 = document.getElementById('drop-location').value; // Get city name from input field

            // Fetch coordinates for both cities
            Promise.all([
                fetchCoordinates(city1),
                fetchCoordinates(city2)
            ])
            .then(([coord1, coord2]) => {
                console.log(`Coordinates for ${city1}: Latitude = ${coord1.latitude}, Longitude = ${coord1.longitude}`);
                console.log(`Coordinates for ${city2}: Latitude = ${coord2.latitude}, Longitude = ${coord2.longitude}`);

                // Calculate distance between the two cities
                const distance = calculateDistance(coord1.latitude, coord1.longitude, coord2.latitude, coord2.longitude);
                console.log((distance/1000).toFixed(2)+"Km");
                console.log(`Distance between ${city1} and ${city2}: ${(distance/1000).toFixed(2)} meters`);

                // Display result
                //console.log(`Distance between ${city1} and ${city2}: ${distance.toFixed(2)} meters`);
            })
            .catch(error => {
                console.error('Error:', error.message);
                console.log(error.message);
            });       
}*/











