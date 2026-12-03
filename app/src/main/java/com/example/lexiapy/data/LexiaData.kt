package com.example.lexiapy.data

data class OfficialSource(
    val name: String,
    val url: String,
    val desc: String,
    val uses: String
)

data class LexModule(
    val id: Int,
    val code: String,
    val title: String,
    val short: String,
    val legal: String,
    val sourceIndex: Int,
    val functions: List<String>
)

data class Fallo(
    val id: String,
    val tribunal: String,
    val autos: String,
    val fecha: String,
    val resumen: String,
    val sala: String
)

data class ContratoTemplate(
    val id: String,
    val titulo: String,
    val categoria: String,
    val descripcion: String,
    val contenido: String
)

object LexiaData {
    val SOURCES = listOf(
        OfficialSource(
            name = "BACN — Leyes Paraguayas",
            url = "https://www.bacn.gov.py/leyes-paraguayas",
            desc = "Base de leyes desde 1869, Constitución Nacional y Códigos. Se consulta texto vigente, historia y concordancias.",
            uses = "Honorarios, Legislación, Contratos, Ejecutivos"
        ),
        OfficialSource(
            name = "Poder Judicial",
            url = "https://www.pj.gov.py/",
            desc = "Portal institucional del Poder Judicial del Paraguay. Información, servicios y acceso a sistemas.",
            uses = "Todos los Módulos"
        ),
        OfficialSource(
            name = "CSJ Gestión",
            url = "https://www.csj.gov.py/gestion/",
            desc = "Sistema de Gestión Jurisdiccional. Ingreso con usuario y clave para abogados matriculados. Seguimiento de expedientes.",
            uses = "Vigilancia, Litigios, Gestión"
        ),
        OfficialSource(
            name = "CSJ Jurisprudencia",
            url = "https://www.csj.gov.py/jurisprudencia/",
            desc = "Base de Jurisprudencia CSJ desde 1995. Salas Civil, Penal y Constitucional. Acceso libre y gratuito.",
            uses = "Jurisprudencia, Predicción, Revisión"
        ),
        OfficialSource(
            name = "CSJ Legislación",
            url = "https://www.csj.gov.py/legislacion/",
            desc = "Base de Legislación Paraguaya. Leyes y decretos desde 1869, con búsqueda por número y materia.",
            uses = "Honorarios, Compliance, Contratos"
        )
    )

    val MODULES = listOf(
        LexModule(
            id = 1,
            code = "LEX IA Honorarios",
            title = "Honorarios",
            short = "Verificador, cotizador y calculadora judicial con Ley 1376/88.",
            legal = "Ley N° 1376/88, mod. Ley N° 4590/12 — Arts. 25, 32, 33, 44 y sgtes. Jornal Gs. 117.077, Res. MTESS N° 670/2026.",
            sourceIndex = 0,
            functions = listOf(
                "Verificador extrajudicial",
                "Cotizador para abogados",
                "Calculadora judicial — 88+ actuaciones",
                "Tres modalidades: porcentaje Art. 32, jornales Arts. 44+, mixta",
                "Cálculo por instancia con reducciones",
                "Liquidación laboral y horas extras",
                "Historial de cálculos y exportación PDF"
            )
        ),
        LexModule(
            id = 2,
            code = "LEX IA Jurisprudencia",
            title = "Jurisprudencia",
            short = "Búsqueda semántica y exacta sobre fallos de la CSJ, con fuente trazable.",
            legal = "CSJ Jurisprudencia desde 1995. Salas Civil, Penal y Constitucional.",
            sourceIndex = 3,
            functions = listOf(
                "Búsqueda semántica e híbrida",
                "Búsqueda por N° de A. y S.",
                "Filtros: materia, tribunal, sala, año, magistrado",
                "Chat Lexia — investigación oficial",
                "Contar el caso en lenguaje claro",
                "Distinción criterio vs. argumentos"
            )
        ),
        LexModule(
            id = 3,
            code = "LEX IA Vigilancia",
            title = "Vigilancia",
            short = "Monitoreo de expedientes CSJ con alertas, resumen IA y descarga de providencias.",
            legal = "Acordada CSJ N° 1798/25 — usuario único. Ley N° 7593/2025.",
            sourceIndex = 2,
            functions = listOf(
                "Vinculación de credenciales CSJ con cifrado AES-256",
                "Importación masiva por matrícula CSJ",
                "Alta manual de expedientes",
                "Monitoreo automático de movimientos diarios",
                "Alertas en tiempo real"
            )
        ),
        LexModule(
            id = 4,
            code = "LEX IA Contratos",
            title = "Contratos",
            short = "Generador y revisor de contratos y documentos legales adaptados al derecho paraguayo.",
            legal = "Código Civil Paraguayo — Ley N° 1183/1985.",
            sourceIndex = 0,
            functions = listOf(
                "Generador de contratos de alquiler, trabajo, prestación de servicios",
                "Revisor de cláusulas abusivas",
                "Ajustes al derecho positivo paraguayo",
                "Control de plazos y vencimientos"
            )
        ),
        LexModule(
            id = 5,
            code = "LEX IA Asistente",
            title = "Asistente IA",
            short = "Chat legal especializado con doctrina y jurisprudencia de la Corte Suprema.",
            legal = "Motor seguro con citas a fuentes oficiales.",
            sourceIndex = 1,
            functions = listOf(
                "Consulta de leyes y códigos",
                "Redacción de escritos judiciales preliminares",
                "Análisis de riesgos procesales",
                "Historial de conversaciones cifrado"
            )
        ),
        LexModule(
            id = 6,
            code = "LEX IA Calculadoras",
            title = "Calculadoras",
            short = "Liquidación laboral, intereses de juicio ejecutivo, multas MTESS y más.",
            legal = "Código del Trabajo — Ley N° 213/93 y Leyes complementarias.",
            sourceIndex = 0,
            functions = listOf(
                "Liquidación de indemnización y preaviso",
                "Intereses moratorios judiciales",
                "Multas MTESS (Decreto 1989/24)",
                "Simulador de probabilidades de éxito"
            )
        )
    )

    val FALLOS = listOf(
        Fallo(
            id = "AS-2025-142",
            tribunal = "Sala Civil de la Corte Suprema de Justicia",
            autos = "Banco Continental S.A. c/ Juan Pérez s/ Cobro de Guaraníes",
            fecha = "14 de Noviembre de 2025",
            resumen = "Se establece doctrina sobre la exigibilidad de intereses pactados en contratos de mutuo con tasa variable y la carga de la prueba en obligaciones dinerarias.",
            sala = "Civil"
        ),
        Fallo(
            id = "AS-2025-089",
            tribunal = "Sala Penal de la Corte Suprema de Justicia",
            autos = "Ministerio Público c/ María González s/ Estafa",
            fecha = "22 de Agosto de 2025",
            resumen = "Criterio sobre el dolo en negocios civiles y la improcedencia de la vía penal cuando existe mero incumplimiento contractual.",
            sala = "Penal"
        ),
        Fallo(
            id = "AS-2024-512",
            tribunal = "Sala Constitucional de la Corte Suprema de Justicia",
            autos = "Empresa Constructora del Este c/ Municipalidad de Asunción s/ Inconstitucionalidad",
            fecha = "05 de Diciembre de 2024",
            resumen = "Declaración de inconstitucionalidad de tributos municipales duplicados sobre patentes comerciales.",
            sala = "Constitucional"
        )
    )

    val CONTRATOS = listOf(
        ContratoTemplate(
            id = "c1",
            titulo = "Contrato de Locación de Inmueble Urbano",
            categoria = "Inmobiliario",
            descripcion = "Contrato de alquiler para vivienda u oficina con cláusulas de garantía, actualización y desalojo abreviado.",
            contenido = "CONTRATO DE LOCACIÓN...\nEntre los suscritos, por una parte [ARRENDADOR], y por la otra [ARRENDATARIO]...\nPRIMERA: Objeto...\nSEGUNDA: Precio y Forma de Pago..."
        ),
        ContratoTemplate(
            id = "c2",
            titulo = "Contrato Individual de Trabajo (Plazo Indefinido)",
            categoria = "Laboral",
            descripcion = "Contrato ajustado al Código del Trabajo (Ley 213/93) con estipulaciones de horario, salario y funciones.",
            contenido = "CONTRATO DE TRABAJO...\nEntre la empresa [EMPRESA] y el trabajador [TRABAJADOR]...\nPRIMERA: Funciones...\nSEGUNDA: Remuneración..."
        ),
        ContratoTemplate(
            id = "c3",
            titulo = "Contrato de Prestación de Servicios Profesionales",
            categoria = "Civil / Comercial",
            descripcion = "Contrato de honorarios para profesionales independientes, consultores y asesores.",
            contenido = "CONTRATO DE PRESTACIÓN DE SERVICIOS...\nEntre el comitente y el profesional...\nPRIMERA: Alcance..."
        )
    )
}
