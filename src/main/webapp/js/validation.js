// validation.js

function validateLoginForm() {
    var username = document.forms["loginForm"]["username"].value.trim();
    var password = document.forms["loginForm"]["password"].value.trim();

    if (username === "") {
        alert("Please enter your username.");
        return false;
    }
    if (password === "") {
        alert("Please enter your password.");
        return false;
    }
    return true;
}

function validateRegisterForm() {
    var username = document.forms["registerForm"]["username"].value.trim();
    var email = document.forms["registerForm"]["email"].value.trim();
    var password = document.forms["registerForm"]["password"].value;
    var confirmPassword = document.forms["registerForm"]["confirmPassword"].value;

    if (username === "") {
        alert("Please enter a username.");
        return false;
    }
    if (email === "") {
        alert("Please enter your email.");
        return false;
    }
    if (!validateEmail(email)) {
        alert("Please enter a valid email address.");
        return false;
    }
    if (password === "") {
        alert("Please enter a password.");
        return false;
    }
    if (password !== confirmPassword) {
        alert("Passwords do not match.");
        return false;
    }
    return true;
}

function validateEmail(email) {
    // Simple email regex
    var re = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return re.test(email);
}  