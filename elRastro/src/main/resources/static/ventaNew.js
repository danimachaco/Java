fetch("http://localhost:8080/productos")
    .then(r => r.json())
    .then(productos => {
        const tabla = document.getElementById("tablaProductos");

        productos.forEach(p => {
            const fila = document.createElement("tr");

            fila.innerHTML = `
                <td>${p.num_ref}</td>
                <td>${p.nombre}</td>
                <td>${p.precio} €</td>
                <td>${p.stock}</td>
            `;

            tabla.appendChild(fila);
        });
    });

const form = document.getElementById("btnAdd");

let carrito = [];

form.addEventListener("click", () => {

    console.log(">>> CLICK EN AÑADIR <<<");

    const numRef_prod = document.getElementById("numRef_prod").value;
    const cantidad_prod = document.getElementById("cantidad_prod").value;

    carrito.push({
        numRef_prod: parseInt(numRef_prod),
        cantidad_prod: parseInt(cantidad_prod)
    });

    const li = document.createElement("li");
    li.textContent = `Producto ${numRef_prod} - Cantidad ${cantidad_prod}`;
    document.getElementById("lista").appendChild(li);

    document.getElementById("numRef_prod").value = "";
    document.getElementById("cantidad_prod").value = "";

});

document.getElementById("btnFinish").addEventListener("click",() => {

    console.log(">>> CLICK EN FINALIZAR <<<");
    if (carrito.length === 0) {
        alert("No has añadido ningún producto");
        return;
    }

    fetch("http://localhost:8080/productos/ventaNew", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(carrito)
    }).then(r => r.json())
        .then(data => {
            alert("Venta realizada con exito");

            carrito = [];

            window.location.href = "venta.html";
    });
});