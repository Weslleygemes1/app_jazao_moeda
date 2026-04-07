package com.example.appjazao

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // Variáveis para guardar o estado do jogo
    private var escolhaUsuario: String = ""
    private var vitorias: Int = 0 // Contador de vitórias

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Configuração Edge-to-Edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Referenciar os componentes (incluindo o novo contador)
        val btnCara = findViewById<Button>(R.id.btnCara)
        val btnCoroa = findViewById<Button>(R.id.btnCoroa)
        val btnGirar = findViewById<Button>(R.id.btnGirar)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        val txtContador = findViewById<TextView>(R.id.txtContador) // Novo campo

        // 2. Seleção de Cara
        btnCara.setOnClickListener {
            escolhaUsuario = "Cara"
            txtResultado.text = "Você escolheu: Cara"
        }

        // 3. Seleção de Coroa
        btnCoroa.setOnClickListener {
            escolhaUsuario = "Coroa"
            txtResultado.text = "Você escolheu: Coroa"
        }

        // 4. Lógica de Girar e Contabilizar
        btnGirar.setOnClickListener {
            if (escolhaUsuario == "") {
                txtResultado.text = "Escolha Cara ou Coroa primeiro!"
            } else {
                val opcoes = listOf("Cara", "Coroa")
                val resultadoSorteio = opcoes.random()

                if (escolhaUsuario == resultadoSorteio) {
                    // SE GANHOU:
                    vitorias++ // Soma 1 ao contador (mesmo que vitorias = vitorias + 1)
                    txtResultado.text = "Deu $resultadoSorteio: VOCÊ GANHOU! 🎉"
                    txtContador.text = "Vitórias: $vitorias" // Atualiza o texto do placar
                } else {
                    // SE PERDEU:
                    txtResultado.text = "Deu $resultadoSorteio: Você perdeu. 😢"
                }
            }
        }
    }
}