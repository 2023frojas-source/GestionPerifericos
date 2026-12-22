
const API = "/api";

// INICIAR SESIÓN

async function iniciarSesion() {
    const nombreUsuario = document.getElementById("NombreUsuario").value.trim();
    const password = document.getElementById("password").value.trim();
    const mensaje = document.getElementById("mensajeLogin");

    mensaje.textContent = "Comprobando credenciales...";

    try {
        const respuesta = await fetch(`${API}/login`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                nombreUsuario: nombreUsuario,
                password: password
            })
        });

        if (respuesta.ok) {
            document.getElementById("IniciarSesion").classList.add("oculto");
            document.getElementById("aplicacion").classList.remove("oculto");

            mostrarSeccion("buscar");
        } else {
            mensaje.textContent = "Usuario o contraseña incorrectos";
        }

    } catch (error) {
        mensaje.textContent = "Error al conectar con el servidor";
        console.error(error);
    }
}

document.getElementById("formIniciarSesion")
    .addEventListener("submit", function(e) {
        e.preventDefault();
        iniciarSesion();
    });


// CERRAR SESIÓN

function cerrarSesion() {
    document.getElementById("aplicacion").classList.add("oculto");
    document.getElementById("InciciarSesion").classList.remove("oculto");

    document.getElementById("formIniciarSesion").reset();
    document.getElementById("mensajeLogin").textContent = "";
}


// CAMBIAR DE SECCIÓN

function mostrarSeccion(nombre) {
    document.querySelectorAll(".seccion").forEach(seccion => {
        seccion.style.display = "none";
    });

    const apartado = document.getElementById(nombre);

    if (apartado) {
        apartado.style.display = "block";
    } else {
        console.error("No existe la sección:", nombre);
    }

    if (nombre === "inventario") {
        cargarInventario();
    }
}


// BUSCAR USB

async function buscarUsb() {
    const id = document.getElementById("buscarId").value.trim();
    const resultado = document.getElementById("resultado");

    if (!id) {
        resultado.textContent = "Introduce un identificador USB";
        return;
    }

    resultado.textContent = "Buscando USB...";

    try {
        const respuesta = await fetch(
            `${API}/usb/${encodeURIComponent(id)}`
        );

        if (!respuesta.ok) {
            resultado.textContent = "No se ha encontrado el USB";
            return;
        }

        const usb = await respuesta.json();

        resultado.replaceChildren();

        const tarjeta = document.createElement("div");
        tarjeta.className = "tarjeta-resultado";

        function agregarDato(titulo, valor) {
            const p = document.createElement("p");
            p.textContent = titulo + ": " + (valor ?? "-");
            tarjeta.appendChild(p);
        }

        agregarDato("USB", usb.id);

        agregarDato("ID teclado", usb.teclado?.id);
        agregarDato("Marca teclado", usb.teclado?.marca);
        agregarDato("Modelo teclado", usb.teclado?.modelo);

        agregarDato("ID ratón", usb.raton?.id);
        agregarDato("Marca ratón", usb.raton?.marca);
        agregarDato("Modelo ratón", usb.raton?.modelo);

        agregarDato("Posición", usb.posicion?.posicion);
        agregarDato("Mesa", usb.posicion?.mesa);
        agregarDato("Orientación", usb.posicion?.orientacion);

        resultado.appendChild(tarjeta);

    } catch (error) {
        resultado.textContent = "Error de conexión con el servidor";
        console.error(error);
    }
}


// GUARDAR TECLADO

document.getElementById("formTeclado")
    .addEventListener("submit", async function(e) {
        e.preventDefault();

        const teclado = {
            id: document.getElementById("tecladoId").value.trim(),
            marca: document.getElementById("tecladoMarca").value.trim(),
            modelo: document.getElementById("tecladoModelo").value.trim()
        };

        try {
            const respuesta = await fetch(`${API}/teclados`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(teclado)
            });

            const mensaje = await respuesta.text();

            document.getElementById("mensajeTeclado").textContent =
                respuesta.ok
                    ? "Teclado registrado correctamente"
                    : mensaje;

            if (respuesta.ok) {
                this.reset();
            }

        } catch (error) {
            document.getElementById("mensajeTeclado").textContent =
                "Error de conexión con el servidor";

            console.error(error);
        }
    });


// GUARDAR RATÓN

document.getElementById("formRaton")
    .addEventListener("submit", async function(e) {
        e.preventDefault();

        const raton = {
            id: document.getElementById("ratonId").value.trim(),
            marca: document.getElementById("ratonMarca").value.trim(),
            modelo: document.getElementById("ratonModelo").value.trim()
        };

        try {
            const respuesta = await fetch(`${API}/ratones`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(raton)
            });

            const mensaje = await respuesta.text();

            document.getElementById("mensajeRaton").textContent =
                respuesta.ok
                    ? "Ratón registrado correctamente"
                    : mensaje;

            if (respuesta.ok) {
                this.reset();
            }

        } catch (error) {
            document.getElementById("mensajeRaton").textContent =
                "Error de conexión con el servidor";

            console.error(error);
        }
    });


// REGISTRAR USB

document.getElementById("formUsb")
    .addEventListener("submit", async function(e) {
        e.preventDefault();

        const usb = {
            id: document.getElementById("usbId").value.trim(),
            id_teclado: document.getElementById("usbTeclado").value.trim(),
            id_raton: document.getElementById("usbRaton").value.trim(),
            posicion: document.getElementById("usbPosicion").value
        };

        try {
            const respuesta = await fetch(`${API}/usb`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(usb)
            });

            const mensaje = await respuesta.text();

            document.getElementById("mensajeUsb").textContent =
                respuesta.ok
                    ? "USB registrado correctamente"
                    : mensaje;

            if (respuesta.ok) {
                this.reset();
            }

        } catch (error) {
            document.getElementById("mensajeUsb").textContent =
                "Error de conexión con el servidor";

            console.error(error);
        }
    });


// CARGAR INVENTARIO

async function cargarInventario() {
    const tabla = document.getElementById("tablaInventario");

    if (!tabla) {
        console.error("No existe la tablaInventario en el HTML");
        return;
    }

    tabla.replaceChildren();

    try {
        const respuesta = await fetch(`${API}/usb`);

        if (!respuesta.ok) {
            tabla.textContent = "Error al consultar el inventario";
            return;
        }

        const lista = await respuesta.json();

        if (lista.length === 0) {
            tabla.textContent = "No hay USB registrados";
            return;
        }

        lista.forEach(usb => {
            const fila = document.createElement("tr");

            const datos = [
                usb.id,
                usb.teclado?.id,
                usb.raton?.id,
                usb.posicion?.posicion,
                usb.posicion?.mesa,
                usb.posicion?.orientacion
            ];

            datos.forEach(dato => {
                const celda = document.createElement("td");
                celda.textContent = dato ?? "-";
                fila.appendChild(celda);
            });

            tabla.appendChild(fila);
        });

    } catch (error) {
        tabla.textContent = "Error de conexión";
        console.error(error);
    }
}











