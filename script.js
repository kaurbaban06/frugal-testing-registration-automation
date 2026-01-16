const form = document.getElementById("registerForm");
const submitBtn = document.getElementById("submitBtn");

const strengthText = document.getElementById("strengthText");

const countrySelect = document.getElementById("country");
const stateSelect = document.getElementById("state");
const citySelect = document.getElementById("city");

// ---------- PASSWORD STRENGTH ----------
password.addEventListener("input", () => {
    const val = password.value;

    if (val.length < 6) {
        strengthText.innerText = "Weak Password";
        strengthText.style.color = "red";
    } 
    else if (val.match(/[A-Z]/) && val.match(/[0-9]/)) {
        strengthText.innerText = "Strong Password";
        strengthText.style.color = "green";
    } 
    else {
        strengthText.innerText = "Medium Password";
        strengthText.style.color = "orange";
    }
});

// ---------- LOCATION DATA ----------
const locationData = {
    India: {
        Maharashtra: ["Mumbai", "Pune"],
        Karnataka: ["Bangalore", "Mysore"],
        Punjab: ["Chandigarh", "Ludhiana"]
    },
    USA: {
        California: ["Los Angeles", "San Francisco"],
        Texas: ["Houston", "Dallas"],
        NewYork: ["New York City", "Buffalo"]
    }
};

// Load Countries
window.onload = () => {
    for (let country in locationData) {
        let option = document.createElement("option");
        option.value = country;
        option.text = country;
        countrySelect.appendChild(option);
    }
};

// Country → State
countrySelect.addEventListener("change", () => {
    stateSelect.innerHTML = `<option value="">Select State</option>`;
    citySelect.innerHTML = `<option value="">Select City</option>`;

    const states = locationData[countrySelect.value];
    if (states) {
        for (let state in states) {
            let option = document.createElement("option");
            option.value = state;
            option.text = state;
            stateSelect.appendChild(option);
        }
    }
});

// State → City
stateSelect.addEventListener("change", () => {
    citySelect.innerHTML = `<option value="">Select City</option>`;
    const cities = locationData[countrySelect.value]?.[stateSelect.value];

    if (cities) {
        cities.forEach(city => {
            let option = document.createElement("option");
            option.value = city;
            option.text = city;
            citySelect.appendChild(option);
        });
    }
});

// ---------- FORM VALIDATION ----------
function validateForm() {
    let valid = true;

    firstNameError.innerText = firstName.value ? "" : "First Name required";
  //  lastNameError.innerText = lastName.value ? "" : "Last Name required";
    if (lastName.value === "") {
    lastNameError.innerText = "Last Name is required";
    lastName.classList.add("input-error");
} else {
    lastNameError.innerText = "";
    lastName.classList.remove("input-error");
}

    emailError.innerText = (!email.value.includes("@") || email.value.includes("tempmail")) ? "Invalid Email" : "";
    phoneError.innerText = phone.value.length < 10 ? "Invalid Phone Number" : "";

    const genderChecked = document.querySelector('input[name="gender"]:checked');
    genderError.innerText = genderChecked ? "" : "Select Gender";

    passwordError.innerText = password.value !== confirmPassword.value ? "Passwords do not match" : "";
    termsError.innerText = terms.checked ? "" : "Accept Terms";

    if (
        firstNameError.innerText || lastNameError.innerText || emailError.innerText ||
        phoneError.innerText || genderError.innerText || passwordError.innerText || termsError.innerText
    ) {
        valid = false;
    }

    submitBtn.disabled = !valid;
}

form.addEventListener("input", validateForm);

// ---------- SUBMIT ----------
form.addEventListener("submit", function(e) {
    e.preventDefault();
    successMessage.innerText = "Registration Successful!";
    form.reset();
    strengthText.innerText = "";
    submitBtn.disabled = true;
});
