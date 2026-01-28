# 🧠 MiniCompilador JavaPT

MiniCompilador educacional desenvolvido em Java, que implementa as principais etapas de um compilador para uma linguagem fictícia em português estruturado, chamada **JavaPT**.

O projeto foi desenvolvido com fins acadêmicos, cobrindo análise léxica, sintática, semântica e geração de código intermediário.

---

## 📌 Objetivo do Projeto

Implementar um compilador simplificado que:
- Analisa programas escritos em português estruturado.
- Detecta erros léxicos, sintáticos e semânticos.
- Gera Código Intermediário de Três Endereços (Three-Address Code).

---

## 🏗️ Arquitetura do Compilador

O compilador é dividido nas seguintes etapas:

* **Análise Léxica:** Converte o código fonte em tokens.
* **Análise Sintática:** Verifica a estrutura do programa e constrói a AST (Árvore Sintática Abstrata).
* **Análise Semântica:** Verifica escopo, tipos e declarações.
* **Geração de Código Intermediário:** Produz código linear e agnóstico de máquina (TAC).

---

## 📂 Estrutura do Projeto

```
minicompilador/
├── src/main/java/br/com/javapt/
│   ├── ast/          → Nós da AST
│   ├── lexico/       → Scanner e Tokens
│   ├── parser/       → Parser
│   ├── semantico/    → Analisador Semântico
│   ├── ir/           → Gerador de Código Intermediário
│   └── Main.java     → Ponto de entrada
│
├── src/test/java/    → Testes JUnit
├── exemplo.pj        → Programa válido de exemplo
├── exemplo_primos.pj → Programa exemplo primos
├── exemplo_erro.pj   → Programa com erros
├── pom.xml           → Configuração Maven
└── README.md
```

---

## ▶️ Como Compilar o Projeto

### Pré-requisitos
* Java JDK 21
* Maven
* VS Code (opcional)

### Compilação
No terminal, dentro da pasta do projeto:

```
mvn clean package
```

Isso irá gerar o arquivo:
`target/minicompilador.jar`

---

## ▶️ Como Executar o Compilador

Utilize o seguinte comando para interface amigavel:

```
java -jar target/minicompilador.jar <arquivo.pj>
```

**Exemplo:**
```
java -jar target/minicompilador.jar exemplo.pj
```
Utilize o seguinte comando para interface tecnica:

```
java -jar target/minicompilador.jar <arquivo.pj> --debug
```

**Exemplo:**
```
java -jar target/minicompilador.jar exemplo.pj --debug
```
---

## 📄 Linguagem JavaPT — Sintaxe

### Estrutura Básica
```
programa {
    <declarações>
    <comandos>
}
```

### 🧩 Tipos Suportados

| Tipo JavaPT |     Descrição        |
--------------------------------------
| **inteiro** | Número inteiro       |
| **decimal** | Número decimal       |
| **texto**   | Cadeia de caracteres |

### 🧠 Palavras-Reservadas

| Palavra       | Significado               |
---------------------------------------------
| **programa**  | Início do programa        |
| **inteiro**   | Tipo inteiro              |
| **decimal**   | Tipo decimal              |
| **texto**     | Tipo texto                |
| **se**        | Condicional               |
| **senao**     | Condicional alternativa   |
| **enquanto**  | Laço de repetição         |

---

## 🔣 Operadores e Símbolos

### Operadores Aritméticos

| Símbolo   | Operação      |
-----------------------------
| **+**     | Soma          |
| **-**     | Subtração     |
| **\***    | Multiplicação |
| **/**     | Divisão       |

### Operadores Relacionais

| Símbolo   | Significado    |
------------------------------
| **>**     | Maior          |
| **<**     | Menor          |
| **>=**    | Maior ou igual |
| **<=**    | Menor ou igual |
| **==**    | Igual          |
| **!=**    | Diferente      |

### Símbolos Estruturais

| Símbolo   |       Uso      |
------------------------------
| **{ }**   | Bloco          |
| **( )**   | Expressões     |
| **;**     | Fim de comando |
| **=**     | Atribuição     |

---

## ✅ Exemplos Válidos

### Exemplo 1 — Atribuição
```
programa {
    inteiro x;
    x = 10;
}
```

### Exemplo 2 — Condicional
```
programa {
    inteiro x;
    x = 5;

    se (x > 0) {
        x = x - 1;
    } senao {
        x = 0;
    }
}
```

### Exemplo 3 — Laço
```
programa {
    inteiro x;
    x = 3;

    enquanto (x > 0) {
        x = x - 1;
    }
}
```

---

## ❌ Exemplos com Erros

**Variável não declarada**
```
programa {
    x = 10;
}
```

**Falta de ponto-e-vírgula**
```
programa {
    inteiro x
}
```

**Condição inválida**
```
programa {
    inteiro x;
    se (x) {
        x = 1;
    }
}
```

---

## ⚙️ Código Intermediário (TAC)

**Exemplo de entrada:**
```
x = a + b * c;
```

**Saída:**
```
t1 = b * c
x = a + t1
```

---

## 🧪 Testes

O projeto possui testes automatizados com **JUnit 5**, cobrindo:
- Parser
- Analisador Semântico
- Gerador de Código Intermediário

Para rodar os testes:
```
mvn test
```

---

## 🎓 Observações Acadêmicas

- O compilador não executa o código, apenas analisa e gera IR.
- Não há geração de Assembly ou Binário.
- Projeto voltado para estudo de Compiladores.

---

## 👨‍💻 Autores

* João Gabriel de Oliveira Deus
* Jefferson Pablo Nunes Santos
* Kauan Gutierrez Santos Estácio