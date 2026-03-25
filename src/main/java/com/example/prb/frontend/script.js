const BASE_URL = "http://localhost:8081";


// ✅ LOAD EXPENSES
function getExpenses() {
    const token = localStorage.getItem("token");

    fetch(BASE_URL + "/api/expenses", {
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(res => res.json())
    .then(data => {

        console.log(data); // 🔥 DEBUG

        let table = "";

        data.forEach(exp => {
            table += `
                <tr>
                    <td>${exp.id}</td>
                    <td>${exp.category}</td>
                    <td>${exp.amount}</td>
                    <td>${exp.date}</td>
                    <td>${exp.type}</td>
                    <td>
                        <button class="btn btn-danger btn-sm" onclick="deleteExpense(${exp.id})">
                            Delete
                        </button>
                    </td>
                </tr>
            `;
        });

        document.getElementById("expenseTable").innerHTML = table;
    })
    .catch(err => console.log(err));
}


// ✅ ADD EXPENSE
function addExpense() {
    const category = document.getElementById("category").value;
    const amount = document.getElementById("amount").value;
    const date = document.getElementById("date").value;
    const type = document.getElementById("type").value;

    const token = localStorage.getItem("token");

    fetch(BASE_URL + "/api/expenses", {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + token
        },
        body: JSON.stringify({
            category: category,
            amount: amount,
            date: date,
            type: type
        })
    })
    .then(res => res.json())
    .then(() => {
        alert("Added ✅");
        getExpenses();
    })
    .catch(err => console.log(err));
}


// ✅ DELETE
function deleteExpense(id) {
    const token = localStorage.getItem("token");

    fetch(BASE_URL + "/api/expenses/" + id, {
        method: "DELETE",
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(() => {
        alert("Deleted ✅");
        getExpenses();
    });
}


// ✅ REGISTER
function register() {
    const name = document.getElementById("name").value;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    fetch(BASE_URL + "/api/auth/register", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ name, email, password })
    })
    .then(res => res.text())
    .then(() => {
        alert("Registered ✅");
        window.location.href = "login.html";
    });
}


// ✅ LOGIN
function login() {
    const email = document.getElementById("loginEmail").value;
    const password = document.getElementById("loginPassword").value;

    fetch(BASE_URL + "/api/auth/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ email, password })
    })
    .then(res => res.text())
    .then(token => {
        localStorage.setItem("token", token);
        window.location.href = "dashboard.html";
    });
}


// ✅ LOGOUT
function logout() {
    localStorage.removeItem("token");
    window.location.href = "login.html";
}


// ✅ AUTO LOAD
window.onload = () => {
    if (document.getElementById("expenseTable")) {
        getExpenses();
    }
};