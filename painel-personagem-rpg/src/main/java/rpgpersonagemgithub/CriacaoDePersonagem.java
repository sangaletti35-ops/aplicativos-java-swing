package rpgpersonagemgithub;

import java.util.Objects;

/**
 * Regras de criação do personagem, separadas da tela para que possam ser testadas
 * sem abrir nenhuma janela.
 *
 * @author Mauricio Sangaletti
 */
public final class CriacaoDePersonagem {

    /** Vida de todo personagem antes de somar classe, raça, nível e item raro. */
    public static final int VIDA_BASE = 100;
    /** Ataque de todo personagem antes de somar classe, raça, nível e item raro. */
    public static final int ATAQUE_BASE = 10;
    /** Menor nível de dificuldade aceito (o slider começa nele). */
    public static final int NIVEL_MINIMO = 1;
    /** Maior nível de dificuldade aceito. */
    public static final int NIVEL_MAXIMO = 5;

    private CriacaoDePersonagem() {
        //só tem métodos estáticos: não faz sentido criar objetos desta classe
    }

    /**
     * Cria o personagem e calcula a vida e o ataque.
     *
     * @param nome               nome do personagem; os espaços das pontas são descartados
     * @param classe             Guerreiro, Mago ou Arqueiro
     * @param raca               Humano, Elfo ou Anão
     * @param nivelDeDificuldade de {@value #NIVEL_MINIMO} a {@value #NIVEL_MAXIMO}
     * @param itemRaro           se o jogador escolheu levar o item raro
     * @return o personagem com a vida e o ataque já calculados
     * @throws IllegalArgumentException se o nome estiver em branco, o nível estiver fora da
     *                                  faixa ou a classe/raça não existir
     * @throws NullPointerException     se a classe ou a raça forem {@code null}
     */
    public static Personagem criar(String nome, String classe, String raca,
            int nivelDeDificuldade, boolean itemRaro) {
        //sem nome, o resumo sairia em branco
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Informe o nome do personagem.");
        }
        //o slider ia de 0 a 5, e o nível 0 não somava nada: agora só vale de 1 a 5
        if (nivelDeDificuldade < NIVEL_MINIMO || nivelDeDificuldade > NIVEL_MAXIMO) {
            throw new IllegalArgumentException("O nível de dificuldade deve ficar entre "
                    + NIVEL_MINIMO + " e " + NIVEL_MAXIMO + ".");
        }
        Objects.requireNonNull(classe, "classe");
        Objects.requireNonNull(raca, "raca");

        //variáveis do tipo inteiro para trabalhar com a vida e o ataque do personagem
        int vida = VIDA_BASE;
        int ataque = ATAQUE_BASE;

        //escolha caso: cada classe possui vida e ataque com valores diferentes
        switch (classe) {
            case "Guerreiro" -> { vida += 30; ataque += 1; }
            case "Mago" -> { vida -= 10; ataque += 20; }
            case "Arqueiro" -> { vida += 10; ataque += 10; }
            default -> throw new IllegalArgumentException("Classe desconhecida: " + classe);
        }

        //escolha caso para a raça do herói, pois também traz consequências na vida e no ataque
        switch (raca) {
            case "Humano" -> { vida += 5; ataque += 5; }
            case "Elfo" -> { vida -= 5; ataque += 15; }
            case "Anão" -> { vida += 20; ataque += 2; }
            default -> throw new IllegalArgumentException("Raça desconhecida: " + raca);
        }

        //cada nível de dificuldade soma 10 de vida e 2 de ataque (nível 3: +30 e +6),
        //o mesmo resultado da sequência de if/else que existia antes
        vida += 10 * nivelDeDificuldade;
        ataque += 2 * nivelDeDificuldade;

        //consequências de aderir ao item raro
        if (itemRaro) {
            ataque += 20;
            vida -= 30;
        }

        return new Personagem(nome.strip(), classe, raca, nivelDeDificuldade, itemRaro, vida, ataque);
    }
}
