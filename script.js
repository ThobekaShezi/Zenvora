// ZENVORA - Application JavaScript

document.addEventListener("DOMContentLoaded", function () {

    const bookingButton = document.getElementById("startBooking");

    bookingButton.addEventListener("click", function () {

        alert(
            "Welcome to Zenvora!\n\n" +
            "Our booking system is currently being developed.\n" +
            "Stay tuned for the full experience!"
        );

    });

    // Navigation interactions
    const navigationLinks = document.querySelectorAll("nav a");

    navigationLinks.forEach(function (link) {

        link.addEventListener("click", function () {
            console.log("Navigation selected:", link.textContent);
        });

    });

    console.log("Zenvora application initialized successfully.");

});
