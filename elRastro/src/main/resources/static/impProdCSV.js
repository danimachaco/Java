const form = document.getElementById("form-producto");

form.addEventListener("submit", function (event) {
    event.preventDefault(); // evita que recargue la página

    const ruta = document.getElementById("ruta").value;


    fetch("http://localhost:8080/productos/importar", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(ruta)
    }).then(() => {
        // volver al listado
        window.location.href = "productos.html";
    });
});