<div align="center">

![banner](https://capsule-render.vercel.app/api?type=waving&color=0:5382A1,100:E76F00&height=180&section=header&text=Painel%20do%20Personagem&fontSize=36&fontColor=ffffff&animation=fadeIn&fontAlignY=35&desc=Criador%20de%20Personagens%20RPG%20em%20Java%20Swing&descAlignY=55&descSize=16)

![Java](https://img.shields.io/badge/Java-17%2B-E76F00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-5382A1?style=for-the-badge&logo=java&logoColor=white)
![JUnit](https://img.shields.io/badge/testes-JUnit-25A162?style=for-the-badge&logo=junit5&logoColor=white)

[![testes](https://github.com/sangaletti35-ops/aplicativos-java-swing/actions/workflows/testes.yml/badge.svg)](https://github.com/sangaletti35-ops/aplicativos-java-swing/actions/workflows/testes.yml)

</div>

## 🧙 Sobre o Projeto

Aplicação desktop em **Java Swing** que simula a criação de um personagem de RPG. O usuário informa o **nome**, escolhe a **classe**, a **raça**, define o **nível de dificuldade** e decide se quer começar com um **item raro** — cada escolha influencia diretamente os atributos finais de **Vida** e **Ataque** do personagem.

---

## 🎮 Como Funciona

| Campo | Componente | Efeito |
|---|---|---|
| Nome | `JTextField` | Identificação do personagem (obrigatório) |
| Classe | `JComboBox` | Define o primeiro ajuste de Vida/Ataque |
| Raça | `JComboBox` | Aplica um segundo ajuste de Vida/Ataque |
| Nível de Dificuldade | `JSlider` (1 a 5) | Quanto maior, maior o bônus inicial |
| Item Raro | `JCheckBox` | Aumenta o Ataque, mas reduz a Vida (risco x recompensa) |

Ao clicar em **Criar Personagem** — ou apertar **Enter** em qualquer campo — o sistema calcula os atributos finais e exibe um resumo completo em um `JOptionPane`. Sem nome, a tela avisa e devolve o cursor para o campo.

---

## ⚖️ Regra de Negócio

Todo personagem começa com **100 de Vida** e **10 de Ataque**. Depois, cada escolha soma ou subtrai:

| Escolha | Vida | Ataque |
|---|---:|---:|
| Guerreiro | +30 | +1 |
| Mago | −10 | +20 |
| Arqueiro | +10 | +10 |
| Humano | +5 | +5 |
| Elfo | −5 | +15 |
| Anão | +20 | +2 |
| Nível de dificuldade *n* (1 a 5) | +10 × *n* | +2 × *n* |
| Item raro | −30 | +20 |

Exemplo: **Guerreiro + Anão, nível 3, com item raro** → Vida 100 + 30 + 20 + 30 − 30 = **150**; Ataque 10 + 1 + 2 + 6 + 20 = **39**.

---

## 📸 Capturas de Tela

<div align="center">

**Personagem configurado**

<img src="docs/tela.png" width="406" alt="Janela com o nome Gimli, classe Guerreiro, raça Anão, nível 3 e item raro marcado">

**Resultado (Vida/Ataque)**

<img src="docs/resultado.png" width="334" alt="Resumo do personagem: Gimli, Guerreiro, Anão, nível 3, item raro sim, vida 150 e ataque 39">

</div>

---

## 🗂️ Estrutura

```text
painel-personagem-rpg/
├── pom.xml                                   ← projeto Maven (o NetBeans abre direto)
├── mvnw / mvnw.cmd                           ← Maven Wrapper: não precisa instalar o Maven
└── src/
    ├── main/java/rpgpersonagemgithub/
    │   ├── MontagemPersonagemRPG.java        ← a tela (Swing) e o main
    │   ├── MontagemPersonagemRPG.form        ← o desenho da tela no editor do NetBeans
    │   ├── CriacaoDePersonagem.java          ← as regras de vida e ataque
    │   └── Personagem.java                   ← o personagem pronto e o texto do resumo
    └── test/java/rpgpersonagemgithub/
        └── CriacaoDePersonagemTest.java      ← testes automatizados (JUnit)
```

A tela só lê os campos e mostra o resultado; as contas ficam em [`CriacaoDePersonagem`](src/main/java/rpgpersonagemgithub/CriacaoDePersonagem.java). Separadas da janela, as regras podem ser testadas sem abrir interface nenhuma.

---

## 🛠️ Tecnologias

- Java 17+ (testado também no Java 25)
- Java Swing
- Apache NetBeans IDE
- Maven + JUnit (testes)
- GitHub Actions (os testes rodam a cada push)

---

## 🚀 Como Executar

**No NetBeans:**

1. **File → Open Project** e escolha a pasta `painel-personagem-rpg` (ela aparece com o ícone de projeto Maven).
2. Clique em **Run Project** (`F6`).

Para editar a tela no modo visual, abra `MontagemPersonagemRPG.java` e use a aba **Design**.

**Pelo terminal** (precisa só do Java 17 ou mais novo):

```bash
cd painel-personagem-rpg
./mvnw verify                          # no Windows: mvnw.cmd verify
java -jar target/painel-personagem-rpg.jar
```

---

## 🧪 Testes

`./mvnw verify` compila, roda os **30 testes** e gera o `.jar`. Eles conferem:

- a vida e o ataque de cada classe, cada raça e cada um dos 5 níveis;
- o efeito do item raro e que nenhuma combinação deixa a vida zerada ou negativa;
- que nome em branco, nível fora de 1 a 5 e classe/raça desconhecidas são recusados;
- o texto exato do resumo;
- que a tela combina com as regras: um teste lê o `.form` e confere as opções dos combos e a faixa do slider.

### 🐞 Bugs corrigidos

| Antes | Agora |
|---|---|
| O botão só respondia ao **mouse** (evento `mouseClicked`): com o foco nele, Espaço e Enter não faziam nada | Evento `actionPerformed` (mouse, Espaço e Enter) e o botão é o padrão da janela |
| O slider ia de **0 a 5** e começava no 5; o nível 0 não dava bônus nenhum | Vai de 1 a 5, começa no 1, e as regras recusam valores fora da faixa |
| Nome em branco gerava um resumo **sem nome** | A tela avisa e volta para o campo |
| Rótulo "Nível de difiucldade" e caixa do item raro repetindo "Item Raro" | Texto corrigido e a caixa mostra o efeito: "+20 de ataque, -30 de vida" |
| Janela sem título, no canto da tela; resumo sem título e com espaço no começo das linhas | Título "Criador de Personagem RPG", janela centralizada, resumo "Personagem criado" alinhado |
| Pasta com o `.java` e o `.form` soltos (não abria como projeto) e classe chamada `MontagemPersonagemRPM` | Projeto Maven que abre no NetBeans, classe `MontagemPersonagemRPG` |
| Componentes com nomes genéricos (`jTextField1`, `jComboBox2`...) | Nomes que dizem o que são: `campoNome`, `comboRaca`, `botaoCriar`... |
