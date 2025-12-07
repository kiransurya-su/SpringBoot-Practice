function getStudents() {
    fetch("http://localhost:8080/students")
        .then(res => res.json())
        .then(data => {
            const body = document.querySelector("#studentTable tbody");
            body.innerHTML = "";

            data.forEach(stu => {
                body.innerHTML += `
                    <tr>
                        <td>${stu.roll_no}</td>
                        <td>${stu.name}</td>
                        <td>${stu.department}</td>
                        <td>${stu.gender}</td>
                    </tr>
                `;
            });
        })
        .catch(err => console.error("Error:", err));
}
