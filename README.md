# Estudos de Java — do básico ao intermediário

Repositório com os exercícios e exemplos que fiz enquanto aprendia Java.
Os pacotes estão organizados **por tema**, na ordem sugerida de estudo abaixo.
Cada pacote tem classes com `main` que podem ser executadas diretamente.

## Como rodar

- **JDK:** 17 (o projeto usa Amazon Corretto 17).
- **IntelliJ IDEA:** abra a pasta do projeto, marque `src` como *Sources Root*
  (já vem configurado no `.iml`) e clique no ▶ ao lado de qualquer método `main`.
- **Terminal:**
  ```bash
  javac -d out $(find src -name "*.java")
  java -cp out fundamentos.Tabuada
  ```

## Trilha de estudo

| # | Pacote | O que tem lá |
|---|--------|--------------|
| 1 | `fundamentos` | Entrada com `Scanner`, `if/else`, `while`, `for`, métodos estáticos, tipos primitivos (tabuada, adivinhação, notas, login) |
| 2 | `vetoresematrizes` | Vetores (`int[]`, `double[]`), vetores de objetos, matrizes (`int[][]`), médias |
| 3 | `poo.classes` | Primeiras classes: atributos, construtores, `this`, membros `static` |
| 4 | `poo.exercicios` | Desafios de POO: retângulo, funcionário, conversor de moeda, reserva de quartos, listas de objetos |
| 5 | `poo.encapsulamento` | `private`, getters e setters |
| 6 | `poo.composicao` | Composição entre objetos (`desafio`: cliente/compra/itens; `compras`: sistema de pedidos) |
| 7 | `poo.enums` | `enum` e composição com enums (`exemplo`: status de pedido; `desafio`: trabalhador e contratos) |
| 8 | `poo.heranca` | `extends`, `super`, sobrescrita, upcasting/downcasting |
| 9 | `poo.abstracao` | Classes e métodos abstratos (formas geométricas, cálculo de imposto de contribuintes) |
| 10 | `poo.interfaces` | Interfaces e injeção de dependência (periféricos, aluguel de carros, parcelamento de contratos) |
| 11 | `poo.classesinternas` | Classes internas e `Externa.this` |
| 12 | `excecoes` | `try/catch`, stack trace, exceções personalizadas; `tresfases` mostra a evolução muito ruim → ruim → boa |
| 13 | `arquivos` | `File`, `FileReader`, `BufferedReader`/`BufferedWriter`, try-with-resources, manipulação de pastas |
| 14 | `dataehora` | `LocalDate`, `LocalDateTime`, `Instant`, `DateTimeFormatter` |
| 15 | `colecoes` | `equals`/`hashCode`, `Set`, `Map` (com exercício de urna de votação) |
| 16 | `generics` | Classes genéricas (`BolsaNinja<T>`) |
| 17 | `lambda` | Expressões lambda, `Comparator`, `Predicate`, `Consumer`, `Function` |
| 18 | `threads` | `Thread`, `Runnable`, threads daemon, multithreading |
| 19 | `redes` | Sockets: `bind` e `accept` |
| 20 | `exercicios` | Listas de exercícios de fixação: `nivel1` (primos, strings, arrays, exceções, Swing) e `nivel2` (plano cartesiano, números complexos) |

## Convenções

- Pacotes em **minúsculo** (padrão Java).
- Classes com `main` geralmente se chamam `Program`, `Main` ou `<Algo>Teste`.
- Os códigos foram mantidos como escrevi durante o aprendizado, então podem ter
  bugs. Achar e corrigir esses bugs também é um bom exercício.
