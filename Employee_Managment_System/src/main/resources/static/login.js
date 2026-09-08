// ==========================================
// LOGIN CREDENTIALS
// ==========================================

const LOGIN_ID = "admin";
const LOGIN_PASSWORD = "admin123";


// ==========================================
// LOGIN FORM
// ==========================================

document
    .getElementById("loginForm")
    .addEventListener("submit", function (event) {

        event.preventDefault();

        const id =
            document.getElementById("loginId").value.trim();

        const password =
            document.getElementById("password").value;

        const error =
            document.getElementById("loginError");


        // Clear previous error
        error.textContent = "";


        // ==================================
        // CHECK LOGIN
        // ==================================

        if (id === LOGIN_ID && password === LOGIN_PASSWORD) {

            // Save login status
            sessionStorage.setItem("emsLoggedIn", "true");

            sessionStorage.setItem("emsUser", id);


            // Redirect to employee page
            window.location.href = "index.html";

        } else {

            error.innerHTML =
                '<i class="fa-solid fa-circle-exclamation"></i> ' +
                'Invalid ID or Password';

        }

    });


// ==========================================
// SHOW / HIDE PASSWORD
// ==========================================

document
    .getElementById("togglePassword")
    .addEventListener("click", function () {

        const password =
            document.getElementById("password");

        if (password.type === "password") {

            password.type = "text";

            this.classList.remove("fa-eye");

            this.classList.add("fa-eye-slash");

        } else {

            password.type = "password";

            this.classList.remove("fa-eye-slash");

            this.classList.add("fa-eye");

        }

    });