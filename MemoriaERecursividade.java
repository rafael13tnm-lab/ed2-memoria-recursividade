public class MemoriaERecursividade {

    // Classe simples para representar objetos alocados dinamicamente no HEAP
    static class Caixa {
        String nome;
        Caixa interna; // Referência para outra Caixa no Heap

        Caixa(String nome, Caixa interna) {
            this.nome = nome;
            this.interna = interna;
        }
    }

    // Método recursivo: cada chamada cria um novo STACK FRAME na Call Stack
    public static int contarCaixas(Caixa atual, int nivel) {
        // CASO BASE: condição de parada obrigatória para evitar loop infinito
        if (atual == null) {
            return 0; // Coloque o BREAKPOINT aqui para inspecionar a pilha cheia!
        }

        // 'nivel' (int) guarda o valor direto na Stack;
        // 'atual' guarda apenas o endereço de referência que aponta para o Heap.
        System.out.println("Empilhando -> " + atual.nome + " | Nível na Stack: " + nivel);

        // PASSO RECURSIVO: chama a si mesmo reduzindo o problema até o caso base
        int totalInterno = contarCaixas(atual.interna, nivel + 1);

        System.out.println("Desempilhando <- " + atual.nome);
        return 1 + totalInterno;
    }

    // Método auxiliar sem caso base para demonstrar o estouro da Stack (caso de borda)
    public static void estourarPilha(int chamadas) {
        estourarPilha(chamadas + 1); // Sem condição de parada -> StackOverflowError
    }

    public static void main(String[] args) {
        // 'new' aloca os objetos no HEAP; as variáveis c1, c2, c3 são referências na STACK
        Caixa c3 = new Caixa("Caixa Pequena", null);
        Caixa c2 = new Caixa("Caixa Média", c3);
        Caixa c1 = new Caixa("Caixa Grande", c2);

        int total = contarCaixas(c1, 1);
        System.out.println("Total de caixas contadas: " + total);

        // Descomente a linha abaixo na demonstração final para forçar o erro de memória:
        // estourarPilha(1);
    }
}
