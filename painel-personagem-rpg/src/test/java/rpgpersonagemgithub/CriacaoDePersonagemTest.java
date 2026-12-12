package rpgpersonagemgithub;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilderFactory;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

@DisplayName("Criação de personagem")
class CriacaoDePersonagemTest {

    private static final String[] CLASSES = {"Guerreiro", "Mago", "Arqueiro"};
    private static final String[] RACAS = {"Humano", "Elfo", "Anão"};

    private static Personagem guerreiroHumano(int nivel, boolean itemRaro) {
        return CriacaoDePersonagem.criar("Aragorn", "Guerreiro", "Humano", nivel, itemRaro);
    }

    @Nested
    @DisplayName("a classe muda a vida e o ataque")
    class PorClasse {

        @ParameterizedTest(name = "{0} + Humano, nível 1: vida {1}, ataque {2}")
        @CsvSource({
            "Guerreiro, 145, 18",
            "Mago,      105, 37",
            "Arqueiro,  125, 27",
        })
        void calculaPelaClasse(String classe, int vida, int ataque) {
            Personagem p = CriacaoDePersonagem.criar("Teste", classe, "Humano", 1, false);

            assertAll(
                    () -> assertEquals(vida, p.vida(), "vida"),
                    () -> assertEquals(ataque, p.ataque(), "ataque"));
        }
    }

    @Nested
    @DisplayName("a raça muda a vida e o ataque")
    class PorRaca {

        @ParameterizedTest(name = "Guerreiro + {0}, nível 1: vida {1}, ataque {2}")
        @CsvSource({
            "Humano, 145, 18",
            "Elfo,   135, 28",
            "Anão,   160, 15",
        })
        void calculaPelaRaca(String raca, int vida, int ataque) {
            Personagem p = CriacaoDePersonagem.criar("Teste", "Guerreiro", raca, 1, false);

            assertAll(
                    () -> assertEquals(vida, p.vida(), "vida"),
                    () -> assertEquals(ataque, p.ataque(), "ataque"));
        }
    }

    @Nested
    @DisplayName("o nível de dificuldade")
    class PorNivel {

        @ParameterizedTest(name = "nível {0}: vida {1}, ataque {2}")
        @CsvSource({
            "1, 145, 18",
            "2, 155, 20",
            "3, 165, 22",
            "4, 175, 24",
            "5, 185, 26",
        })
        @DisplayName("soma 10 de vida e 2 de ataque por nível, como os if/else originais")
        void somaPorNivel(int nivel, int vida, int ataque) {
            Personagem p = guerreiroHumano(nivel, false);

            assertAll(
                    () -> assertEquals(vida, p.vida(), "vida"),
                    () -> assertEquals(ataque, p.ataque(), "ataque"));
        }

        @ParameterizedTest(name = "nível {0} é recusado")
        @ValueSource(ints = {0, 6, -1})
        @DisplayName("fora de 1 a 5 é recusado (o slider antigo permitia o nível 0, que não somava nada)")
        void foraDaFaixa(int nivel) {
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                    () -> guerreiroHumano(nivel, false));

            assertEquals("O nível de dificuldade deve ficar entre 1 e 5.", erro.getMessage());
        }
    }

    @Nested
    @DisplayName("o item raro")
    class ItemRaro {

        @Test
        @DisplayName("troca 30 de vida por 20 de ataque")
        void trocaVidaPorAtaque() {
            Personagem sem = guerreiroHumano(1, false);
            Personagem com = guerreiroHumano(1, true);

            assertAll(
                    () -> assertEquals(115, com.vida()),
                    () -> assertEquals(38, com.ataque()),
                    () -> assertEquals(sem.vida() - 30, com.vida()),
                    () -> assertEquals(sem.ataque() + 20, com.ataque()));
        }

        @Test
        @DisplayName("nenhuma combinação deixa o personagem com vida zero ou negativa")
        void vidaSemprePositiva() {
            for (String classe : CLASSES) {
                for (String raca : RACAS) {
                    for (int nivel = CriacaoDePersonagem.NIVEL_MINIMO; nivel <= CriacaoDePersonagem.NIVEL_MAXIMO; nivel++) {
                        Personagem p = CriacaoDePersonagem.criar("Teste", classe, raca, nivel, true);
                        assertTrue(p.vida() > 0, () -> "vida não positiva: " + p);
                    }
                }
            }
            //o pior caso é Mago + Elfo, nível 1, com item raro
            assertEquals(65, CriacaoDePersonagem.criar("Teste", "Mago", "Elfo", 1, true).vida());
        }
    }

    @Nested
    @DisplayName("a validação")
    class Validacao {

        @ParameterizedTest(name = "nome [{0}] é recusado")
        @NullAndEmptySource
        @ValueSource(strings = {"   ", "\t"})
        @DisplayName("recusa nome em branco (antes o resumo saía sem nome)")
        void nomeEmBranco(String nome) {
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                    () -> CriacaoDePersonagem.criar(nome, "Mago", "Elfo", 1, false));

            assertEquals("Informe o nome do personagem.", erro.getMessage());
        }

        @Test
        @DisplayName("descarta os espaços das pontas do nome")
        void apagaEspacosDoNome() {
            Personagem p = CriacaoDePersonagem.criar("  Legolas  ", "Arqueiro", "Elfo", 1, false);

            assertEquals("Legolas", p.nome());
        }

        @Test
        @DisplayName("recusa classe que não existe")
        void classeDesconhecida() {
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                    () -> CriacaoDePersonagem.criar("Teste", "Bardo", "Humano", 1, false));

            assertEquals("Classe desconhecida: Bardo", erro.getMessage());
        }

        @Test
        @DisplayName("recusa raça que não existe")
        void racaDesconhecida() {
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                    () -> CriacaoDePersonagem.criar("Teste", "Mago", "Orc", 1, false));

            assertEquals("Raça desconhecida: Orc", erro.getMessage());
        }

        @Test
        @DisplayName("recusa classe ou raça nulas")
        void classeOuRacaNulas() {
            assertThrows(NullPointerException.class,
                    () -> CriacaoDePersonagem.criar("Teste", null, "Humano", 1, false));
            assertThrows(NullPointerException.class,
                    () -> CriacaoDePersonagem.criar("Teste", "Mago", null, 1, false));
        }
    }

    @Nested
    @DisplayName("o resumo")
    class Resumo {

        @Test
        @DisplayName("mostra todas as escolhas e os totais, uma por linha")
        void conteudo() {
            String resumo = CriacaoDePersonagem.criar("Gimli", "Guerreiro", "Anão", 3, true).resumo();

            assertEquals("""
                    O nome escolhido do personagem é: Gimli
                    A classe escolhida do herói é: Guerreiro
                    A raça escolhida do herói é: Anão
                    O nível de dificuldade escolhido é: 3
                    Foi adicionado o item raro? Sim
                    O total de vida do personagem é: 150
                    O total de ataque do personagem é: 39""", resumo);
        }

        @Test
        @DisplayName("escreve Não quando o item raro não foi escolhido")
        void itemRaroNao() {
            assertTrue(guerreiroHumano(1, false).resumo().contains("Foi adicionado o item raro? Não"));
        }

        @Test
        @DisplayName("nenhuma linha começa com espaço (a mensagem antiga tinha \"\\n A Classe...\")")
        void semEspacoNoComecoDasLinhas() {
            assertFalse(guerreiroHumano(1, false).resumo().lines().anyMatch(linha -> linha.startsWith(" ")));
        }
    }

    /**
     * Lê o .form do NetBeans (a fonte da tela) para garantir que a tela e as regras
     * continuam combinando: se alguém acrescentar uma opção no combo sem ensinar a regra,
     * ou mudar a faixa do slider, este teste avisa.
     */
    @Nested
    @DisplayName("a tela combina com as regras")
    class ContratoComATela {

        private static final Path FORM = Path.of("src/main/java/rpgpersonagemgithub/MontagemPersonagemRPG.form");
        private static Document form;

        @BeforeAll
        static void lerForm() throws Exception {
            DocumentBuilderFactory fabrica = DocumentBuilderFactory.newInstance();
            fabrica.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            form = fabrica.newDocumentBuilder().parse(FORM.toFile());
        }

        @Test
        @DisplayName("toda classe e toda raça do combo são aceitas pelas regras")
        void opcoesDosCombos() {
            List<String> classes = itensDoCombo("comboClasse");
            List<String> racas = itensDoCombo("comboRaca");

            assertEquals(List.of(CLASSES), classes);
            assertEquals(List.of(RACAS), racas);
            for (String classe : classes) {
                for (String raca : racas) {
                    assertDoesNotThrow(() -> CriacaoDePersonagem.criar("Teste", classe, raca, 1, false),
                            classe + " + " + raca);
                }
            }
        }

        @Test
        @DisplayName("o slider vai de 1 a 5 e começa no 1")
        void faixaDoSlider() {
            Element slider = componente("sliderDificuldade");

            assertAll(
                    () -> assertEquals(String.valueOf(CriacaoDePersonagem.NIVEL_MINIMO), propriedade(slider, "minimum")),
                    () -> assertEquals(String.valueOf(CriacaoDePersonagem.NIVEL_MAXIMO), propriedade(slider, "maximum")),
                    () -> assertEquals(String.valueOf(CriacaoDePersonagem.NIVEL_MINIMO), propriedade(slider, "value")));
        }

        @Test
        @DisplayName("o botão usa actionPerformed, que também responde ao teclado")
        void botaoRespondeAoTeclado() {
            NodeList eventos = componente("botaoCriar").getElementsByTagName("EventHandler");

            assertEquals(1, eventos.getLength());
            assertEquals("actionPerformed", ((Element) eventos.item(0)).getAttribute("event"));
        }

        private static Element componente(String nome) {
            NodeList componentes = form.getElementsByTagName("Component");
            for (int i = 0; i < componentes.getLength(); i++) {
                Element componente = (Element) componentes.item(i);
                if (nome.equals(componente.getAttribute("name"))) {
                    return componente;
                }
            }
            throw new AssertionError("componente não encontrado no .form: " + nome);
        }

        private static List<String> itensDoCombo(String nome) {
            NodeList itens = componente(nome).getElementsByTagName("StringItem");
            List<String> valores = new ArrayList<>();
            for (int i = 0; i < itens.getLength(); i++) {
                valores.add(((Element) itens.item(i)).getAttribute("value"));
            }
            return valores;
        }

        private static String propriedade(Element componente, String nome) {
            NodeList propriedades = componente.getElementsByTagName("Property");
            for (int i = 0; i < propriedades.getLength(); i++) {
                Element propriedade = (Element) propriedades.item(i);
                if (nome.equals(propriedade.getAttribute("name"))) {
                    return propriedade.getAttribute("value");
                }
            }
            throw new AssertionError("propriedade " + nome + " não encontrada");
        }
    }
}
