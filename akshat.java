function checkPassword() {
    const password = document.getElementById("password-input").value;
    const correctPassword = "sweetheart"; // Change this to your secret word

    if (password === correctPassword) {
        document.getElementById("login-screen").style.display = "none";
        document.getElementById("main-content").style.display = "block";
    } else {
        document.getElementById("error-msg").innerText = "Wrong code! Try again. 🥺";
    }
}