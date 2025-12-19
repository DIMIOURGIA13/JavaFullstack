const BASE_URL = "http://localhost:8080";

// CREATE
function createPost() {
    fetch(`${BASE_URL}/posts/create`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            reelsData: document.getElementById("reelsData").value,
            likes: parseInt(document.getElementById("likes").value)
        })
    })
    .then(res => res.json())
    .then(() => getPosts());
}

// READ
function getPosts() {
    fetch(`${BASE_URL}/posts`)
        .then(res => res.json())
        .then(data => {
            const list = document.getElementById("postsList");
            list.innerHTML = "";
            data.forEach(post => {
                list.innerHTML += `<li>ID:${post.id} | ${post.reelsData} | Likes:${post.likes}</li>`;
            });
        });
}

// UPDATE
function updatePost() {
    const id = document.getElementById("updateId").value;

    fetch(`${BASE_URL}/posts/update/${id}`, {
        method: "PATCH",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            reelsData: document.getElementById("updateReelsData").value,
            likes: parseInt(document.getElementById("updateLikes").value)
        })
    })
    .then(res => res.text())
    .then(alert);
}

// DELETE
function deletePost() {
    const id = document.getElementById("deleteId").value;

    fetch(`${BASE_URL}/posts/${id}`, {
        method: "DELETE"
    })
    .then(res => res.text())
    .then(alert);
}

// USER APIs
function login() {
    fetch(`${BASE_URL}/user/login`, { method: "POST" })
        .then(res => res.text())
        .then(msg => document.getElementById("userStatus").innerText = msg);
}

function logout() {
    fetch(`${BASE_URL}/user/logout`, { method: "POST" })
        .then(res => res.text())
        .then(msg => document.getElementById("userStatus").innerText = msg);
}

function status() {
    fetch(`${BASE_URL}/user/status`)
        .then(res => res.text())
        .then(msg => document.getElementById("userStatus").innerText = msg);
}
