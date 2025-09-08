package santos.angel.asignacion4_calculadoraimc_santos

import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    @RequiresApi(Build.VERSION_CODES.M)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val weight: EditText = findViewById(R.id.editTxtPeso)
        val height: EditText = findViewById(R.id.editTxtEstatura)
        val imc: TextView = findViewById(R.id.txtIMC)
        val range: TextView = findViewById(R.id.txtRange)
        val btn: Button = findViewById(R.id.btnCalcular)

        btn.setOnClickListener {
            val pesoStr = weight.text.toString()
            val alturaStr = height.text.toString()

            val peso = pesoStr.toFloat()
            val altura = alturaStr.toFloat()
            val imcValue = peso / (altura * altura)
            imc.text = String.format("%.2f", imcValue)
            val rango = when {
                imcValue < 18.5 -> "Bajo peso".also { range.setTextColor(getColor(R.color.colorGreenish)) }
                imcValue in 18.5..24.9 -> "Normal".also { range.setTextColor(getColor(R.color.colorGreen)) }
                imcValue in 25.0..29.9 -> "Sobrepeso".also { range.setTextColor(getColor(R.color.colorYellow)) }
                imcValue in 30.0..34.9 -> "Obesidad grado 1".also { range.setTextColor(getColor(R.color.colorOrange)) }
                imcValue in 35.0..39.9 -> "Obesidad grado 2".also { range.setTextColor(getColor(R.color.colorBrown)) }
                else -> "Obesidad grado 3".also { range.setTextColor(getColor(R.color.colorRed)) }
            }

            range.text = "$rango"
        }
    }
}