package modulo8;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/*
 * DESAFIO 2 DO MÓDULO 8: os exercícios de Threads do professor
 *
 * Objetivo:
 * Praticar os dois jeitos de criar thread (Runnable e extends Thread),
 * o sleep dentro de try/catch, o join no main e o synchronized num dado
 * compartilhado.
 *
 * Instruções:
 * Complete os locais marcados com "// TODO:" sem olhar os slides. Depois
 * descomente os blocos do main, um de cada vez. Rode duas ou três vezes:
 * a ordem muda, e isso é o comportamento CERTO.
 *
 * Como rodar (a partir da raiz do repositório):
 * 1. Para compilar: javac -encoding UTF-8 modulo8/Exercicio2.java
 * 2. Para rodar:    java modulo8.Exercicio2
 *
 * Saída esperada quando estiver correto (o que é GARANTIDO):
 * - Cada arquivo imprime 0%, 10%, ..., 100% EM ORDEM, mas os três se misturam.
 * - "Todos os downloads foram concluídos!" aparece DEPOIS dos três "concluído".
 * - Cada dragão anuncia 50, 100, ..., 500 metros e depois cruza a linha.
 * - "A corrida terminou!" vem depois dos três, seguido do pódio com os três
 *   nomes NA ORDEM EM QUE CHEGARAM (muda a cada execução).
 */

// ============================================================
// EXERCÍCIO 1: Simulador de downloads (jeito 2: Runnable)
// ============================================================
class SimuladorDownload implements Runnable {
    private String nomeArquivo;
    private Random random = new Random();

    public SimuladorDownload(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    @Override
    public void run() {
        // TODO: 1. Um for de 0 a 100, de 10 em 10. A cada volta:
        //          - imprima nomeArquivo + ": " + progresso + "%"
        //          - durma um tempo aleatório entre 100 e 500 ms.
        //            random.nextInt(n) sorteia de 0 a n-1. Que conta dá 100 a 500?
        //          O sleep lança InterruptedException (checada). Aqui dentro do
        //          run() você NÃO pode usar throws. Por quê? (Passo a passo, Passo 13)
        //          No catch, imprima nomeArquivo + ": Download interrompido."
        //          e saia do método com return.

        // TODO: 2. Depois do for, imprima nomeArquivo + ": Download concluído!"
    }
}

// ============================================================
// EXERCÍCIO 2: Corrida dos Dragões (jeito 1: extends Thread)
// ============================================================
class Dragao extends Thread {
    private String nome;
    private Random random = new Random();

    // static: UMA lista só para todos os dragões. É isso que a torna
    // compartilhada entre as threads, e é por isso que precisa de proteção.
    private static List<String> podio = new ArrayList<>();

    public Dragao(String nome) {
        this.nome = nome;
    }

    @Override
    public void run() {
        // TODO: 3. Um for de 0 a 500 metros, de 50 em 50 (metros < 500). A cada passo:
        //          - imprima nome + " correu " + (metros + 50) + " metros..."
        //          - durma entre 100 e 800 ms (de novo: qual conta com nextInt?)
        //          - trate a InterruptedException

        // TODO: 4. Depois do for, imprima nome + " cruzou a linha de chegada!"

        // TODO: 5. Adicione o nome ao podio DENTRO de um bloco synchronized.
        //          Use Dragao.class como "chave" (o objeto que todas as threads
        //          compartilham). Pense: se dois dragões chegassem juntos e o
        //          add não estivesse protegido, o que poderia dar errado?
    }

    public static List<String> getPodio() {
        return podio;
    }
}

public class Exercicio2 {

    public static void main(String[] args) {

        // ---- EXERCÍCIO 1: descomente quando terminar os TODOs 1 e 2 ----
        /*
        Thread t1 = new Thread(new SimuladorDownload("Arquivo A"));
        Thread t2 = new Thread(new SimuladorDownload("Arquivo B"));
        Thread t3 = new Thread(new SimuladorDownload("Arquivo C"));
        */

        // TODO: 6. Inicie as três threads. Cuidado: start(), não run()!
        //          O que aconteceria com run()? (Passo a passo, Passo 10)

        // TODO: 7. Espere as três terminarem com join(), dentro de try/catch
        //          (join também lança InterruptedException).
        //          No catch: "Erro ao aguardar o fim das threads."

        // TODO: 8. Imprima "Todos os downloads foram concluídos!"
        //          Teste: comente os join() e rode. Onde essa frase aparece agora? Por quê?

        // ---- EXERCÍCIO 2: escreva a corrida aqui ----
        System.out.println();
        System.out.println("Corrida dos Dragões começou!");

        // TODO: 9. Crie os três dragões: "Dragão Vermelho", "Dragão Azul" e
        //          "Dragão Verde". Repare: aqui NÃO precisa de new Thread(...).
        //          Por quê? O que muda em relação ao exercício 1?

        // TODO: 10. Inicie os três, espere os três com join() (com try/catch),
        //           e no fim imprima:
        //           "A corrida terminou!"
        //           "Pódio: " + Dragao.getPodio()
    }
}
