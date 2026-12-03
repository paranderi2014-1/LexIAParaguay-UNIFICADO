package com.example.lexiapy.data

import java.text.NumberFormat
import java.util.Locale

object LexiaCalc {
    // Jornal mínimo vigente — Res. MTESS N° 670/2026, desde el 01/01/2026.
    const val JORNAL_MINIMO: Double = 117077.0

    fun formatGs(value: Double): String {
        val format = NumberFormat.getNumberInstance(Locale("es", "PY"))
        format.maximumFractionDigits = 0
        return "Gs. ${format.format(Math.round(value))}"
    }

    data class HonorariosResult(
        val min: Double,
        val max: Double,
        val fundamento: String,
        val jornalesMin: Int,
        val jornalesMax: Int
    )

    fun calcularHonorarios(monto: Double, instancia: String, modalidad: String): HonorariosResult {
        if (modalidad == "porcentaje") {
            val lo = if (instancia == "1a") 0.05 else 0.0125
            val hi = if (instancia == "1a") 0.20 else 0.07
            return HonorariosResult(
                min = monto * lo,
                max = monto * hi,
                fundamento = if (instancia == "1a") "Art. 32 — 5% a 20% en 1ª instancia" else "Arts. 32 y 33 — 2ª/3ª instancia: 25% a 35% de la 1ª",
                jornalesMin = 0,
                jornalesMax = 0
            )
        }
        if (modalidad == "jornales") {
            val jMin = if (instancia == "1a") 8 else 2
            val jMax = if (instancia == "1a") 28 else 10
            return HonorariosResult(
                min = jMin * JORNAL_MINIMO,
                max = jMax * JORNAL_MINIMO,
                fundamento = "Arts. 44 y sgtes. — Por jornales",
                jornalesMin = jMin,
                jornalesMax = jMax
            )
        }
        return HonorariosResult(
            min = monto * 0.025 + 6 * JORNAL_MINIMO,
            max = monto * 0.1 + 16 * JORNAL_MINIMO,
            fundamento = "Modalidad mixta — Arts. 32 y 44 y sgtes.",
            jornalesMin = 0,
            jornalesMax = 0
        )
    }

    fun calcularLiquidacion(salarioMensual: Double, antiguedadAnios: Double): Double {
        return salarioMensual * antiguedadAnios + salarioMensual * 0.5 + salarioMensual / 12.0
    }

    data class InteresesResult(
        val intereses: Double,
        val total: Double
    )

    fun calcularIntereses(capital: Double, tasaMensualPct: Double, dias: Int): InteresesResult {
        val intereses = capital * (tasaMensualPct / 100.0) * (dias.toDouble() / 30.0)
        return InteresesResult(intereses = intereses, total = capital + intereses)
    }

    data class MultaResult(
        val jornales: Int,
        val monto: Double
    )

    fun calcularMulta(gravedad: String, tamano: String): MultaResult {
        val base = when (gravedad) {
            "Leve" -> 10.0
            "Media" -> 30.0
            else -> 80.0
        }
        val factor = when (tamano) {
            "Pequeña" -> 1.0
            "Mediana" -> 1.8
            else -> 3.0
        }
        val jornales = Math.round(base * factor).toInt()
        return MultaResult(jornales = jornales, monto = jornales * JORNAL_MINIMO)
    }

    data class PrediccionResult(
        val prob: Int,
        val desde: Int,
        val hasta: Int,
        val lectura: String
    )

    fun calcularPrediccion(fuerza: Double, prueba: Double, precedente: Double): PrediccionResult {
        val prob = Math.round(fuerza * 0.35 + prueba * 0.4 + precedente * 0.25).toInt()
        val desde = Math.max(5, prob - 14)
        val hasta = Math.min(97, prob + 14)
        val lectura = when {
            prob >= 70 -> "Escenario favorable: avanzar con estrategia documentada."
            prob >= 45 -> "Escenario equilibrado: reforzar prueba y precedente antes de decidir."
            else -> "Escenario sensible: evaluar conciliación o fortalecer el caso con más prueba."
        }
        return PrediccionResult(prob = prob, desde = desde, hasta = hasta, lectura = lectura)
    }

    fun anonimizar(texto: String): String {
        var res = texto
        res = res.replace(Regex("\\b\\d{6,9}-\\d\\b"), "[RUC]")
        res = res.replace(Regex("\\b\\d{1,2}\\.\\d{3}\\.\\d{3}\\b|\\b\\d{6,9}\\b"), "[CÉDULA]")
        res = res.replace(Regex("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}"), "[CORREO]")
        res = res.replace(Regex("\\b[A-ZÁÉÍÓÚÑ][A-Za-záéíóúñ ]+ S\\.A\\."), "[EMPRESA]")
        res = res.replace(Regex("\\b[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+ [A-ZÁÉÍÓÚÑ][a-záéíóúñ]+\\b"), "[NOMBRE]")
        return res
    }
}
