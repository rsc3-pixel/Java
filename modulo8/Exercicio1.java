package modulo8;

/*
 * DESAFIO 1 DO MÓDULO 8: a Pilha dos exercícios de exceções + o Produto da 4ª lista
 *
 * Objetivo:
 * Escrever com as próprias mãos o que o professor mais repetiu: exceção
 * própria (checada), throw dentro do método, throws na assinatura, try/catch
 * em quem chama, e validação com IllegalArgumentException.
 *
 * Instruções:
 * Complete os locais marcados com "// TODO:". Faça SEM abrir o PDF de
 * exercícios do professor; só consulte se travar de verdade. Depois
 * descomente os blocos do main, um de cada vez.
 * Dica de prova: tente escrever a classe Pilha à mão no papel ANTES de digitar.
 *
 * Como rodar (a partir da raiz do repositório):
 * 1. Para compilar: javac -encoding UTF-8 modulo8/Exercicio1.java
 * 2. Para rodar:    java modulo8.Exercicio1
 *
 * Saída esperada quando estiver correto:
 *   Pilha está vazia? true
 *   Pilha está vazia? false
 *   Conteúdo: primeiro, segundo, terceiro
 *   Retirado: terceiro
 *   Retirado: segundo
 *   Conteúdo: primeiro
 *   Erro: Pilha cheia.
 *   Erro: Pilha vazia.
 *   Erro: Tamanho da pilha inválido: 0
 *   Produto criado: 1 - Mouse - 50.0
 *   Erro: Preço inválido: -10.0
 *   Erro: Nome inválido: null
 */

// ============================================================
// PARTE 1: as duas exceções da pilha
// ============================================================

/*
 * TODO: 1. Crie a classe PilhaCheiaException, CHECADA (pense: herda de quê?).
 *          Dois construtores, como o professor ensina:
 *          - sem argumentos, com a mensagem padrão "Pilha cheia."
 *          - recebendo uma String mensagem
 *          Os dois repassam a mensagem com super(...).
 */

/*
 * TODO: 2. Crie a classe PilhaVaziaException, igual à anterior,
 *          com a mensagem padrão "Pilha vazia."
 */

// ============================================================
// PARTE 2: a pilha
// ============================================================
// Analogia: uma pilha de pratos. Você só põe em cima e só tira de cima.
// O último que entrou é o primeiro que sai (LIFO: Last In, First Out).
class Pilha {
    private Object[] conteudo;   // os pratos
    private int indice;          // quantos pratos tem (e a posição do próximo livre)

    public Pilha(int tamanho) {
        // TODO: 3. Se tamanho <= 0, lance IllegalArgumentException com a mensagem
        //          "Tamanho da pilha inválido: " + tamanho
        //          Pense: por que aqui é IllegalArgumentException (não checada)
        //          e não uma exceção própria checada? (teoria, seção 8)

        conteudo = new Object[tamanho];
        indice = 0;
    }

    /*
     * TODO: 4. public void acrescenta(Object o) throws PilhaCheiaException
     *          Se ainda cabe (indice < conteudo.length): guarda o objeto na
     *          posição indice e incrementa o indice.
     *          Senão: lança PilhaCheiaException (use o construtor sem argumento).
     */

    /*
     * TODO: 5. public Object retira() throws PilhaVaziaException
     *          Se a pilha estiver vazia, lança PilhaVaziaException.
     *          Senão: decrementa o indice e devolve conteudo[indice].
     *
     *          Atenção: a solução do professor decrementa ANTES de testar e
     *          depois "conserta" o indice no else. Funciona, mas tem um erro de
     *          digitação no PDF ("índice = 0", com acento, não compila).
     *          Testar primeiro e decrementar depois é mais simples e não
     *          deixa o objeto num estado errado nem por um instante.
     *
     *          Bônus: antes de devolver, faça conteudo[indice] = null, para
     *          a pilha não segurar a referência de um objeto que já saiu.
     */

    /*
     * TODO: 6. public boolean estaVazia()
     *          O professor escreveu com if/return true/return false.
     *          Dá para fazer em UMA linha: return ... ;
     */

    /*
     * TODO: 7. public String elementos()
     *          Devolve os elementos separados por ", " (sem vírgula no fim):
     *          "primeiro, segundo, terceiro". Pilha vazia devolve "".
     *          Percorra só até indice, não até conteudo.length. Por quê?
     */
}

// ============================================================
// PARTE 3: o Produto da 4ª lista (questão 6)
// ============================================================
class Produto {
    private int codigo;
    private String nome;
    private double preco;

    public Produto(int codigo, String nome, double preco) {
        // TODO: 8. Chame os três setters aqui, em vez de atribuir direto.
        //          Por quê? (teoria, seção 9)
    }

    /*
     * TODO: 9. Os três setters, cada um validando e lançando
     *          IllegalArgumentException:
     *          - setCodigo: inválido se <= 0   → "Código inválido: " + codigo
     *          - setNome:   inválido se null ou "" → "Nome inválido: " + nome
     *                       (qual teste vem PRIMEIRO, e por quê?)
     *          - setPreco:  inválido se < 0    → "Preço inválido: " + preco
     */

    /*
     * TODO: 10. Os três getters.
     */
}

public class Exercicio1 {
    public static void main(String[] args) {

        // ---- Descomente quando terminar os TODOs 1 a 7 ----
        /*
        Pilha p = new Pilha(3);
        System.out.println("Pilha está vazia? " + p.estaVazia());

        try {
            p.acrescenta("primeiro");
            p.acrescenta("segundo");
            p.acrescenta("terceiro");
            System.out.println("Pilha está vazia? " + p.estaVazia());
            System.out.println("Conteúdo: " + p.elementos());
            System.out.println("Retirado: " + p.retira());
            System.out.println("Retirado: " + p.retira());
            System.out.println("Conteúdo: " + p.elementos());
        } catch (PilhaCheiaException | PilhaVaziaException e) {
            // O "|" captura qualquer uma das duas no mesmo catch (multi-catch).
            // Diferente do professor, NÃO deixe o catch vazio: um catch vazio
            // esconde o erro, e você nunca fica sabendo que algo falhou.
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        // Forçando os erros de propósito:
        Pilha cheia = new Pilha(1);
        try {
            cheia.acrescenta("A");
            cheia.acrescenta("B");          // não cabe
        } catch (PilhaCheiaException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            new Pilha(1).retira();          // pilha nova, vazia
        } catch (PilhaVaziaException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            new Pilha(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        */

        // ---- Descomente quando terminar os TODOs 8 a 10 ----
        /*
        Produto mouse = new Produto(1, "Mouse", 50.0);
        System.out.println("Produto criado: " + mouse.getCodigo() + " - "
                + mouse.getNome() + " - " + mouse.getPreco());

        try {
            new Produto(2, "Teclado", -10.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            mouse.setNome(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        */
    }
}
