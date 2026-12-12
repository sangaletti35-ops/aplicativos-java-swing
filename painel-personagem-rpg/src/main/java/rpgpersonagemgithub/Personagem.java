package rpgpersonagemgithub;

/**
 * Personagem já criado, com a vida e o ataque calculados por {@link CriacaoDePersonagem}.
 *
 * @author Mauricio Sangaletti
 */
public record Personagem(String nome, String classe, String raca, int nivelDeDificuldade,
        boolean itemRaro, int vida, int ataque) {

    /**
     * Texto da mensagem final: uma característica por linha.
     *
     * @return o resumo do personagem
     */
    public String resumo() {
        //para converter em Sim/Não em vez de aparecer true/false
        String modoTexto = itemRaro ? "Sim" : "Não";
        return String.join("\n",
                "O nome escolhido do personagem é: " + nome,
                "A classe escolhida do herói é: " + classe,
                "A raça escolhida do herói é: " + raca,
                "O nível de dificuldade escolhido é: " + nivelDeDificuldade,
                "Foi adicionado o item raro? " + modoTexto,
                "O total de vida do personagem é: " + vida,
                "O total de ataque do personagem é: " + ataque);
    }
}
