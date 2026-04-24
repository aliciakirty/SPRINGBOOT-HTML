function showMessage() {
    alert("Hello everyone! This is my profile page.");
}

function toggleDarkMode() {
    document.body.classList.toggle("dark");

    let btn = event.target;
    if (document.body.classList.contains("dark")) {
        btn.innerText = "☀️ Light Mode";
    } else {
        btn.innerText = "🌙 Dark Mode";
    }
}