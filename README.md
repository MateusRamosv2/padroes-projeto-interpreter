# Padrões de Projeto - Interpreter

---

## Estrutura do Projeto

- **Contexto (Context):** `Compra` → A classe que carrega o estado global e as variáveis que serão analisadas. Ela contém os dados reais da transação do cliente (se ele é VIP e qual o valor total da compra) que serão avaliados pelas regras.
- **Expressão Abstrata (Abstract Expression):** `InterpretadorPromocao` → A interface base que define o contrato unificado. O coração do padrão Interpreter é o método `interpretar(Compra)`, obrigando que cada nó da árvore saiba como se autoavaliar perante o contexto.
- **Expressões Terminais (Terminal Expressions):** `RegraClienteVip` e `RegraValorMaiorQue` → Representam as pontas (folhas) da nossa Árvore Sintática Abstrata (AST). Elas realizam comparações diretas contra o objeto de contexto e não dependem de outras expressões para retornar um resultado booleano.
- **Expressões Não-Terminais (Non-Terminal Expressions):** `OperacaoE` e `OperacaoOu` → Atuam como os galhos da árvore (operadores lógicos). Elas são responsáveis por agregar duas outras expressões (lado esquerdo e direito) e combinar os seus resultados.
- **Parser / Compilador:** `MotorDeRegras` → É a classe responsável por traduzir a linguagem humana (uma *Domain-Specific Language* - DSL). Ela varre a String fornecida pelo time de Marketing (ex: `"VIP E VALOR_MAIOR_QUE 500"`) e empilha dinamicamente os objetos, construindo a árvore de execução em tempo de execução.
- **Testes:** `MotorDeRegrasTest` → Utiliza a biblioteca JUnit para comprovar a robustez do compilador. Ele valida se as strings de texto puro são corretamente convertidas em objetos Java interligados, aplicando ou recusando os descontos de forma matemática e precisa.

---

## Diagrama de Classes

Abaixo está o diagrama de classes representando a estrutura da implementação. O foco arquitetural deste diagrama é demonstrar como o `MotorDeRegras` orquestra a criação das expressões, e como os operadores não-terminais (`OperacaoE`, `OperacaoOu`) fazem auto-referência à própria interface `InterpretadorPromocao` para permitir o aninhamento infinito de regras.

<img width="1199" height="410" alt="Diagrama - Interpreter" src="https://github.com/user-attachments/assets/f3623731-d2b2-4e92-bb91-24f1e8e338d3" />
