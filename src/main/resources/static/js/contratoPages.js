// Estado global del formulario
let currentPage = 1
const totalPages = 10
const formData = {
  cliente: {},
  ascensor: {},
  edificio: {},
  pagos: {},
}

let proyectoIdCreado = null // Store created project ID for PDF generation

console.log("[v0] contratoPages.js loaded")

// Initialize immediately if DOM is ready
if (document.readyState === "loading") {
  document.addEventListener("DOMContentLoaded", initializeContratoPages)
} else {
  // DOM is already ready
  initializeContratoPages()
}

window.initializeContratoPages = initializeContratoPages

function initializeContratoPages() {
  console.log("[v0] Initializing contrato pages system")
  console.log("[v0] Current page:", currentPage)
  console.log("[v0] Total pages:", totalPages)

  const allPages = document.querySelectorAll(".contrato-page")
  console.log("[v0] Found", allPages.length, "pages")

  allPages.forEach((page, index) => {
    page.classList.remove("active")
    console.log("[v0] Page", index + 1, "hidden")
  })

  const firstPage = document.getElementById("page-1")
  if (firstPage) {
    firstPage.classList.add("active")
    console.log("[v0] First page activated")
  } else {
    console.error("[v0] First page not found!")
  }

  updateNavigation()
  setupEventListeners()
  setupPisosVisualization()

  console.log("[v0] Initialization complete")
}

// Configurar event listeners
function setupEventListeners() {
  // Botones de navegación
  document.getElementById("btnNext").addEventListener("click", nextPage)
  document.getElementById("btnPrevious").addEventListener("click", previousPage)
  document.getElementById("btnSubmit").addEventListener("click", submitContract)

  const btnGenerarContrato = document.getElementById("btnGenerarContrato")
  const btnGenerarResumen = document.getElementById("btnGenerarResumen")
  const btnVolverInicio = document.getElementById("btnVolverInicio")

  if (btnGenerarContrato) {
    btnGenerarContrato.addEventListener("click", generarContratoPDF)
  }

  if (btnGenerarResumen) {
    btnGenerarResumen.addEventListener("click", generarResumenPDF)
  }

  if (btnVolverInicio) {
    btnVolverInicio.addEventListener("click", () => {
      window.location.href = "/"
    })
  }

  // Espejo select
  const espejoSelect = document.getElementById("espejoSelect")
  if (espejoSelect) {
    espejoSelect.addEventListener("change", function () {
      const tipoEspejoDiv = document.getElementById("tipoEspejoDiv")
      if (this.value === "SI") {
        tipoEspejoDiv.style.display = "block"
      } else {
        tipoEspejoDiv.style.display = "none"
      }
    })
  }

  // Modalidad de pago
  const modalidadPago = document.getElementById("modalidadPago")
  const costoBase = document.getElementById("costoBase")

  if (modalidadPago) {
    modalidadPago.addEventListener("change", calcularPagos)
  }

  if (costoBase) {
    costoBase.addEventListener("input", calcularPagos)
  }
}

function setupSidebarToggle() {
  const sidebarToggle = document.getElementById("sidebarToggle")
  if (sidebarToggle) {
    sidebarToggle.addEventListener("click", () => {
      const sidebar = document.getElementById("sidebar")
      const mainContent = document.getElementById("mainContent")

      if (sidebar) {
        sidebar.classList.toggle("collapsed")
      }
      if (mainContent) {
        mainContent.classList.toggle("sidebar-collapsed")
      }
    })
  }
}

function nextPage() {
  if (validateCurrentPage()) {
    saveCurrentPageData()

    if (currentPage < totalPages) {
      const currentPageElement = document.getElementById(`page-${currentPage}`)
      currentPageElement.classList.add("slide-out-left")

      setTimeout(() => {
        currentPageElement.classList.remove("active", "slide-out-left")
        currentPage++
        showPage(currentPage)
        updateNavigation()
      }, 500)
    }
  }
}

function previousPage() {
  if (currentPage > 1) {
    const currentPageElement = document.getElementById(`page-${currentPage}`)
    currentPageElement.classList.remove("active")

    currentPage--
    showPage(currentPage)
    updateNavigation()
  }
}

function showPage(pageNumber) {
  console.log("[v0] Mostrando página:", pageNumber)

  // Ocultar todas las páginas
  document.querySelectorAll(".contrato-page").forEach((page) => {
    page.classList.remove("active")
  })

  // Mostrar página actual
  const currentPageElement = document.getElementById(`page-${pageNumber}`)
  if (currentPageElement) {
    currentPageElement.classList.add("active")
  }

  // Actualizar sidebar
  document.querySelectorAll(".progress-steps .step").forEach((step, index) => {
    step.classList.remove("active", "completed")
    if (index + 1 === pageNumber) {
      step.classList.add("active")
    } else if (index + 1 < pageNumber) {
      step.classList.add("completed")
    }
  })

  // Scroll to top
  window.scrollTo({ top: 0, behavior: "smooth" })
}

function updateNavigation() {
  const btnPrevious = document.getElementById("btnPrevious")
  const btnNext = document.getElementById("btnNext")
  const btnSubmit = document.getElementById("btnSubmit")

  // Botón anterior
  btnPrevious.disabled = currentPage === 1

  // Botones siguiente/enviar
  if (currentPage === totalPages) {
    btnNext.style.display = "none"
    btnSubmit.style.display = "block"
  } else {
    btnNext.style.display = "block"
    btnSubmit.style.display = "none"
  }
}

// Validación de página actual
function validateCurrentPage() {
  const currentForm = document.querySelector(`#page-${currentPage} form`)
  if (!currentForm) return true

  const inputs = currentForm.querySelectorAll("input[required], select[required], textarea[required]")
  let isValid = true

  inputs.forEach((input) => {
    if (!input.value.trim()) {
      input.classList.add("is-invalid")
      isValid = false
    } else {
      input.classList.remove("is-invalid")
    }
  })

  if (!isValid) {
    alert("Por favor complete todos los campos obligatorios")
  }

  return isValid
}

// Guardar datos de la página actual
function saveCurrentPageData() {
  const currentForm = document.querySelector(`#page-${currentPage} form`)
  if (!currentForm) return

  const formElements = currentForm.elements
  const pageData = {}

  for (const element of formElements) {
    if (element.name) {
      pageData[element.name] = element.value
    }
  }

  // Guardar en el objeto correspondiente
  if (currentPage === 1) {
    formData.cliente = pageData
  } else if (currentPage >= 2 && currentPage <= 4) {
    formData.ascensor = { ...formData.ascensor, ...pageData }
  } else if (currentPage === 5) {
    formData.edificio = pageData
  } else if (currentPage >= 6 && currentPage <= 8) {
    formData.ascensor = { ...formData.ascensor, ...pageData }
  } else if (currentPage === 9) {
    formData.pagos = pageData
  }

  console.log("[v0] Datos guardados página", currentPage, pageData)
}

// Calcular pagos
function calcularPagos() {
  const costoBase = Number.parseFloat(document.getElementById("costoBase").value) || 0
  const modalidad = document.getElementById("modalidadPago").value

  if (costoBase === 0) return

  // Calcular subtotal, IGV y total
  const subtotal = costoBase
  const igv = subtotal * 0.18
  const total = subtotal + igv

  // Mostrar resumen
  document.getElementById("subtotalDisplay").textContent = `$${subtotal.toFixed(2)}`
  document.getElementById("igvDisplay").textContent = `$${igv.toFixed(2)}`
  document.getElementById("totalDisplay").textContent = `$${total.toFixed(2)}`

  // Calcular desglose según modalidad
  const desglosePagos = document.getElementById("desglosePagos")
  const pago1Input = document.querySelector('input[name="pago1"]')
  const pago2Input = document.querySelector('input[name="pago2"]')
  const pago3Input = document.querySelector('input[name="pago3"]')
  const pago4Input = document.querySelector('input[name="pago4"]')

  if (modalidad && modalidad !== "") {
    desglosePagos.style.display = "block"

    switch (modalidad) {
      case "Contado":
        pago1Input.value = 100
        pago2Input.value = 0
        pago3Input.value = 0
        pago4Input.value = 0
        break
      case "2 Pagos":
        pago1Input.value = 50
        pago2Input.value = 50
        pago3Input.value = 0
        pago4Input.value = 0
        break
      case "3 Pagos":
        pago1Input.value = 40
        pago2Input.value = 30
        pago3Input.value = 30
        pago4Input.value = 0
        break
      case "4 Pagos":
        pago1Input.value = 30
        pago2Input.value = 25
        pago3Input.value = 25
        pago4Input.value = 20
        break
    }
  } else {
    desglosePagos.style.display = "none"
  }
}

// Enviar contrato
async function submitContract() {
  console.log("[v0] Iniciando envío de contrato")

  if (!validateCurrentPage()) return

  saveCurrentPageData()

  // Preparar datos para envío
  const contratoData = {
    cliente: {
      proyectoDesc: formData.cliente.proyectoDesc,
      razonSocial: formData.cliente.razonSocial,
      ruc: formData.cliente.ruc,
      clienteNomApe: formData.cliente.clienteNomApe,
      telefono: formData.cliente.telefono,
      pais: formData.cliente.pais,
      departamento: formData.cliente.departamento,
      distrito: formData.cliente.distrito,
      direccionProyecto: formData.cliente.direccionProyecto,
    },
    ascensor: formData.ascensor,
    edificio: {
      uso: formData.edificio.uso,
      pozoAncho: Number.parseFloat(formData.edificio.pozoAncho),
      pozoFondo: Number.parseFloat(formData.edificio.pozoFondo),
      recorrido: Number.parseFloat(formData.edificio.recorrido),
      sobrerecorrido: Number.parseFloat(formData.edificio.sobrerecorrido),
      pitAltura: Number.parseFloat(formData.edificio.pitAltura),
      dintelAltura: Number.parseFloat(formData.edificio.dintelAltura),
      mochetaEstrIzquierda: Number.parseFloat(formData.edificio.mochetaEstrIzquierda),
      mochetaEstrDerecha: Number.parseFloat(formData.edificio.mochetaEstrDerecha),
    },
    pago: {
      modalidad: formData.pagos.modalidad,
      pago1: Number.parseFloat(formData.pagos.pago1) || 0,
      pago2: Number.parseFloat(formData.pagos.pago2) || 0,
      pago3: Number.parseFloat(formData.pagos.pago3) || 0,
      pago4: Number.parseFloat(formData.pagos.pago4) || 0,
      costo: Number.parseFloat(formData.pagos.costo),
      subtotal: Number.parseFloat(formData.pagos.costo),
      igv: Number.parseFloat(formData.pagos.costo) * 0.18,
      precioFinal: Number.parseFloat(formData.pagos.costo) * 1.18,
      observaciones: formData.pagos.observaciones,
    },
    descripcion: document.querySelector('textarea[name="descripcion"]').value,
  }

  console.log("[v0] Datos del contrato:", contratoData)

  try {
    const response = await fetch("/api/proyecto/crear", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(contratoData),
    })

    if (response.ok) {
      const resultado = await response.json()
      proyectoIdCreado = resultado.proyectoId // Store project ID
      console.log("[v0] Contrato creado exitosamente:", resultado)
      alert("¡Contrato creado exitosamente! ID: " + resultado.proyectoId)

      document.getElementById("btnGenerarContrato").disabled = false
      document.getElementById("btnGenerarResumen").disabled = false
    } else {
      const error = await response.text()
      console.error("[v0] Error al crear contrato:", error)
      alert("Error al crear el contrato: " + error)
    }
  } catch (error) {
    console.error("[v0] Error de conexión:", error)
    alert("Error de conexión. Por favor intente nuevamente.")
  }
}

async function generarContratoPDF() {
  if (!proyectoIdCreado) {
    alert("Primero debe crear el contrato")
    return
  }

  try {
    const response = await fetch(`/api/proyecto/${proyectoIdCreado}/pdf-contrato`)
    const blob = await response.blob()
    const url = window.URL.createObjectURL(blob)
    const a = document.createElement("a")
    a.href = url
    a.download = `contrato_${proyectoIdCreado}.pdf`
    document.body.appendChild(a)
    a.click()
    window.URL.revokeObjectURL(url)
    document.body.removeChild(a)
  } catch (error) {
    console.error("[v0] Error generando PDF:", error)
    alert("Error al generar el PDF del contrato")
  }
}

async function generarResumenPDF() {
  if (!proyectoIdCreado) {
    alert("Primero debe crear el contrato")
    return
  }

  try {
    const response = await fetch(`/api/proyecto/${proyectoIdCreado}/pdf-resumen`)
    const blob = await response.blob()
    const url = window.URL.createObjectURL(blob)
    const a = document.createElement("a")
    a.href = url
    a.download = `resumen_${proyectoIdCreado}.pdf`
    document.body.appendChild(a)
    a.click()
    window.URL.revokeObjectURL(url)
    document.body.removeChild(a)
  } catch (error) {
    console.error("[v0] Error generando PDF:", error)
    alert("Error al generar el PDF del resumen")
  }
}

window.initContratoPages = () => {
  console.log("[v0] initContratoPages called")

  // Reset state
  currentPage = 1

  // Hide all pages first
  const allPages = document.querySelectorAll(".contrato-page")
  console.log("[v0] Found", allPages.length, "pages")

  allPages.forEach((page, index) => {
    page.classList.remove("active")
    console.log("[v0] Page", index + 1, "hidden")
  })

  // Show first page
  const firstPage = document.getElementById("page-1")
  if (firstPage) {
    firstPage.classList.add("active")
    console.log("[v0] First page activated")
  } else {
    console.error("[v0] First page not found!")
  }

  // Update navigation
  updateNavigation()

  // Setup event listeners
  setupEventListeners()

  // Setup pisos visualization
  setupPisosVisualization()

  console.log("[v0] Initialization complete")
}

function setupPisosVisualization() {
  const numeroPisosInput = document.getElementById("numeroPisos")
  const tipoAccesoSelect = document.getElementById("tipoAcceso")
  const pisosVisualizacion = document.getElementById("pisosVisualizacion")
  const pisosContainer = document.getElementById("pisosContainer")

  if (!numeroPisosInput || !tipoAccesoSelect) return

  function actualizarVisualizacion() {
    const numPisos = Number.parseInt(numeroPisosInput.value)
    const tipoAcceso = tipoAccesoSelect.value

    if (!numPisos || !tipoAcceso) {
      pisosVisualizacion.style.display = "none"
      return
    }

    pisosVisualizacion.style.display = "block"
    pisosContainer.innerHTML = ""

    // Generate floor configuration UI
    for (let i = numPisos; i >= 1; i--) {
      const pisoDiv = document.createElement("div")
      pisoDiv.className = "piso-item mb-4 p-3 border rounded"
      pisoDiv.style.background = "#f8f9fa"

      const pisoTitle = document.createElement("h6")
      pisoTitle.textContent = `Piso ${i}`
      pisoTitle.className = "mb-3"
      pisoDiv.appendChild(pisoTitle)

      const accesoContainer = document.createElement("div")
      accesoContainer.className = "d-flex align-items-center justify-content-center gap-3"

      // Left access
      const leftAccessDiv = document.createElement("div")
      leftAccessDiv.className = "text-center"
      leftAccessDiv.innerHTML = `
        <label class="form-label d-block mb-2">Acceso Izquierdo</label>
        <div class="btn-group" role="group">
          <input type="radio" class="btn-check" name="piso${i}_left" id="piso${i}_left_no" value="false" checked>
          <label class="btn btn-outline-danger" for="piso${i}_left_no">🚫</label>
          
          <input type="radio" class="btn-check" name="piso${i}_left" id="piso${i}_left_si" value="true">
          <label class="btn btn-outline-success" for="piso${i}_left_si">✅</label>
        </div>
      `

      // Center image
      const imageDiv = document.createElement("div")
      imageDiv.className = "text-center"
      const img = document.createElement("img")
      img.src = tipoAcceso === "simple" ? "/images/ducto-simple.png" : "/images/ducto-doble.png"
      img.alt = `Ducto ${tipoAcceso}`
      img.style.width = "120px"
      img.style.height = "auto"
      img.onerror = function () {
        // Fallback to placeholder if image not found
        this.src = "/elevator-shaft.jpg"
      }
      imageDiv.appendChild(img)

      // Right access (only for double access)
      const rightAccessDiv = document.createElement("div")
      rightAccessDiv.className = "text-center"
      if (tipoAcceso === "doble") {
        rightAccessDiv.innerHTML = `
          <label class="form-label d-block mb-2">Acceso Derecho</label>
          <div class="btn-group" role="group">
            <input type="radio" class="btn-check" name="piso${i}_right" id="piso${i}_right_no" value="false" checked>
            <label class="btn btn-outline-danger" for="piso${i}_right_no">🚫</label>
            
            <input type="radio" class="btn-check" name="piso${i}_right" id="piso${i}_right_si" value="true">
            <label class="btn btn-outline-success" for="piso${i}_right_si">✅</label>
          </div>
        `
      }

      accesoContainer.appendChild(leftAccessDiv)
      accesoContainer.appendChild(imageDiv)
      if (tipoAcceso === "doble") {
        accesoContainer.appendChild(rightAccessDiv)
      }

      pisoDiv.appendChild(accesoContainer)
      pisosContainer.appendChild(pisoDiv)
    }
  }

  numeroPisosInput.addEventListener("change", actualizarVisualizacion)
  tipoAccesoSelect.addEventListener("change", actualizarVisualizacion)
}
