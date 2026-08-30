<div align="center">

![banner](https://capsule-render.vercel.app/api?type=waving&color=0:5382A1,100:E76F00&height=180&section=header&text=Painel%20do%20Personagem&fontSize=36&fontColor=ffffff&animation=fadeIn&fontAlignY=35&desc=Criador%20de%20Personagens%20RPG%20em%20Java%20Swing&descAlignY=55&descSize=16)

![Java](https://img.shields.io/badge/Java-E76F00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-5382A1?style=for-the-badge&logo=java&logoColor=white)

</div>

## 🧙 Sobre o Projeto

Aplicação desktop em **Java Swing** que simula a criação de um personagem de RPG. O usuário informa o **nome**, escolhe a **classe**, a **raça**, define o **nível de dificuldade** e decide se quer começar com um **item raro** — cada escolha influencia diretamente os atributos finais de **Vida** e **Ataque** do personagem.

---

## 🎮 Como Funciona

| Campo | Componente | Efeito |
|---|---|---|
| Nome | `JTextField` | Identificação do personagem |
| Classe | `JComboBox` | Define o primeiro ajuste de Vida/Ataque |
| Raça | `JComboBox` | Aplica um segundo ajuste de Vida/Ataque |
| Nível de Dificuldade | `JSlider` (1 a 5) | Quanto maior, maior o bônus inicial |
| Item Raro | `JCheckBox` | Aumenta o Ataque, mas reduz a Vida (risco x recompensa) |

Ao clicar em **Criar Personagem**, o sistema calcula os atributos finais e exibe um resumo completo em um `JOptionPane`.

---

## ⚖️ Regra de Negócio

- Todo personagem começa com uma base de **Vida** e **Ataque**.
- **Classe** e **Raça** somam ou subtraem valores dessa base (ex: Mago tem mais ataque e menos vida; Anão tem mais vida).
- O **nível de dificuldade** adiciona um bônus proporcional — quanto mais difícil, mais forte o personagem já começa.
- O **item raro** é uma escolha de risco: dá um bônus significativo de ataque, mas custa uma perda relevante de vida.

---

## 📸 Capturas de Tela

<div align="center">

**Tela Inicial**

<img width="1366" height="768" alt="Captura de tela 2026-08-30 133701" src="https://github.com/user-attachments/assets/76cfcb9f-7825-495a-b896-0c87c49c852a" />


**Personagem Configurado**

<img width="1366" height="768" alt="Captura de tela 2026-08-30 133846" src="https://github.com/user-attachments/assets/2f7ebbcf-7360-411e-9803-342ebe4d2642" />

**Resultado (Vida/Ataque)**

<img width="1366" height="768" alt="Captura de tela 2026-08-30 133956" src="https://github.com/user-attachments/assets/3c09a027-f98e-4b24-b9df-0f9b34ba28f5" />


**Código Fonte Comentado**
<img width="1366" height="768" alt="Captura de tela 2026-08-30 135115" src="https://github.com/user-attachments/assets/4086083a-358d-42b0-adac-91e8126a8ac8" />
<img width="1366" height="768" alt="Captura de tela 2026-08-30 135331" src="https://github.com/user-attachments/assets/ff00c088-f8ab-406d-9226-1b96c8422046" />
<img width="1366" height="768" alt="Captura de tela 2026-08-30 135422" src="https://github.com/user-attachments/assets/11a2bad3-7fd0-4836-b8ec-a32a37b46d18" />
</div>

---

## 🛠️ Tecnologias

- Java
- Java Swing
- Apache NetBeans IDE

---

## 🚀 Como Executar

1. Abra a pasta deste projeto no **NetBeans**.
2. Localize a classe principal (arquivo com o método `main`).
3. Execute com **Run** (`Shift + F6`).
