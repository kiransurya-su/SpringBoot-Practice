document.getElementById("regForm").addEventListener("submit", function(e) {
    e.preventDefault();

    const formData = new FormData(this);
    const params = new URLSearchParams(formData);

    fetch("http://localhost:8080/add/student", {
        method: "POST",
        body: params
    })
    .then(() => {
        document.getElementById("msg").textContent = "Student Registered Successfully!";
        document.getElementById("msg").style.color = "green";
        this.reset();
    })
    .catch(err => {
        document.getElementById("msg").textContent = "Something went wrong!";
        document.getElementById("msg").style.color = "red";
    });
});
