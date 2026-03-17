const API_BASE = "http://localhost:8080";

fetch(`${API_BASE}/api/health`)
    .then(res => res.text())
    .then(data => console.log("Backend says:", data))
    .catch(err => console.error("Error:", err));









function showAbout() {
    window.location.href = "about.html";
}









function showAdd() {
    window.location.href = "add.html";
}










function downloadData() {
    const duration = 3 * 1000;
    const animationEnd = Date.now() + duration;
    const defaults = { startVelocity: 30, spread: 360, ticks: 60, zIndex: 0 };

    function randomInRange(min, max) {
        return Math.random() * (max - min) + min;
    }

    const interval = setInterval(function () {
        const timeLeft = animationEnd - Date.now();

        if (timeLeft <= 0) {
            return clearInterval(interval);
        }

        const particleCount = 50 * (timeLeft / duration);

        confetti({
            ...defaults,
            particleCount,
            origin: { x: randomInRange(0.1, 0.3), y: Math.random() - 0.2 }
        });
        confetti({
            ...defaults,
            particleCount,
            origin: { x: randomInRange(0.7, 0.9), y: Math.random() - 0.2 }
        });
    }, 250);


    // trigger the PDF download
    window.location.href = `${API_BASE}/api/people/download`;
}




























function exitApp() {
    if (confirm("Are you sure you want to exit?")) {
        document.body.innerHTML = "<h1>Goodbye! You can close this tab.</h1>";
    }
}
















document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".backbutton").forEach(btn => {
        btn.addEventListener("click", () => window.location.href = "index.html");
    });
});














// --- ADD PAGE: submit form -> POST /api/people ---
document.addEventListener("DOMContentLoaded", () => {
    const addForm = document.getElementById("addForm");
    if (!addForm) return;

    addForm.addEventListener("submit", async (e) => {
        e.preventDefault();

        const person = {
            name: document.getElementById("name").value.trim(),
            age: Number(document.getElementById("age").value),
            birthday: document.getElementById("birthday").value,
            phone: document.getElementById("phone").value.trim(),
            email: document.getElementById("email").value.trim(),
            address: document.getElementById("address").value.trim(),
            allergies: document.getElementById("allergies").value.trim(),
            medication: document.getElementById("medication").value.trim(),
            specialNeeds: document.getElementById("specialNeeds").value.trim(),
            insuranceCompany: document.getElementById("insuranceCompany").value.trim()
        };

        try {
            const res = await fetch(`${API_BASE}/api/people`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(person)
            });

            const saved = await res.json();
            console.log("Saved:", saved);

            const status = document.getElementById("status");
            if (status) status.textContent = ` Saved ${saved.name} (id: ${saved.id})`;

            addForm.reset();

            loadPeople();
        } catch (err) {
            console.error(err);
            const status = document.getElementById("status");
            if (status) status.textContent = " Failed to save person";
        }
    });
});

















// --- LOAD ALL PEOPLE AND SHOW CARDS ---
async function loadPeople() {
    const peopleList = document.getElementById("peopleList");
    if (!peopleList) return;

    const status = document.getElementById("status1");
    if (status) status.textContent = "Loading...";

    try {
        const res = await fetch(`${API_BASE}/api/people`);
        const people = await res.json();

        if (people.length === 0) {
            if (status) status.textContent = "No people saved yet.";
            peopleList.innerHTML = "";
            return;
        }

        if (status) status.textContent = `Found ${people.length} people.`;
        peopleList.innerHTML = "";

        people.forEach(p => {
            const card = document.createElement("div");
            card.classList.add("person-card");
            card.style.border = "2px solid black";
            card.style.padding = "10px";
            card.style.margin = "10px 0";
            card.style.backgroundColor = "pink";

            card.innerHTML = `
                <button data-id="${p.id}" class="delete-btn" style="font-size:12px; padding:4px 8px; margin-top:8px;">Delete-button</button>
                <button data-id="${p.id}" class="edit-btn" style="font-size:12px; padding:4px 8px; margin-top:8px;">Edit</button>
                <h3>${p.name}</h3>
                <div>Age: ${p.age ?? ""}</div>
                <div>Birthday: ${p.birthday ?? ""}</div>
                <div>Phone: ${p.phone ?? ""}</div>
                <div>Email: ${p.email ?? ""}</div>
                <div>Address: ${p.address ?? ""}</div>
                <div>Allergies: ${p.allergies ?? ""}</div>
                <div>Medication: ${p.medication ?? ""}</div>
                <div>Special Needs: ${p.specialNeeds ?? ""}</div>
                <div>Insurance: ${p.insuranceCompany ?? ""}</div>
            `;

            card.querySelector(".delete-btn").addEventListener("click", async () => {
                try {
                    const res = await fetch(`${API_BASE}/api/people/${p.id}`, {
                        method: "DELETE"
                    });
                    if (res.ok) {
                        card.remove();
                    } else {
                        console.error("Failed to delete");
                    }
                } catch (err) {
                    console.error("Error deleting:", err);
                }
            });

            card.querySelector(".edit-btn").addEventListener("click", () => {
                card.innerHTML = `
                    <input value="${p.name}" id="edit-name-${p.id}" placeholder="Name" />
                    <input value="${p.age ?? ""}" id="edit-age-${p.id}" placeholder="Age" />
                    <input value="${p.birthday ?? ""}" id="edit-birthday-${p.id}" placeholder="Birthday" />
                    <input value="${p.phone ?? ""}" id="edit-phone-${p.id}" placeholder="Phone" />
                    <input value="${p.email ?? ""}" id="edit-email-${p.id}" placeholder="Email" />
                    <input value="${p.address ?? ""}" id="edit-address-${p.id}" placeholder="Address" />
                    <input value="${p.allergies ?? ""}" id="edit-allergies-${p.id}" placeholder="Allergies" />
                    <input value="${p.medication ?? ""}" id="edit-medication-${p.id}" placeholder="Medication" />
                    <input value="${p.specialNeeds ?? ""}" id="edit-specialNeeds-${p.id}" placeholder="Special Needs" />
                    <input value="${p.insuranceCompany ?? ""}" id="edit-insurance-${p.id}" placeholder="Insurance" />
                    <button id="save-btn-${p.id}" style="font-size:12px; padding:4px 8px; margin-top:8px;">Save</button>
                    <button id="cancel-btn-${p.id}" style="font-size:12px; padding:4px 8px; margin-top:8px;">Cancel</button>
                `;

                document.getElementById(`save-btn-${p.id}`).addEventListener("click", async () => {
                    const updated = {
                        name: document.getElementById(`edit-name-${p.id}`).value,
                        age: Number(document.getElementById(`edit-age-${p.id}`).value),
                        birthday: document.getElementById(`edit-birthday-${p.id}`).value,
                        phone: document.getElementById(`edit-phone-${p.id}`).value,
                        email: document.getElementById(`edit-email-${p.id}`).value,
                        address: document.getElementById(`edit-address-${p.id}`).value,
                        allergies: document.getElementById(`edit-allergies-${p.id}`).value,
                        medication: document.getElementById(`edit-medication-${p.id}`).value,
                        specialNeeds: document.getElementById(`edit-specialNeeds-${p.id}`).value,
                        insuranceCompany: document.getElementById(`edit-insurance-${p.id}`).value
                    };

                    try {
                        const res = await fetch(`${API_BASE}/api/people/${p.id}`, {
                            method: "PUT",
                            headers: { "Content-Type": "application/json" },
                            body: JSON.stringify(updated)
                        });
                        if (res.ok) {
                            loadPeople();
                        } else {
                            console.error("Failed to update");
                        }
                    } catch (err) {
                        console.error("Error updating:", err);
                    }
                });

                document.getElementById(`cancel-btn-${p.id}`).addEventListener("click", () => {
                    loadPeople();
                });
            });

            peopleList.appendChild(card);
        });

    } catch (err) {
        console.error(err);
        if (status) status.textContent = "Failed to load people.";
    }
}























// --- SEARCH ---
document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("form");
    if (!form) return;

    form.addEventListener("submit", (e) => {
        e.preventDefault();

        const query = document.getElementById("query").value.trim().toLowerCase();
        const peopleList = document.getElementById("peopleList");
        const cards = peopleList.querySelectorAll(".person-card"); // ✅ fix 1: use class

        cards.forEach(card => {
            const name = card.querySelector("h3")?.textContent.toLowerCase();
            if (name && name.includes(query)) {
                card.style.display = "block";
            } else {
                card.style.display = "none";
            }
        });
    });

    document.getElementById("query").addEventListener("input", () => {
        if (document.getElementById("query").value === "") {
            loadPeople();
        }
    });
});















document.addEventListener("DOMContentLoaded", () => {
    loadPeople();
});









document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".aboutbutton").forEach(btn => {
        btn.addEventListener("click", () => window.location.href = "index.html");
    });
});








document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".addpage-backbutton").forEach(btn => {
        btn.addEventListener("click", () => window.location.href = "index.html");
    });
});


