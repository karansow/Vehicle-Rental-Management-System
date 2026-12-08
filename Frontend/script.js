const API_URL = "http://localhost:8081/api/vehicles";
const REGISTER_URL = "http://localhost:8081/api/users/register";
const LOGIN_URL = "http://localhost:8081/api/users/login";

// CHECK LOGIN STATUS
function isLoggedIn() {
return localStorage.getItem("loggedIn") === "true";
}

// EXPLORE VEHICLES
document.getElementById("exploreBtn").addEventListener("click", function () {

if (!isLoggedIn()) {
    alert("Please Register and Login First!");
    return;
}

document.getElementById("vehicles").scrollIntoView({
    behavior: "smooth"
});

loadVehicles();

});

// LOAD VEHICLES
function loadVehicles() {

const vehicleList = document.getElementById("vehicleList");

fetch(API_URL)
    .then(response => {
        if (!response.ok) {
            throw new Error("Unable to load vehicles");
        }
        return response.json();
    })
    .then(vehicles => {

        vehicleList.innerHTML = "";

        if (vehicles.length === 0) {
            vehicleList.innerHTML = "<p>No vehicles available.</p>";
            return;
        }

        vehicles.forEach(vehicle => {

            vehicleList.innerHTML += `
                <div class="vehicle-card">
                    <h3>${vehicle.vehicleName || vehicle.model}</h3>
                    <p>Brand: ${vehicle.brand}</p>
                    <p>Model: ${vehicle.model}</p>
                    <p>Vehicle Number: ${vehicle.vehicleNumber}</p>
                    <p>Price Per Day: ₹${vehicle.dailyRate}</p>
                    <p>Status: ${vehicle.status}</p>
                </div>
            `;

        });

    })
    .catch(error => {
        console.error(error);
        vehicleList.innerHTML =
            "<p>Unable to load vehicles. Please check backend.</p>";
    });

}

// REGISTER API
document.getElementById("registerForm").addEventListener("submit", function (event) {

event.preventDefault();

const userData = {
    username: document.getElementById("registerUsername").value.trim(),
    email: document.getElementById("registerEmail").value.trim(),
    password: document.getElementById("registerPassword").value
};

const message = document.getElementById("registerMessage");

message.textContent = "Registering...";

fetch(REGISTER_URL, {
    method: "POST",
    headers: {
        "Content-Type": "application/json"
    },
    body: JSON.stringify(userData)
})
.then(async response => {

    const result = await response.text();

    if (!response.ok) {
        throw new Error(result || "Registration failed");
    }

    return result;

})
.then(result => {

    message.textContent = "Registration successful! Please Login.";
    message.style.color = "green";

    document.getElementById("registerForm").reset();

    alert("Registration Successful! Now Please Login.");

})
.catch(error => {

    message.textContent = error.message;
    message.style.color = "red";

});

});

// LOGIN API
document.getElementById("loginForm").addEventListener("submit", function (event) {

event.preventDefault();

const loginData = {
    username: document.getElementById("loginUsername").value.trim(),
    password: document.getElementById("loginPassword").value
};

const message = document.getElementById("loginMessage");

message.textContent = "Logging in...";

fetch(LOGIN_URL, {
    method: "POST",
    headers: {
        "Content-Type": "application/json"
    },
    body: JSON.stringify(loginData)
})
.then(async response => {

    const result = await response.text();

    if (!response.ok) {
        throw new Error(result || "Login failed");
    }

    return JSON.parse(result);

})
.then(data => {

    localStorage.setItem("loggedIn", "true");
    localStorage.setItem("username", data.username);
    localStorage.setItem("userId", data.id);

    message.textContent = "Welcome " + data.username + "! Login successful.";
    message.style.color = "green";

    document.getElementById("loginForm").reset();

    alert("Login Successful! Welcome " + data.username);

    document.getElementById("vehicles").scrollIntoView({
        behavior: "smooth"
    });

    loadVehicles();

})
.catch(error => {

    message.textContent = error.message;
    message.style.color = "red";

});

});

// LOGOUT FUNCTION
function logoutUser() {

localStorage.removeItem("loggedIn");
localStorage.removeItem("username");
localStorage.removeItem("userId");

alert("Logged out successfully!");

location.reload();

}

// LOAD VEHICLES WHEN PAGE OPENS
document.addEventListener("DOMContentLoaded", function () {

// Do not automatically show vehicles to logged-out users.
if (isLoggedIn()) {
    loadVehicles();
}

});