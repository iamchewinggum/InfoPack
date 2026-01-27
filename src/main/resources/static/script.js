fetch("/api/health")
    .then(res => res.text())
    .then(data => console.log("Backend says:", data))
    .catch(err => console.error("Error:", err));


//Function to show the About InfoPack page
function showAbout(){
    window.location.href = "about.html";
}

function showAdd(){
    window.location.href = "add.html";
}

function showDelete(){
    window.location.href = "delete.html"
}
function showUpdate(){
    window.location.href = "update.html"
}

function showViewAll(){
    window.location.href = "viewall.html"
}



function showViewOne(){
    window.location.href = "viewone.html"
}


function downloadData(){
    // Confetti effect
    const duration = 3 * 1000;
    const animationEnd = Date.now() + duration;
    const defaults = { startVelocity: 30, spread: 360, ticks: 60, zIndex: 0 };

    function randomInRange(min, max) {
        return Math.random() * (max - min) + min;
    }

    const interval = setInterval(function() {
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
}



function exitApp(){
    if (confirm("Are you sure you want to exit?")) {
        window.close();
    }
}





// Get all elements with the class "backbutton"
const backButtons = document.querySelectorAll('.backbutton');

// Add click event listener to each button
backButtons.forEach(button => {
    button.addEventListener('click', function() {
        window.location.href = 'index.html';
    });
});
