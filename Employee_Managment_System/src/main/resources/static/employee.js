// =====================================================
// BACKEND API URL
// =====================================================

const API_URL = "http://localhost:8081/employees";


// =====================================================
// GET ALL EMPLOYEES
// =====================================================

async function getEmployees() {

    const response =
        await fetch(`${API_URL}/getAll`);

    if (!response.ok) {

        throw new Error("Failed to fetch employees");
    }

    return await response.json();
}


// =====================================================
// GET ACTIVE EMPLOYEES
// =====================================================

async function loadActiveEmployees() {

    try {

        const response =
            await fetch(`${API_URL}/active`);


        if (!response.ok) {

            throw new Error(
                "Failed to fetch active employees"
            );
        }


        const employees =
            await response.json();


        displayActiveEmployees(employees);

    }

    catch (error) {

        console.error(error);

        showTableMessage(
            "employeeTableBody",
            "Unable to load active employees."
        );
    }
}


// =====================================================
// DISPLAY ACTIVE EMPLOYEES
// =====================================================

function displayActiveEmployees(employees) {

    const tableBody =
        document.getElementById(
            "employeeTableBody"
        );


    if (!tableBody) {
        return;
    }


    tableBody.innerHTML = "";


    if (employees.length === 0) {

        tableBody.innerHTML = `

            <tr>

                <td colspan="6"
                    class="empty-message">

                    <i class="fa-solid fa-users-slash"></i>

                    No active employees found.

                </td>

            </tr>

        `;

        return;
    }


    employees.forEach(employee => {

        const row = document.createElement("tr");


        row.innerHTML = `

            <td>

                ${employee.id}

            </td>


            <td>

                <div class="employee">

                    <div class="avatar">

                        ${getInitials(employee.name)}

                    </div>

                    <div>

                        <strong>

                            ${escapeHtml(employee.name)}

                        </strong>

                        <small>

                            Employee

                        </small>

                    </div>

                </div>

            </td>


            <td>

                <span class="department">

                    ${escapeHtml(employee.department)}

                </span>

            </td>


            <td class="salary">

                ₹ ${formatSalary(employee.salary)}

            </td>


            <td>

                <span class="status active-status">

                    <i class="fa-solid fa-circle-check"></i>

                    Active

                </span>

            </td>


            <td>

                <div class="actions">

                    <!-- VIEW -->

                    <button
                        class="action action-view"
                        title="View Employee"
                        onclick="viewEmployee(${employee.id})">

                        <i class="fa-solid fa-eye"></i>

                    </button>


                    <!-- EDIT -->

                    <button
                        class="action action-edit"
                        title="Edit Employee"
                        onclick="editEmployee(${employee.id})">

                        <i class="fa-solid fa-pen"></i>

                    </button>


                    <!-- DEACTIVATE -->

                    <button
                        class="toggle toggle-active"
                        title="Deactivate Employee"
                        onclick="toggleEmployeeStatus(${employee.id})">

                        <span></span>

                    </button>

                </div>

            </td>

        `;


        tableBody.appendChild(row);

    });
}


// =====================================================
// GET INACTIVE EMPLOYEES
// =====================================================

async function loadInactiveEmployees() {

    try {

        const response =
            await fetch(`${API_URL}/inactive`);


        if (!response.ok) {

            throw new Error(
                "Failed to fetch inactive employees"
            );
        }


        const employees =
            await response.json();


        displayInactiveEmployees(employees);

    }

    catch (error) {

        console.error(error);

        showTableMessage(
            "inactiveTableBody",
            "Unable to load inactive employees."
        );
    }
}


// =====================================================
// DISPLAY INACTIVE EMPLOYEES
// =====================================================

function displayInactiveEmployees(employees) {

    const tableBody =
        document.getElementById(
            "inactiveTableBody"
        );


    if (!tableBody) {
        return;
    }


    tableBody.innerHTML = "";


    if (employees.length === 0) {

        tableBody.innerHTML = `

            <tr>

                <td colspan="6"
                    class="empty-message">

                    <i class="fa-solid fa-user-check"></i>

                    No inactive employees found.

                </td>

            </tr>

        `;

        return;
    }


    employees.forEach(employee => {

        const row = document.createElement("tr");


        row.innerHTML = `

            <td>

                ${employee.id}

            </td>


            <td>

                <div class="employee">

                    <div class="avatar inactive-avatar">

                        ${getInitials(employee.name)}

                    </div>

                    <div>

                        <strong>

                            ${escapeHtml(employee.name)}

                        </strong>

                        <small>

                            Inactive Employee

                        </small>

                    </div>

                </div>

            </td>


            <td>

                <span class="department">

                    ${escapeHtml(employee.department)}

                </span>

            </td>


            <td class="salary">

                ₹ ${formatSalary(employee.salary)}

            </td>


            <td>

                <span class="status inactive-status">

                    <i class="fa-solid fa-circle-xmark"></i>

                    Inactive

                </span>

            </td>


            <td>

                <div class="actions">

                    <!-- ONLY VIEW -->

                    <button
                        class="action action-view"
                        title="View Employee"
                        onclick="viewEmployee(${employee.id})">

                        <i class="fa-solid fa-eye"></i>

                    </button>


                    <!-- ONLY ACTIVATE -->

                    <button
                        class="toggle toggle-inactive"
                        title="Activate Employee"
                        onclick="toggleEmployeeStatus(${employee.id})">

                        <span></span>

                    </button>

                </div>

            </td>

        `;


        tableBody.appendChild(row);

    });
}


// =====================================================
// VIEW EMPLOYEE
// =====================================================

function viewEmployee(id) {

    window.location.href =
        `view.html?id=${id}`;
}


// =====================================================
// EDIT EMPLOYEE
// =====================================================

function editEmployee(id) {

    window.location.href =
        `edit.html?id=${id}`;
}


// =====================================================
// TOGGLE EMPLOYEE STATUS
//
// Backend:
// PUT /employees/toggle/{id}
//
// 1 -> 0
// 0 -> 1
// =====================================================

async function toggleEmployeeStatus(id) {

    try {

        const response =
            await fetch(
                `${API_URL}/toggle/${id}`,
                {
                    method: "PUT"
                }
            );


        const message =
            await response.text();


        if (!response.ok) {

            throw new Error(message);
        }


        alert(message);


        // Current page reload

        if (
            document.getElementById(
                "inactiveTableBody"
            )
        ) {

            loadInactiveEmployees();

        }
        else {

            loadActiveEmployees();

        }

    }

    catch (error) {

        console.error(error);

        alert(
            "Error while changing employee status!"
        );
    }
}


// =====================================================
// ADD EMPLOYEE
// =====================================================

async function addEmployee() {

    const name =
        document.getElementById("name").value.trim();


    const department =
        document.getElementById("department")
            .value.trim();


    const salary =
        Number(
            document.getElementById("salary").value
        );


    if (!name || !department || salary < 0) {

        alert("Please enter valid employee details!");

        return;
    }


    /*
     * ID is NOT sent.
     *
     * Status is also NOT sent.
     *
     * Backend automatically:
     *
     * ID     -> AUTO_INCREMENT
     * Status -> 1
     */

    const employee = {

        name: name,

        department: department,

        salary: salary

    };


    try {

        const response =
            await fetch(
                `${API_URL}/register`,
                {
                    method: "POST",

                    headers: {
                        "Content-Type":
                            "application/json"
                    },

                    body:
                        JSON.stringify(employee)
                }
            );


        const message =
            await response.text();


        if (!response.ok) {

            throw new Error(message);
        }


        alert(message);


        window.location.href =
            "index.html";

    }

    catch (error) {

        console.error(error);

        alert(
            "Error while adding employee!"
        );
    }
}


// =====================================================
// GET SINGLE EMPLOYEE
// =====================================================

async function getEmployee(id) {

    const response =
        await fetch(
            `${API_URL}/getSingle?id=${id}`
        );


    if (!response.ok) {

        throw new Error(
            "Employee not found"
        );
    }


    const employee =
        await response.json();


    if (!employee) {

        throw new Error(
            "Employee not found"
        );
    }


    return employee;
}


// =====================================================
// UPDATE EMPLOYEE
//
// Backend:
// PUT /employees/update/{id}
//
// Status is NOT sent.
// Backend keeps existing status.
// =====================================================

async function updateEmployee(id) {

    const name =
        document.getElementById("name")
            .value.trim();


    const department =
        document.getElementById("department")
            .value.trim();


    const salary =
        Number(
            document.getElementById("salary")
                .value
        );


    if (!name || !department || salary < 0) {

        alert(
            "Please enter valid employee details!"
        );

        return;
    }


    const employee = {

        name: name,

        department: department,

        salary: salary

    };


    try {

        const response =
            await fetch(
                `${API_URL}/update/${id}`,
                {
                    method: "PUT",

                    headers: {
                        "Content-Type":
                            "application/json"
                    },

                    body:
                        JSON.stringify(employee)
                }
            );


        const message =
            await response.text();


        if (!response.ok) {

            throw new Error(message);
        }


        alert(message);


        window.location.href =
            "index.html";

    }

    catch (error) {

        console.error(error);

        alert(
            "Error while updating employee!"
        );
    }
}


// =====================================================
// FORMAT SALARY
// =====================================================

function formatSalary(salary) {

    return Number(salary).toLocaleString(
        "en-IN",
        {
            minimumFractionDigits: 2,
            maximumFractionDigits: 2
        }
    );
}


// =====================================================
// GET INITIALS
// =====================================================

function getInitials(name) {

    if (!name) {
        return "--";
    }


    const names =
        name.trim().split(/\s+/);


    let initials =
        names[0]
            .charAt(0)
            .toUpperCase();


    if (names.length > 1) {

        initials +=
            names[names.length - 1]
                .charAt(0)
                .toUpperCase();
    }


    return initials;
}


// =====================================================
// ESCAPE HTML
// =====================================================

function escapeHtml(value) {

    if (value === null ||
        value === undefined) {

        return "";
    }


    return String(value)
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#039;");
}


// =====================================================
// TABLE MESSAGE
// =====================================================

function showTableMessage(
    tableId,
    message
) {

    const tableBody =
        document.getElementById(tableId);


    if (!tableBody) {
        return;
    }


    tableBody.innerHTML = `

        <tr>

            <td colspan="6"
                class="empty-message">

                ${message}

            </td>

        </tr>

    `;
}


// =====================================================
// ADD FORM SUBMIT
// =====================================================

document.addEventListener(
    "DOMContentLoaded",
    function() {

        const form =
            document.getElementById(
                "employeeForm"
            );


        if (form) {

            form.addEventListener(
                "submit",
                function(event) {

                    event.preventDefault();

                    addEmployee();

                }
            );
        }

    }
);