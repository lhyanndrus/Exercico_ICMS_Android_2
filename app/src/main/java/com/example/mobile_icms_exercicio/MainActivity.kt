package com.example.mobile_icms_exercicio

import android.os.Bundle
import android.view.View // IMPORTANTE: Faltava o import do View
import android.widget.EditText // IMPORTANTE: Faltava o import do EditText
import android.widget.TextView // IMPORTANTE: Faltava o import do TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var mEditTextEstado: EditText
    private lateinit var mEditTextValor: EditText
    private lateinit var mTextViewPorcentagem: TextView
    private lateinit var mTextViewTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        mEditTextEstado = findViewById(R.id.textEstado)
        mEditTextValor = findViewById(R.id.textValorMercadoria)
        mTextViewPorcentagem = findViewById(R.id.textIcmsPorcentagem)
        mTextViewTotal = findViewById(R.id.textValorTotal)
    }

    fun calcular(view: View) {
        val estado: String = mEditTextEstado.text.toString().trim().uppercase()
        val valorString: String = mEditTextValor.text.toString()

        // Tratamento simples caso o usuário clique em calcular com o campo de valor vazio
        if (valorString.isEmpty()) {
            mEditTextValor.error = "Digite um valor"
            return
        }

        val valor: Double = valorString.toDouble() // Alterado para Double para maior precisão
        var porcentagem: Double = 0.0 // Mudou para 'var' e Double
        val valorTotal: Double // Pode continuar 'val' se for atribuída uma única vez após a lógica

        // O bloco 'when' em Kotlin pode retornar um valor diretamente, o que deixa o código mais limpo
        porcentagem = when (estado) {
            "SC", "ES", "MS", "RS" -> 0.17
            "GO" -> 0.175
            "SP", "PR" -> 0.18
            else -> 0.0 // Caso o estado não esteja na lista ou seja inválido
        }

        valorTotal = valor + (valor * porcentagem)

        // Exibe a porcentagem formatada (ex: 17.0%)
        mTextViewPorcentagem.text = "${porcentagem * 100}%"
        // Exibe o valor total formatado em Reais
        mTextViewTotal.text = String.format("R$ %.2f", valorTotal)
    }
}