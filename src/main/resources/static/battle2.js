// 1) Constantes y referencias al DOM
const API_PJ = "http://localhost:8085/api/pjs";  // URL del backend (cambiar puerto si hace falta)

const campeon1Select = document.getElementById("campeon1-select");
const campeon2Select = document.getElementById("campeon2-select");
const campeon1Image = document.getElementById("campeon1-img");
const campeon2Image = document.getElementById("campeon2-img");
const fightButton = document.getElementById("boton-duelo");
const resultDiv = document.getElementById("resultado-batalla");

// 2) Estado local
let campeones = [];

// 3) Cargar datos desde el backend
async function fetchData() {
    try {
        const response = await fetch(API_PJ);
        campeones = await response.json();
    } catch (error) {
        console.error("Error al cargar los campeones:", error);
    }
    loadFighters();
}

// 4) Poblar selects e imágenes iniciales
function loadFighters() {
    campeones.forEach(campeon => {
        const option1 = document.createElement("option");
        option1.value = JSON.stringify(campeon);
        option1.text = campeon.nombre || `PJ #${campeon.id}`;
        campeon1Select.appendChild(option1);

        const option2 = document.createElement("option");
        option2.value = JSON.stringify(campeon);
        option2.text = campeon.nombre || `PJ #${campeon.id}`;
        campeon2Select.appendChild(option2);
    });

    if (campeon1Select.value) {
        const selected1 = JSON.parse(campeon1Select.value);
		campeon1Image.src = selected1.url_imagen || "placeholder1.png";

    }

    if (campeon2Select.value) {
        const selected2 = JSON.parse(campeon2Select.value);
        campeon2Image.src = selected2.url_imagen || "placeholder2.png";
    }
}

// 5) Listeners para actualizar imagen al cambiar selección
campeon1Select.addEventListener("change", () => {
    const selected = JSON.parse(campeon1Select.value);
    campeon1Image.src = selected.url_imagen || "placeholder1.png";
});

campeon2Select.addEventListener("change", () => {
    const selected = JSON.parse(campeon2Select.value);
    campeon2Image.src = selected.url_imagen || "placeholder2.png";
});

// 6) Listener del botón de combate
fightButton.addEventListener("click", () => {
    const c1 = JSON.parse(campeon1Select.value);
    const c2 = JSON.parse(campeon2Select.value);

    if (!c1 || !c2) {
        alert("Selecciona ambos campeones para luchar.");
        return;
    }

    // Usar nivelDePoder si existe en el backend, si no generar aleatorio
    const power1 = c1.nivelDePoder || (Math.floor(Math.random() * 1000) + 500);
    const power2 = c2.nivelDePoder || (Math.floor(Math.random() * 1000) + 500);

    let winner;
    if (power1 > power2) {
        winner = c1.nombre;
    } else if (power2 > power1) {
        winner = c2.nombre;
    } else {
        winner = "¡Empate!";
    }

    resultDiv.textContent = `🏆 El ganador es: ${winner}! 🥊`;
    resultDiv.classList.remove("oculto");
});

// 7) Inicio automático
fetchData();
