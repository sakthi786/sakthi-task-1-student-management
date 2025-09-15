let students = [];
let nextId = 1;

const studentForm = document.getElementById('studentForm');
const studentTableBody = document.querySelector('#studentTable tbody');

function renderStudents() {
    studentTableBody.innerHTML = '';
    
    students.forEach(student => {
        const row = document.createElement('tr');
        row.innerHTML = `
            <td>${student.id}</td>
            <td>${student.name}</td>
            <td>${student.department}</td>
        `;
        studentTableBody.appendChild(row);
    });
}

// Function to handle form submission
studentForm.addEventListener('submit', function(event) {
    event.preventDefault();

    const name = document.getElementById('name').value;
    const department = document.getElementById('dept').value;

    const newStudent = {
        id: nextId++,
        name: name,
        department: department 
    };

    students.push(newStudent);
    renderStudents();

    studentForm.reset();
});

renderStudents();