package com.example.recomendadordefilmes
// Importa a classe base para Activities
import androidx.appcompat.app.AppCompatActivity
// Importa o Bundle que armazena o estado da Activity
import android.os.Bundle
// Importa os componentes visuais utilizados
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
// Classe principal da tela do aplicativo
class MainActivity : AppCompatActivity() {
    // Método executado quando a Activity é criada
    override fun onCreate(savedInstanceState: Bundle?) {
// Chama o comportamento padrão da Activity
        super.onCreate(savedInstanceState)
// Conecta esta Activity com o layout activity_main.xml
        setContentView(R.layout.activity_main)
// Variável que representa o campo onde o usuário digita a idade
        val campoIdade = findViewById<EditText>(R.id.editIdade)
// Variável que representa o botão
        val botao = findViewById<Button>(R.id.botaoRecomendar)
// Variável que representa o TextView onde aparecerá o resultado
        val resultado = findViewById<TextView>(R.id.textResultado)
// Define o que acontece quando o botão for clicado
        botao.setOnClickListener {
// Pega o texto digitado no campo de idade
            val idadeTexto = campoIdade.text.toString()
// Verifica se o campo está vazio

            if (idadeTexto.isEmpty()) {
// Exibe mensagem pedindo para digitar a idade
                resultado.text = "Por favor, digite sua idade."
            } else {
// Converte o texto digitado para número inteiro
                val idade = idadeTexto.toInt()
// Chama a função que decide qual recomendação mostrar
                val recomendacao = recomendarFilme(idade)
// Mostra o resultado na tela
                resultado.text = recomendacao
            }
        }
    }
    /*
    Função responsável por decidir qual tipo de filme recomendar
    com base na idade do usuário
    */
    private fun recomendarFilme(idade: Int): String {
// Estrutura when usada para verificar condições
        return when {
// Se idade for menor ou igual a 12
            idade <= 12 ->
                "Recomendação: filmes infantis."
// Se idade estiver entre 13 e 18
            idade in 13..18 ->
                "Recomendação: filmes para adolescentes."
// Se idade for maior que 18
            idade > 18 ->
                "Recomendação: filmes para adultos."
// Caso nenhuma condição seja atendida
            else ->
                "Idade inválida."
        }
    }
}