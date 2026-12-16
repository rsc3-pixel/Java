package modulo8;

/*
 * EXEMPLO 2 DO MÓDULO 8: Threads rodando de verdade
 *
 * Com threads, parte da saída MUDA a cada execução (quem decide a ordem é o
 * sistema operacional). Por isso cada bloco diz o que é GARANTIDO e o que
 * pode variar. Rode duas ou três vezes e compare.
 * Passo a passo, Passos 10, 11, 13 e 14; teoria, Passo 8.
 *
 * Como rodar (a partir da raiz do repositório):
 * 1. Para compilar: javac -encoding UTF-8 modulo8/Exemplo2.java
 * 2. Para rodar:    java modulo8.Exemplo2
 */

// ============================================================
// Jeito 1: herdar de Thread (a classe É o trabalhador)
// ============================================================
class Contadora extends Thread {
    private String nome;

    public Contadora(String nome) {
        this.nome = nome;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("  " + nome + ": " + i);
        }
    }
}

// ============================================================
// Jeito 2: implementar Runnable (a classe é só a ORDEM DE SERVIÇO)
// ============================================================
class Dorminhoca implements Runnable {
    private String nome;
    private int ms;

    public Dorminhoca(String nome, int ms) {
        this.nome = nome;
        this.ms = ms;
    }

    @Override
    public void run() {
        try {
            // sleep lança InterruptedException (CHECADA). Dentro do run()
            // não dá para pôr "throws": o run() de Runnable não declara nada,
            // e a sobrescrita não pode prometer mais (Passo a passo, Passo 8).
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            System.out.println("  " + nome + " foi interrompida");
            return;
        }
        System.out.println("  " + nome + " acordou depois de " + ms + " ms");
    }
}

// ============================================================
// Usado no bloco 4: um contador dividido entre threads
// ============================================================
class Contador {
    private int valor = 0;

    public void incrementaSemProtecao() {
        valor++;                       // ler, somar, gravar: 3 passos, não 1
    }

    public synchronized void incrementaProtegido() {
        valor++;                       // só uma thread por vez entra aqui
    }

    public int getValor() { return valor; }
}

public class Exemplo2 {

    public static void main(String[] args) throws InterruptedException {
        // O "throws InterruptedException" no main é a saída mais curta para
        // poder chamar join() e sleep() aqui sem try/catch. Dentro do run()
        // essa saída não existe (veja a classe Dorminhoca).

        // ========================================================
        // BLOCO 1: start() contra run()
        // ========================================================
        System.out.println("=== BLOCO 1 ===");
        System.out.println("  o main roda na thread: " + Thread.currentThread().getName());

        Runnable quemSouEu = () ->
            System.out.println("  este run() rodou na thread: " + Thread.currentThread().getName());

        Thread t = new Thread(quemSouEu, "Trabalhadora");
        t.run();      // ERRADO: nenhuma thread nova. Roda no próprio "main".
        t.start();    // CERTO: cria a thread "Trabalhadora", e ELA chama o run()
        t.join();     // espera terminar, para a saída não se misturar com o bloco 2
        // GARANTIDO: a linha do t.run() diz "main", e a do t.start() diz
        // "Trabalhadora". Mesmo objeto, mesmo run(): o que muda é QUEM executa.
        // (A lambda "() -> ..." é só um jeito curto de escrever um Runnable;
        // está no Módulo 5. Na prova, use uma classe com implements Runnable.)

        // ========================================================
        // BLOCO 2: duas threads ao mesmo tempo
        // ========================================================
        System.out.println("=== BLOCO 2 ===");
        Contadora a = new Contadora("A");
        Contadora b = new Contadora("B");
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("  (fim do bloco 2)");
        // GARANTIDO: A conta 1, 2, 3 em ordem; B também. E "(fim do bloco 2)"
        // vem por último, por causa dos join().
        // PODE VARIAR: como as linhas de A e B se intercalam. Rode de novo.

        // ========================================================
        // BLOCO 3: start() só pode ser chamado UMA vez
        // ========================================================
        System.out.println("=== BLOCO 3 ===");
        try {
            a.start();                 // "a" já rodou e terminou no bloco 2
        } catch (IllegalThreadStateException e) {
            // Não checada (é RuntimeException), mas dá para tratar se quiser.
            System.out.println("  segundo start(): " + e.getClass().getSimpleName());
        }

        // ========================================================
        // BLOCO 4: condição de corrida e synchronized
        // ========================================================
        System.out.println("=== BLOCO 4 ===");
        Contador semProtecao = new Contador();
        Thread s1 = new Thread(() -> { for (int i = 0; i < 100_000; i++) semProtecao.incrementaSemProtecao(); });
        Thread s2 = new Thread(() -> { for (int i = 0; i < 100_000; i++) semProtecao.incrementaSemProtecao(); });
        s1.start(); s2.start();
        s1.join();  s2.join();
        System.out.println("  sem synchronized: " + semProtecao.getValor() + " (deveria ser 200000)");

        Contador protegido = new Contador();
        Thread p1 = new Thread(() -> { for (int i = 0; i < 100_000; i++) protegido.incrementaProtegido(); });
        Thread p2 = new Thread(() -> { for (int i = 0; i < 100_000; i++) protegido.incrementaProtegido(); });
        p1.start(); p2.start();
        p1.join();  p2.join();
        System.out.println("  com synchronized: " + protegido.getValor());
        // PODE VARIAR: o primeiro número. Quase sempre sai MENOR que 200000,
        // porque incrementos se perdem quando duas threads leem o mesmo valor.
        // GARANTIDO: o segundo é sempre 200000.

        // ========================================================
        // BLOCO 5: paralelismo de verdade, medido no relógio
        // ========================================================
        System.out.println("=== BLOCO 5 ===");
        long inicio = System.currentTimeMillis();
        Thread d1 = new Thread(new Dorminhoca("Arquivo A", 300));
        Thread d2 = new Thread(new Dorminhoca("Arquivo B", 100));
        Thread d3 = new Thread(new Dorminhoca("Arquivo C", 200));
        d1.start(); d2.start(); d3.start();
        d1.join();  d2.join();  d3.join();
        long total = System.currentTimeMillis() - inicio;
        System.out.println("  tempo total: cerca de " + (total / 100 * 100) + " ms");
        // GARANTIDO: B acorda primeiro, depois C, depois A (100 < 200 < 300 ms).
        // E o tempo total fica perto de 300 ms, não de 600 (300 + 100 + 200):
        // as três dormiram AO MESMO TEMPO. Se fosse uma thread só, seria 600.
    }
}
