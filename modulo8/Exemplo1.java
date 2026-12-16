package modulo8;

import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;

/*
 * EXEMPLO 1 DO MÓDULO 8: Exceções, "o que será impresso?"
 *
 * Cada bloco é uma questão de prever a saída. Antes de executar, PEGUE UM
 * PAPEL e escreva o que você acha que cada bloco imprime. Depois rode e
 * compare. As explicações estão nos comentários e no Passo a passo (Passos 1 a 9) e na teoria (Passos 1 a 7).
 *
 * Como rodar (a partir da raiz do repositório):
 * 1. Para compilar: javac -encoding UTF-8 modulo8/Exemplo1.java
 * 2. Para rodar:    java modulo8.Exemplo1
 */

// ============================================================
// Uma exceção própria, no molde do professor (teoria, Passo 4)
// ============================================================
class DivisaoPorZeroException extends Exception {     // extends Exception → CHECADA

    public DivisaoPorZeroException() {
        super("Tentativa de divisão por zero.");       // mensagem padrão
    }

    public DivisaoPorZeroException(String mensagem) {
        super(mensagem);                               // mensagem de quem lançou
    }
}

// ============================================================
// O Cliente dos slides: validação no setter (teoria, Passo 6)
// ============================================================
class Cliente {
    private int codigo;
    private String nome;

    public Cliente(int codigo, String nome) {
        setCodigo(codigo);   // o construtor reaproveita a validação dos setters
        setNome(nome);
    }

    public void setCodigo(int codigo) {
        if (codigo <= 0)
            throw new IllegalArgumentException("Código inválido: " + codigo);
        this.codigo = codigo;
    }

    public void setNome(String nome) {
        // null PRIMEIRO: se nome for null, o || nem avalia o equals
        if (nome == null || nome.equals(""))
            throw new IllegalArgumentException("Nome inválido: " + nome);
        this.nome = nome;
    }

    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
}

// ============================================================
// Sobrescrita e throws (Passo a passo, Passo 8)
// ============================================================
class BaseClass {
    public void metodo() throws IOException {
        throw new IOException("lançada pela BaseClass");
    }
}

class CompilaDois extends BaseClass {
    @Override
    public void metodo() {                    // promete MENOS: nenhuma exceção. Compila.
        System.out.println("  CompilaDois: não lanço nada");
    }
}

class CompilaTres extends BaseClass {
    @Override
    public void metodo() throws EOFException { // EOFException é FILHA de IOException. Compila.
        throw new EOFException("lançada pela CompilaTres");
    }
}

/*
 * Estas duas NÃO compilam. Descomente uma de cada vez para ver o erro:
 *
 * class NaoCompilaDois extends BaseClass {
 *     @Override
 *     public void metodo() throws Exception { }  // Exception é MAIS GENÉRICA que IOException
 * }
 *
 * class NaoCompilaUm extends BaseClass {
 *     @Override
 *     public void metodo() throws IOException, IllegalAccessException { }  // checada NOVA
 * }
 */

public class Exemplo1 {

    // Usado no bloco 3: o finally roda mesmo com return
    static String testaFinally() {
        try {
            System.out.println("  no try, prestes a dar return");
            return "valor do try";
        } finally {
            System.out.println("  no finally (rodou ANTES de o método devolver)");
        }
    }

    // Usados no bloco 4: a exceção sobe pela pilha de chamadas
    static void nivel2() {
        System.out.println("  nivel2: começou");
        int[] v = new int[3];
        v[3] = 1;                                     // ArrayIndexOutOfBounds aqui
        System.out.println("  nivel2: terminou");     // NUNCA roda
    }

    static void nivel1() {
        try {
            System.out.println("  nivel1: chamando nivel2");
            nivel2();
            System.out.println("  nivel1: depois de nivel2");   // NUNCA roda
        } finally {
            // nivel1 não tem catch: não trata nada. Mas o finally roda
            // mesmo assim, e a exceção continua subindo para o main.
            System.out.println("  nivel1: finally");
        }
    }

    // Usado no bloco 5: lança a exceção própria (checada, então precisa do throws)
    static int divisaoInteira(int numerador, int denominador) throws DivisaoPorZeroException {
        if (denominador == 0)
            throw new DivisaoPorZeroException("Divisão por zero!");
        return numerador / denominador;
    }

    public static void main(String[] args) {

        // ========================================================
        // BLOCO 1: o resto do try é abandonado; só UM catch roda
        // ========================================================
        System.out.println("=== BLOCO 1 ===");
        try {
            System.out.println("  A");
            int zero = 0;
            int x = 10 / zero;                 // ArithmeticException: o try PARA aqui
            System.out.println("  B " + x);    // nunca roda
        } catch (ArithmeticException e) {
            System.out.println("  C");         // o primeiro catch que serve
        } catch (RuntimeException e) {
            System.out.println("  D");         // também serviria, mas só UM roda
        } finally {
            System.out.println("  E");         // roda sempre
        }
        System.out.println("  F");             // tratou, então o programa segue
        // Saída: A, C, E, F

        // ========================================================
        // BLOCO 2: o catch pega a classe E AS FILHAS dela
        // ========================================================
        System.out.println("=== BLOCO 2 ===");
        try {
            throw new FileNotFoundException("arquivo.txt sumiu");
        } catch (IOException e) {
            // FileNotFoundException É UMA IOException (herança), então cai aqui.
            // "+ e" usa o toString(): nome da classe + mensagem.
            System.out.println("  peguei como IOException: " + e);
            System.out.println("  só a mensagem: " + e.getMessage());
        }
        // Se a ordem fosse catch (Exception) e DEPOIS catch (IOException),
        // o código NÃO COMPILARIA: o segundo catch seria inalcançável.

        // ========================================================
        // BLOCO 3: o finally roda até quando o try tem return
        // ========================================================
        System.out.println("=== BLOCO 3 ===");
        String r = testaFinally();
        System.out.println("  o método devolveu: " + r);

        // ========================================================
        // BLOCO 4: a exceção sobe até alguém tratar
        // ========================================================
        System.out.println("=== BLOCO 4 ===");
        try {
            nivel1();
            System.out.println("  main: depois de nivel1");   // nunca roda
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("  main: tratei " + e.getClass().getSimpleName());
        }
        // Ordem: nivel1 chamando, nivel2 começou, nivel1 finally, main tratei

        // ========================================================
        // BLOCO 5: exceção própria e checada
        // ========================================================
        System.out.println("=== BLOCO 5 ===");
        // divisaoInteira(10, 0);   ← sozinho NÃO COMPILA: exceção checada sem try/catch
        try {
            System.out.println("  10 / 2 = " + divisaoInteira(10, 2));
            System.out.println("  10 / 0 = " + divisaoInteira(10, 0));
            System.out.println("  esta linha nunca roda");
        } catch (DivisaoPorZeroException e) {
            System.out.println("  getMessage(): " + e.getMessage());
            System.out.println("  toString():   " + e);
        }
        // Repare: "10 / 0 = " NÃO aparece. A concatenação só é impressa
        // depois que o divisaoInteira devolve, e ele lançou antes disso.
        // E o construtor sem argumento usa a mensagem padrão:
        System.out.println("  padrão: " + new DivisaoPorZeroException().getMessage());

        // ========================================================
        // BLOCO 6: validação com IllegalArgumentException
        // ========================================================
        System.out.println("=== BLOCO 6 ===");
        Cliente ok = new Cliente(1, "Ana");
        System.out.println("  criado: " + ok.getCodigo() + " " + ok.getNome());

        try {
            new Cliente(-5, "Bia");
        } catch (IllegalArgumentException e) {
            System.out.println("  " + e.getMessage());
        }
        try {
            new Cliente(2, null);        // o teste de null vem antes do equals
        } catch (IllegalArgumentException e) {
            System.out.println("  " + e.getMessage());
        }
        try {
            ok.setNome("");              // o setter valida também DEPOIS de criado
        } catch (IllegalArgumentException e) {
            System.out.println("  " + e.getMessage());
        }
        System.out.println("  o nome continua: " + ok.getNome());   // o valor inválido não entrou

        // ========================================================
        // BLOCO 7: sobrescrita e polimorfismo com throws
        // ========================================================
        System.out.println("=== BLOCO 7 ===");
        BaseClass[] objetos = { new BaseClass(), new CompilaDois(), new CompilaTres() };
        for (BaseClass b : objetos) {
            // A variável é do tipo BaseClass, então o compilador exige
            // tratar IOException, seja qual for o objeto real.
            try {
                b.metodo();
            } catch (IOException e) {
                System.out.println("  " + e.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
        // O catch (IOException) cobre também a EOFException da CompilaTres.
        // É exatamente por isso que o filho não pode lançar algo FORA dessa
        // família: escaparia deste catch sem ninguém esperar.
    }
}
