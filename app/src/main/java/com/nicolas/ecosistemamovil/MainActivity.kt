package com.nicolas.ecosistemamovil

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.util.TypedValue
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d("EcosistemaMovil", "Actividad creada correctamente")
        Log.i("EcosistemaMovil", "Mostrando paradigmas móviles")
        Log.w("EcosistemaMovil", "Mensaje de advertencia de prueba")
        Log.e("EcosistemaMovil", "Mensaje de error de prueba")

        val scrollView = ScrollView(this)
        scrollView.setBackgroundColor(Color.parseColor("#F5F5F5"))

        val mainLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
        }

        val titulo = TextView(this).apply {
            text = "Paradigmas de Desarrollo Móvil"
            setTextColor(Color.BLACK)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 24f)
            setTypeface(typeface, android.graphics.Typeface.BOLD)
            gravity = Gravity.CENTER_HORIZONTAL
        }

        val subtitulo = TextView(this).apply {
            text = "Resumen de enfoques principales para crear aplicaciones móviles"
            setTextColor(Color.DKGRAY)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(0, dp(8), 0, dp(20))
        }

        mainLayout.addView(titulo)
        mainLayout.addView(subtitulo)

        mainLayout.addView(
            crearTarjeta(
                "Nativo",
                "Desarrollo específico para una plataforma, como Android o iOS.",
                "Mayor rendimiento y acceso completo al hardware del dispositivo."
            )
        )

        mainLayout.addView(
            crearTarjeta(
                "Híbrido",
                "Aplicaciones construidas con tecnologías web como HTML, CSS y JavaScript.",
                "Se ejecutan dentro de un contenedor nativo y permiten un solo código base."
            )
        )

        mainLayout.addView(
            crearTarjeta(
                "Multiplataforma",
                "Uso de frameworks como Flutter o React Native.",
                "Permite compartir gran parte del código entre Android e iOS con buen rendimiento."
            )
        )

        scrollView.addView(mainLayout)
        setContentView(scrollView)
    }

    private fun crearTarjeta(titulo: String, descripcion: String, ventaja: String): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.WHITE)
            setPadding(dp(16), dp(16), dp(16), dp(16))

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.bottomMargin = dp(16)
            layoutParams = params

            addView(TextView(this@MainActivity).apply {
                text = titulo
                setTextColor(Color.BLACK)
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 20f)
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            })

            addView(TextView(this@MainActivity).apply {
                text = descripcion
                setTextColor(Color.DKGRAY)
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f)
                setPadding(0, dp(8), 0, dp(8))
            })

            addView(TextView(this@MainActivity).apply {
                text = "Ventaja: $ventaja"
                setTextColor(Color.parseColor("#1B5E20"))
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
            })
        }
    }

    private fun dp(valor: Int): Int {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            valor.toFloat(),
            resources.displayMetrics
        ).toInt()
    }
}