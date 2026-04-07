package com.example.appjazao

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView // Adicionado
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide // Adicionado (Certifique-se de ter feito o Sync no Gradle)

class MainActivity : AppCompatActivity() {

    private var escolhaUsuario: String = ""
    private var vitorias: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Referenciar os componentes
        val btnCara = findViewById<Button>(R.id.btnCara)
        val btnCoroa = findViewById<Button>(R.id.btnCoroa)
        val btnGirar = findViewById<Button>(R.id.btnGirar)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        val txtContador = findViewById<TextView>(R.id.txtContador)
        val imgMoeda = findViewById<ImageView>(R.id.imgMoeda) // Referência da imagem da moeda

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

        // 4. Lógica de Girar com Animação
        btnGirar.setOnClickListener {
            if (escolhaUsuario == "") {
                txtResultado.text = "Escolha Cara ou Coroa primeiro!"
            } else {
                // Inicia a animação do GIF usando Glide
                Glide.with(this).load(R.drawable.moeda_girando).into(imgMoeda)

                txtResultado.text = "Girando..."

                // Espera 2 segundos (2000ms) para mostrar o resultado
                imgMoeda.postDelayed({
                    val opcoes = listOf("Cara", "Coroa")
                    val resultadoSorteio = opcoes.random()

                    // Atualiza a imagem para o resultado parado
                    if (resultadoSorteio == "Cara") {
                        imgMoeda.setImageResource(R.drawable.fundo_moeda) // Imagem da Cara
                    } else {
                        imgMoeda.setImageResource(R.drawable.fundo_moeda) // Imagem da Coroa
                    }

                    // Verifica se o usuário ganhou
                    if (escolhaUsuario == resultadoSorteio) {
                        vitorias++
                        txtResultado.text = "Deu $resultadoSorteio: VOCÊ GANHOU! 🎉"
                        txtContador.text = "Vitórias: $vitorias"
                    } else {
                        txtResultado.text = "Deu $resultadoSorteio: Você perdeu. 😢"
                    }
                }, 2000)
            }
        }
    }
}