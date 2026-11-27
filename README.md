# Gerenciamento de Memória e Recursividade em Java

Trabalho de **Estruturas de Dados 2** da **Unipê**, disciplina do **Prof. Edkallenn (Ed)**.

**Integrantes:** Luan Silveira e Rafael Tavares

**Vídeo de apresentação:** _(https://youtu.be/y3hgFCFFeX0?is=7uPvmBPhu0u_EGFz)_

---

## Sobre o projeto

Este repositório traz o código usado no vídeo para mostrar, na prática, como a memória de um programa Java é organizada e o que acontece com ela durante uma recursão.

O exemplo conta quantas caixas existem quando elas estão guardadas uma dentro da outra:

```
Caixa Grande → Caixa Média → Caixa Pequena → null
```

## Conceitos demonstrados

| Conceito | Onde aparece no código |
|---|---|
| **Heap** – área dinâmica onde ficam os objetos criados com `new` | `new Caixa(...)` no `main` |
| **Stack** – pilha de execução (LIFO), com um *stack frame* por chamada de método | cada chamada de `contarCaixas` |
| **Valor direto vs. referência** – `int` guarda o número no frame; `Caixa` guarda só o endereço do objeto no Heap | parâmetros `nivel` e `atual` |
| **Caso base** – condição de parada da recursão | `if (atual == null) return 0;` |
| **Passo recursivo** – a função chama a si mesma com um problema menor | `contarCaixas(atual.interna, nivel + 1)` |
| **Estouro de pilha** – recursão sem caso base | `estourarPilha(...)` → `StackOverflowError` |

## Como o algoritmo funciona

**Ida (empilhamento):** cada chamada entra em uma caixa e empilha um novo frame na Call Stack.

```
contarCaixas(Grande, 1)
contarCaixas(Média, 2)
contarCaixas(Pequena, 3)
contarCaixas(null, 4)   ← caso base: retorna 0
```

**Volta (desempilhamento):** cada frame recebe o resultado da chamada de cima, soma 1 e é removido da pilha.

```
0  →  1 + 0 = 1  →  1 + 1 = 2  →  1 + 2 = 3
```

## Como executar

### Pelo terminal

Requer o JDK 8 ou superior.

```bash
javac -encoding UTF-8 MemoriaERecursividade.java
java MemoriaERecursividade
```

### Pelo IntelliJ IDEA

1. Crie um projeto Java e coloque o arquivo `MemoriaERecursividade.java` na pasta `src`.
2. Clique na seta verde ao lado do método `main` e escolha **Run**.

### Saída esperada

```
Empilhando -> Caixa Grande | Nível na Stack: 1
Empilhando -> Caixa Média | Nível na Stack: 2
Empilhando -> Caixa Pequena | Nível na Stack: 3
Desempilhando <- Caixa Pequena
Desempilhando <- Caixa Média
Desempilhando <- Caixa Grande
Total de caixas contadas: 3
```

Repare que as mensagens de "Desempilhando" só aparecem depois que a última chamada chega ao caso base, ou seja, na volta da pilha.

## Inspecionando a memória com o Debugger

1. Clique na margem esquerda da linha `return 0;` (dentro do `if (atual == null)`) para criar um **breakpoint**.
2. Execute em modo **Debug** (ícone do inseto ao lado do `main`).
3. Quando o programa parar, veja o painel **Frames**: ali está a Call Stack real da JVM, com as 4 chamadas de `contarCaixas` empilhadas sobre o `main`.
4. No frame do topo, `atual` vale `null` e `nivel` vale `4`, porque é a chamada do caso base.
5. Clique no **segundo frame** da lista (a chamada da Caixa Pequena). No painel **Variables** aparecem:
   - `nivel = 3`: valor primitivo guardado direto no frame;
   - `atual = {MemoriaERecursividade$Caixa@...}`: referência que aponta para o objeto no Heap.

## Caso de borda: StackOverflowError

No final do `main`, descomente a linha:

```java
estourarPilha(1);
```

Esse método chama a si mesmo sem nenhum caso base. Milhares de frames são empilhados até esgotar o limite da Stack, e a JVM lança:

```
Exception in thread "main" java.lang.StackOverflowError
	at MemoriaERecursividade.estourarPilha(MemoriaERecursividade.java:34)
	at MemoriaERecursividade.estourarPilha(MemoriaERecursividade.java:34)
	...
```

## Resumo

- **Stack:** rápida, organizada em LIFO, guarda frames, valores primitivos e referências.
- **Heap:** guarda os objetos criados com `new`; o Garbage Collector libera os que ninguém mais referencia.
- **Recursão:** cada chamada custa um frame na Stack, por isso o caso base é indispensável para evitar o estouro de pilha.

## Estrutura do repositório

```
├── MemoriaERecursividade.java   # código comentado
└── README.md                    # este arquivo
```
