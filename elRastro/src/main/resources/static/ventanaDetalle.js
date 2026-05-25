const params = new URLSearchParams(window.location.search);
const idVenta = params.get("id");

fetch(`http://localhost:8080/venta/${idVenta}`)
    .then(response => response.json())
    .then(detalle => {
        const tabla = document.getElementById("tabla-detalle");

        detalle.forEach(v => {
            const fila = document.createElement("tr");

            fila.innerHTML = `
                <td>${v.numRef_prod}</td>
                <td>${v.cantidad_prod}</td>
                <td>${v.importe}</td>
            `;

            tabla.appendChild(fila);
        });
    });
