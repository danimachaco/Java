// fetch("http://localhost:8080/venta")
//     .then(response => response.json())
//     .then(ventas => {
//         const tabla = document.getElementById("tabla-ventas");
//
//         ventas.forEach(v => {
//             const fila = document.createElement("tr");
//
//             const tdIdVenta = document.createElement("td");
//             tdIdVenta.textContent = v.idVenta;
//
//             const tdNumRefProd = document.createElement("td");
//             tdNumRefProd.textContent = v.numRef_prod;
//
//             const tdCantidadProd = document.createElement("td");
//             tdCantidadProd.textContent = v.cantidad_prod;
//
//             const tdImporte = document.createElement("td");
//             tdImporte.textContent = v.importe;
//
//
//             fila.appendChild(tdIdVenta);
//             fila.appendChild(tdNumRefProd);
//             fila.appendChild(tdCantidadProd);
//             fila.appendChild(tdImporte);
//
//
//             tabla.appendChild(fila);
//
//
//         });
//     });
// fetch("http://localhost:8080/ventas")
//     .then(response => response.json())
//     .then(ventas => {
//         const tabla = document.querySelector("#tabla-ventas-cabecera tbody");
//
//         ventas.forEach(v => {
//             const fila = document.createElement("tr");
//
//             fila.innerHTML = `
//                 <td>${v.idVenta}</td>
//                 <td>${v.fecha}</td>
//                 <td>${v.total.toFixed(2)} €</td>
//             `;
//
//             tabla.appendChild(fila);
//         });
//     });
fetch("http://localhost:8080/venta")
    .then(response => response.json())
    .then(ventas => {
        const tabla = document.querySelector("#tabla-ventas-cabecera tbody");

        ventas.forEach(v => {
            const fila = document.createElement("tr");

            const fecha = new Date(v.fecha).toLocaleString("es-ES");

            fila.innerHTML = `
                <td>${v.idVenta}</td>
                <td>${fecha}</td>
                <td>${v.total.toFixed(2)} €</td>
                <td><button onclick="verDetalle(${v.idVenta})">Ver detalle</button></td>
            `;

            tabla.appendChild(fila);
        });
    });

function verDetalle(idVenta) {
    window.location.href = `ventanaDetalle.html?id=${idVenta}`;
}