
const form = document.getElementById("form-producto");
document.addEventListener("DOMContentLoaded", () => {

    const params = new URLSearchParams(window.location.search);
    const num_ref = parseInt(params.get("num_ref"));

    console.log("URL:", window.location.href);
    console.log("num_ref recibido:", num_ref);

    fetch(`http://localhost:8080/productos/${num_ref}`)
        .then(r => r.json())
        .then(producto => {
            document.getElementById("num_ref").value = producto.num_ref;
            document.getElementById("nombre").value = producto.nombre;
            document.getElementById("categoria").value = producto.categoria;
            document.getElementById("precio").value = producto.precio;
            document.getElementById("stock").value = producto.stock;
        });
});

form.addEventListener("submit", function (event) {
    event.preventDefault(); // evita que recargue la página

    const num_ref = parseInt(document.getElementById("num_ref").value);
    const nombre = document.getElementById("nombre").value;
    const categoria = document.getElementById("categoria").value;
    const precio = parseFloat(document.getElementById("precio").value);
    const stock = parseInt(document.getElementById("stock").value);

    const nuevoProducto = {
        nombre: nombre,
        categoria: categoria,
        precio: precio,
        stock: stock
    };

    console.log(nuevoProducto);

    fetch(`http://localhost:8080/productos/${num_ref}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(nuevoProducto)
    }).then(r => {
        if (r.ok) {
            alert("Producto modificado");
            window.location.href = "productos.html";
        } else {
            alert("Error al modificar");
        }
    });
});