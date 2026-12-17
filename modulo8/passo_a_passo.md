# Módulo 8: Passo a Passo (comece por aqui)

Comece por este arquivo. Ele ensina o núcleo da matéria **um pedaço de cada vez**, sempre do mesmo jeito (a [teoria](../modulo8/teoria.md) completa com o que fica de fora daqui):

1. **Uma ideia só**, explicada em poucas linhas.
2. **Um código pequeno com as linhas numeradas.**
3. **O "dedo":** uma tabela que mostra, linha por linha, por onde o Java passa e quanto vale cada variável.
4. **A regra numa frase**, para você levar para a prova.
5. **Sua vez:** uma variação para você resolver **no papel**. A resposta fica fechada logo abaixo, no botão "Ver resposta". **Tente antes de abrir.**

> [!IMPORTANT]
> Não pule passos. Cada um usa o anterior. Se errar um "sua vez", releia o passo antes de seguir. Errar aqui é barato.

**O truque do dedo:** imagine que o Java lê o código com o dedo, de cima para baixo, uma linha por vez. Toda questão de "o que imprime?" e de "quanto vale X?" se resolve andando com o dedo e anotando o valor das variáveis numa tabela. Faça isso no papel na prova.

---

## Passo 1: `try` e `catch` (o plano A e o plano B)

**A ideia:** o `try` é o **plano A**. O `catch` é o **plano B**, que só entra em ação se o plano A der erro. Quando uma linha do `try` dá erro, **as linhas de baixo do `try` são puladas** e o dedo vai direto para o `catch`.

```java
1   int x = 0;
2   try {
3       x = x + 1;
4       int r = 10 / 0;          // ERRO: não existe divisão por zero
5       x = x + 10;
6   } catch (ArithmeticException e) {
7       x = x + 100;
8   }
9   System.out.println(x);
```

| Linha | O que acontece | `x` |
| :--- | :--- | :--- |
| 1 | `x` começa com 0 | 0 |
| 3 | soma 1 | **1** |
| 4 | **ERRO!** O `try` para aqui | 1 |
| 5 | **PULADA** (vem depois do erro, dentro do `try`) | 1 |
| 7 | o dedo pula para o `catch` (plano B), soma 100 | **101** |
| 9 | imprime | **101** |

**Regra:** deu erro no `try` → o resto do `try` é pulado → roda o `catch`. Não deu erro → o `catch` é pulado inteiro.

### Sua vez
Mesmo código, mas **sem a linha 4** (sem erro nenhum). O que imprime?

> [!TIP]
> **Resposta (só leia depois de tentar): 11.**
> O dedo passa pelas linhas 1, 3 (`x` = 1) e 5 (`x` = 11). Como não houve erro, o `catch` é **pulado inteiro** e a linha 7 não roda. Imprime 11.

---

## Passo 2: `finally` (roda sempre)

**A ideia:** o `finally` é o bloco do "aconteça o que acontecer". Ele roda **com erro ou sem erro**. Analogia: é apagar a luz ao sair do escritório. Se o dia foi bom ou ruim, você apaga a luz do mesmo jeito.

```java
1   int x = 0;
2   try {
3       x = x + 1;
4       int r = 10 / 0;          // ERRO
5       x = x + 10;
6   } catch (ArithmeticException e) {
7       x = x + 100;
8   } finally {
9       x = x + 1000;
10  }
11  System.out.println(x);
```

| Linha | O que acontece | `x` |
| :--- | :--- | :--- |
| 3 | soma 1 | 1 |
| 4 | **ERRO** | 1 |
| 5 | **PULADA** | 1 |
| 7 | `catch` soma 100 | 101 |
| 9 | `finally` soma 1000 (roda sempre) | **1101** |
| 11 | imprime | **1101** |

**Regra:** o `finally` roda **sempre**: com erro, sem erro, e até quando tem `return` dentro do `try`. As únicas exceções são `System.exit()` e o computador desligar.

### Sua vez
Mesmo código, **sem a linha 4**. O que imprime?

> [!TIP]
> **Resposta: 1011.**
> Linha 3 (`x` = 1), linha 5 (`x` = 11), o `catch` é **pulado** (não houve erro), e o `finally` roda **mesmo assim** (`x` = 1011).

---

## Passo 3: quando o `catch` não serve (o erro sobe)

**A ideia:** o `catch` tem um **tipo** entre parênteses. Ele só pega **aquele tipo de erro**. Se o erro for de outro tipo, o `catch` não pega, e o erro **sobe** para quem chamou o método, como um alarme que sobe de andar em andar procurando quem resolva. No caminho, o `finally` roda do mesmo jeito.

```java
1   static int x = 0;
2
3   static void metodo() {
4       try {
5           x = x + 1;
6           String s = null;
7           s.length();               // ERRO: NullPointerException (s é null)
8           x = x + 10;
9       } catch (ArithmeticException e) {   // este catch é de OUTRO tipo
10          x = x + 100;
11      } finally {
12          x = x + 1000;
13      }
14      x = x + 5;
15  }
16
17  public static void main(String[] args) {
18      try {
19          metodo();
20      } catch (NullPointerException e) {    // este É do tipo certo
21          x = x + 20000;
22      }
23      System.out.println(x);
24  }
```

| Linha | O que acontece | `x` |
| :--- | :--- | :--- |
| 19 | o `main` chama `metodo()` | 0 |
| 5 | soma 1 | 1 |
| 7 | **ERRO** do tipo `NullPointerException` | 1 |
| 8 | **PULADA** | 1 |
| 9 | o `catch` é de `ArithmeticException`: **não serve**, não roda | 1 |
| 12 | o `finally` roda **mesmo assim** | 1001 |
| 14 | **PULADA!** O erro não foi resolvido, então o método é **abandonado** | 1001 |
| 20 | o erro **subiu** para o `main`, e este `catch` serve | |
| 21 | soma 20000 | **21001** |
| 23 | imprime | **21001** |

**Regra:** se nenhum `catch` serve, o `finally` roda, o **resto do método é abandonado** e o erro sobe para quem chamou. Se ninguém pegar até o `main`, o programa morre.

### Sua vez
No `metodo()`, troque a linha 9 por `catch (RuntimeException e) {`. Dica: `NullPointerException` **é uma** `RuntimeException` (é filha dela). O que imprime?

> [!TIP]
> **Resposta: 1106.**
> Agora o `catch` do `metodo()` **serve** (a filha é pega pelo `catch` da mãe). Linha 5 (`x` = 1), erro na 7, `catch` soma 100 (`x` = 101), `finally` soma 1000 (`x` = 1101), e como o erro foi **resolvido**, a linha 14 **roda** (`x` = 1106). O erro não sobe, então o `catch` do `main` **não roda**.

---

## Passo 4: vários `catch` (só um roda)

**A ideia:** pode haver vários `catch`, um embaixo do outro. O dedo testa **de cima para baixo** e entra **só no primeiro que servir**. Os outros são ignorados. Analogia: uma fila de seguranças, cada um treinado para um problema; o primeiro que souber resolver resolve, e os de trás nem ficam sabendo.

```java
1   try {
2       int[] v = new int[2];          // posições válidas: 0 e 1
3       v[5] = 1;                      // ERRO: ArrayIndexOutOfBoundsException
4   } catch (ArithmeticException e) {
5       System.out.println("A");
6   } catch (ArrayIndexOutOfBoundsException e) {
7       System.out.println("B");
8   } catch (Exception e) {
9       System.out.println("C");
10  }
```

| Teste | Serve? |
| :--- | :--- |
| `catch (ArithmeticException)`, linha 4 | Não, o erro é de outro tipo |
| `catch (ArrayIndexOutOfBoundsException)`, linha 6 | **Sim** → imprime **B** e para de testar |
| `catch (Exception)`, linha 8 | Também serviria (`Exception` pega tudo), mas **não roda**: só um `catch` roda |

**Regra:** só **um** `catch` roda, o primeiro que servir. E o mais **específico** tem que vir **antes** do mais **genérico**.

### Sua vez
E se o `catch (Exception e)` fosse o **primeiro** da lista, antes dos outros dois?

> [!TIP]
> **Resposta: não compila.**
> `Exception` pega **qualquer** erro. Se ele vier primeiro, os `catch` de baixo **nunca** seriam alcançados, e o Java recusa código que nunca pode rodar. A mensagem de erro é *exception ... has already been caught*. Por isso o genérico vai sempre **por último**.

---

## Passo 5: a família das exceções (mãe e filha)

**A ideia:** exceções são classes, e formam uma **árvore genealógica**. Uma filha **é uma** mãe, do mesmo jeito que um `Cachorro` **é um** `Animal`. Por isso o `catch` da mãe pega a filha (foi o "sua vez" do passo 3).

```
Exception                          a avó: pega quase tudo
├── RuntimeException               a mãe das NÃO CHECADAS
│   ├── ArithmeticException            (divisão por zero)
│   ├── NullPointerException           (usar algo que é null)
│   ├── ArrayIndexOutOfBoundsException (índice fora do vetor)
│   └── IllegalArgumentException       (parâmetro inválido)
└── IOException                    exemplo de CHECADA
    └── FileNotFoundException          (arquivo não existe)
```

**Regra:** o `catch (Mãe e)` pega a mãe **e todas as filhas**. O `catch (Filha e)` **não** pega a mãe.

### Sua vez
Um `catch (IOException e)` pega uma `FileNotFoundException`? E um `catch (FileNotFoundException e)` pega uma `IOException`?

> [!TIP]
> **Resposta: o primeiro sim, o segundo não.**
> `FileNotFoundException` é **filha** de `IOException`, então o `catch` da mãe pega a filha. O contrário não funciona: o `catch` da filha só pega a filha (e as netas, se houver).

---

## Passo 6: checadas e não checadas (o compilador cobra ou não)

**A ideia:** existem dois tipos de exceção, e a diferença é **se o compilador te obriga a fazer algo**.

*   **Não checadas:** a `RuntimeException` e todas as filhas dela. O compilador **não cobra nada**.
*   **Checadas:** todas as outras (`Exception`, `IOException`, `InterruptedException`...). O compilador **obriga** você a escolher uma de duas saídas: **tratar** (`try/catch`) ou **avisar** (`throws` na assinatura). Se não fizer nenhuma, **não compila**.

Analogia: a checada é o remédio de receita controlada. A farmácia (o compilador) não deixa sair sem a receita (o `try/catch` ou o `throws`).

```java
void a() { throw new RuntimeException(); }          // compila: não checada
void b() { throw new IllegalArgumentException(); }  // compila: não checada (filha de Runtime)
void c() { throw new Exception(); }                 // NÃO compila: checada sem tratar nem avisar
void d() throws Exception { throw new Exception(); }// compila: avisou com throws
```

**Regra:** para saber se compila, pergunte: "é filha de `RuntimeException`?" Se **sim**, compila sem nada. Se **não**, precisa de `try/catch` ou `throws`.

### Sua vez
`Thread.sleep(500)` lança `InterruptedException`, que **não** é filha de `RuntimeException`. Este código compila?
```java
public static void main(String[] args) {
    Thread.sleep(500);
}
```

> [!TIP]
> **Resposta: não compila.**
> `InterruptedException` é **checada**. O `main` não tem `try/catch` em volta do `sleep` nem `throws InterruptedException` na assinatura. Para consertar, use uma das duas saídas:
> ```java
> public static void main(String[] args) throws InterruptedException {
>     Thread.sleep(500);
> }
> ```

---

## Passo 7: `throw` e `throws` (lançar e avisar)

**A ideia:** são duas palavras parecidas com papéis diferentes.

*   **`throw`** (sem "s"): **lança** o erro **agora**. Fica **dentro** do método e vem com `new`.
*   **`throws`** (com "s"): **avisa** que o método **pode** lançar. Fica na **assinatura**, no cabeçalho do método.

Analogia: o `throws` é a placa na porta "cuidado, piso molhado". O `throw` é alguém escorregando de fato.

```java
1   class SaldoInsuficienteException extends Exception {   // checada (não é filha de Runtime)
2       public SaldoInsuficienteException(String msg) {
3           super(msg);                                     // guarda a mensagem
4       }
5   }
6
7   void sacar(double valor) throws SaldoInsuficienteException {   // AVISA
8       if (valor > saldo) {
9           throw new SaldoInsuficienteException("Saldo insuficiente");  // LANÇA
10      }
11      saldo = saldo - valor;
12  }
```

**Regra:** `throw new X("msg")` lança, dentro do corpo. `throws X` avisa, na assinatura. Se `X` é checada e o método lança sem tratar, o `throws` é obrigatório.

### Sua vez
Se você apagar o `throws SaldoInsuficienteException` da linha 7, compila?

> [!TIP]
> **Resposta: não compila.**
> A linha 9 lança uma exceção **checada** (linha 1: herda de `Exception`, não de `RuntimeException`), e o método não trata nem avisa. É o passo 6 de novo. Se a linha 1 fosse `extends RuntimeException`, compilaria sem o `throws`.

---

## Passo 8: sobrescrita com `throws` (o filho não pode prometer mais)

**A ideia:** quando o filho sobrescreve um método do pai, ele **não pode avisar (`throws`) uma exceção maior** que a do pai. Pode avisar **a mesma**, **uma filha** dela, ou **nenhuma**.

**Por quê?** Quem usa o pai se preparou para os problemas que o pai avisou. Analogia: o pai assinou um contrato dizendo "posso atrasar um pouco". O filho que assume o contrato pode prometer "atraso um pouco" ou "nunca atraso", mas não pode prometer "atraso o quanto quiser".

Foi exatamente a Questão 02 da prova passada:

```java
1   class TransporteException extends Exception { }             // a MÃE
2   class OnibusException extends TransporteException { }       // a FILHA
3
4   abstract class Veiculo {
5       abstract void iniciar() throws OnibusException;         // pai avisa: a FILHA
6   }
7
8   public class Carro extends Veiculo {
9       void iniciar() throws TransporteException {             // filho avisa: a MÃE (maior!)
```

| Pai (linha 5) avisa | Filho (linha 9) avisa | Compila? |
| :--- | :--- | :--- |
| `OnibusException` | `OnibusException` (a mesma) | ✅ |
| `OnibusException` | nada | ✅ |
| `OnibusException` | `TransporteException` (a mãe, maior) | ❌ **erro na linha 9** |

**Regra:** o filho pode avisar **igual, menor ou nada**. Nunca **maior**. O erro aparece na **linha da declaração do método do filho**.

### Sua vez
Se o pai avisasse `throws TransporteException` (a mãe) e o filho avisasse `throws OnibusException` (a filha), compilaria?

> [!TIP]
> **Resposta: compila.**
> Agora o filho promete um problema **menor** (mais específico) que o pai. Quem se preparou para `TransporteException` também está preparado para `OnibusException`, porque a filha **é uma** mãe.

---

## Passo 9: `private` não é sobrescrito (vale a versão do pai)

**A ideia:** quando o pai chama um método que o filho sobrescreveu, vale a versão do **filho** (é o polimorfismo da 1ª prova). **Mas um método `private` não é herdado**, então o filho **não consegue** sobrescrevê-lo. Se o filho escrever um método `private` com o mesmo nome, é um método **novo**, sem ligação com o do pai.

Analogia: o método `private` é o diário pessoal do pai. O filho pode ter um diário com o mesmo nome, mas quando o pai abre um diário, abre **o dele**.

Foi a Questão 03 da prova passada:

```java
1   class Processo extends Thread {
2       private void inicio()     { System.out.print("Processo original "); }
3       protected void executar() { System.out.print("execução "); }
4       public void run() { inicio(); executar(); }
5   }
6
7   public class ProcessoFilho extends Processo {
8       private void inicio()     { System.out.print("Processo novo "); }
9       protected void executar() { System.out.print("iniciando "); }
10
11      public static void main(String[] args) throws Exception {
12          Processo p = new ProcessoFilho();     // o objeto real é o FILHO
13          p.start();                            // roda o run() da linha 4
14          p.join();                             // espera terminar
15      }
16  }
```

| Linha | O que acontece | Imprime |
| :--- | :--- | :--- |
| 13 | o `start()` faz o `run()` rodar | |
| 4 | `inicio()`: é **`private`**, então vale o do **pai** (linha 2) | `Processo original ` |
| 4 | `executar()`: é **`protected`**, foi sobrescrito, vale o do **filho** (linha 9) | `iniciando ` |

**Resultado: `Processo original iniciando`.** A thread é só distração; a pergunta real é sobre `private`.

**Regra:** `private`, `static` e `final` **não** são sobrescritos: vale a versão de onde a chamada está escrita. Todo o resto segue o **objeto real**.

### Sua vez
Troque o `private` das linhas 2 **e** 8 por `protected`. O que imprime?

> [!TIP]
> **Resposta: `Processo novo iniciando`.**
> Agora o `inicio()` também é sobrescrito de verdade, então os dois métodos seguem o objeto real, que é o `ProcessoFilho`.

---

## Passo 10: threads, `start()` e `run()`

**A ideia:** uma **thread** é um "trabalhador extra" que roda **ao mesmo tempo** que o `main`. Analogia: um restaurante com mais de um cozinheiro. O trabalho do trabalhador fica escrito no método `run()`.

*   **`start()`**: **contrata** um trabalhador novo, e é **ele** que executa o `run()`.
*   **`run()` chamado direto**: **não contrata ninguém**. O próprio `main` executa o `run()`, como um método comum.

```java
1   Thread t = new Thread(() -> System.out.println(Thread.currentThread().getName()));
2   t.run();       // quem executa: o próprio main
3   t.start();     // quem executa: um trabalhador novo, chamado "Thread-0"
```

| Linha | Quem executa o `run()` | Imprime |
| :--- | :--- | :--- |
| 2 | o próprio `main` | `main` |
| 3 | o trabalhador novo | `Thread-0` |

**Regra:** só o **`start()`** cria thread nova. Chamar `run()` direto funciona e imprime, mas **não cria thread**. E o `start()` só pode ser chamado **uma vez** por objeto.

### Sua vez
Verdadeiro ou falso: "É possível iniciar a execução de uma nova thread chamando o método `run()` diretamente." (Caiu assim na prova passada.)

> [!TIP]
> **Resposta: falso.**
> Chamar `run()` direto executa o código **na thread atual**. Thread nova, só com `start()`.

---

## Passo 11: `join()` e `sleep()`

**A ideia:**
*   **`join()`**: "espere aquele trabalhador terminar antes de continuar". Analogia: o juiz na linha de chegada, que só anuncia o resultado depois que o último corredor chega.
*   **`sleep(500)`**: "pare por **pelo menos** 500 milissegundos". **Não** é exatamente 500: depois de acordar, a thread ainda espera a vez dela.
*   Os dois lançam `InterruptedException`, que é **checada** (passo 6): precisam de `try/catch` ou `throws`.

```java
1   Thread t = new Thread(() -> System.out.print("T "));
2   t.start();
3   t.join();                  // o main ESPERA o t terminar
4   System.out.println("M");
```

Com o `join()` da linha 3, a saída é **sempre** `T M`. **Sem** o `join()`, pode sair `T M` ou `M T`: o `main` não espera ninguém, e quem decide a ordem é o sistema operacional.

**Regra:** sem `join()`, a ordem entre threads **não é garantida**. `sleep` garante "pelo menos", nunca "precisamente".

### Sua vez
Verdadeiro ou falso: "Ao usar `sleep()`, a execução da thread volta precisamente no tempo passado como parâmetro." (Também caiu na prova passada.)

> [!TIP]
> **Resposta: falso.**
> A palavra "precisamente" é a pegadinha. O `sleep` garante que a thread fica parada **pelo menos** aquele tempo. Analogia: o despertador toca às 7h, mas você levanta quando consegue.

---

## Passo 12: o molde da classe (a questão que vale mais)

**A ideia:** a discursiva da prova passada (classe `Livro`, 2,2 pontos) é sempre o mesmo molde. Vamos montá-lo **em pedaços**, um requisito do enunciado de cada vez.

**O enunciado resumido:** sistema SmartBook do site `www.bookcenter.com`. Classe `Livro` com título e número de páginas, herdando de `class Publicacao { }`. Encapsulamento. Dois construtores (um só com o título, com ZERO páginas; outro com os dois). `@Override` sempre que sobrescrever. Pacote pela regra da URL. `IllegalArgumentException` para valores inválidos. Um `toString`.

**Pedaço 1: o pacote.** Pegue o site, tire o `www`, inverta a ordem e acrescente o nome do sistema, tudo em minúsculas: `www.bookcenter.com` + SmartBook → **`com.bookcenter.smartbook`**. É a **primeira linha** do arquivo.
```java
package com.bookcenter.smartbook;
```

**Pedaço 2: a classe com herança e os atributos `private`** (encapsulamento = ninguém de fora mexe direto).
```java
public class Livro extends Publicacao {
    private String titulo;
    private int numeroPaginas;
```

**Pedaço 3: o construtor completo.** Ele **chama os setters** em vez de atribuir direto. Assim a validação, que fica nos setters, também vale para o construtor.
```java
    public Livro(String titulo, int numeroPaginas) {
        setTitulo(titulo);
        setNumeroPaginas(numeroPaginas);
    }
```

**Pedaço 4: o construtor só com o título.** Ele chama o outro construtor com `this(...)`, passando **0** páginas. O `this(...)` tem que ser a **primeira linha**.
```java
    public Livro(String titulo) {
        this(titulo, 0);
    }
```

**Pedaço 5: os setters que validam.** Se o valor for inválido, `throw new IllegalArgumentException(...)`.
```java
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isEmpty())        // testar null PRIMEIRO
            throw new IllegalArgumentException("Título inválido");
        this.titulo = titulo;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        if (numeroPaginas < 0)                          // < 0, e NÃO <= 0 (zero é válido!)
            throw new IllegalArgumentException("Número de páginas inválido");
        this.numeroPaginas = numeroPaginas;
    }
```
*   **Por que `null` primeiro?** Se `titulo` for `null` e você chamar `titulo.isEmpty()` primeiro, dá `NullPointerException`. Com o `null` primeiro, o `||` já fica satisfeito e nem testa o resto.
*   **Por que `< 0`?** O construtor do pedaço 4 passa **zero**. Se a regra fosse `<= 0`, esse construtor daria erro sempre.

**Pedaço 6: os getters.**
```java
    public String getTitulo() { return titulo; }
    public int getNumeroPaginas() { return numeroPaginas; }
```

**Pedaço 7: o `toString` com `@Override`.** Todo objeto já tem um `toString` herdado de `Object`; escrever o seu é **sobrescrever**, e o enunciado pede anotação ao sobrescrever.
```java
    @Override
    public String toString() {
        return "Livro [titulo=" + titulo + ", numeroPaginas=" + numeroPaginas + "]";
    }
}
```

**Regra:** a discursiva é sempre **pacote → classe com `extends` → atributos `private` → construtor completo chamando setters → construtor menor com `this(...)` → setters com `IllegalArgumentException` → getters → `@Override toString`**. Decore essa ordem.

### Sua vez
Escreva **no papel**, sem olhar, a classe `Revista` com **título** e **número da edição**, no mesmo sistema e no mesmo site. Um construtor recebe só o título (edição igual a **1**); outro recebe título e edição. Título nulo ou vazio é inválido; edição menor que 1 é inválida.

> [!TIP]
> **Resposta (compare pedaço por pedaço):**
> ```java
> package com.bookcenter.smartbook;
>
> public class Revista extends Publicacao {
>     private String titulo;
>     private int edicao;
>
>     public Revista(String titulo, int edicao) {
>         setTitulo(titulo);
>         setEdicao(edicao);
>     }
>
>     public Revista(String titulo) {
>         this(titulo, 1);
>     }
>
>     public void setTitulo(String titulo) {
>         if (titulo == null || titulo.isEmpty())
>             throw new IllegalArgumentException("Título inválido");
>         this.titulo = titulo;
>     }
>
>     public void setEdicao(int edicao) {
>         if (edicao < 1)
>             throw new IllegalArgumentException("Edição inválida");
>         this.edicao = edicao;
>     }
>
>     public String getTitulo() { return titulo; }
>     public int getEdicao() { return edicao; }
>
>     @Override
>     public String toString() {
>         return "Revista [titulo=" + titulo + ", edicao=" + edicao + "]";
>     }
> }
> ```
> Confira três pontos em que é fácil errar: o pacote é a **primeira** linha; o `this(titulo, 1)` é a **primeira** linha do construtor menor; e a validação é `edicao < 1`, que aceita o 1 que o construtor menor passa.

---

## Passo 13: os dois jeitos de criar uma thread (`extends Thread` e `Runnable`)

**A ideia:** o trabalho de uma thread fica no método `run()`. Há dois jeitos de escrever esse `run()`:

1. **Herdar de `Thread`** e sobrescrever o `run()`.
2. **Implementar a interface `Runnable`** (que só tem o `run()`) e entregar o objeto a um `new Thread(...)`.

Analogia: o primeiro é **contratar um funcionário** (a classe **é** uma thread). O segundo é **escrever uma tarefa num papel** e entregar a um funcionário (a classe **tem** um trabalho, e a thread o executa).

```java
1   class Contadora extends Thread {
2       private String nome;
3       Contadora(String nome) { this.nome = nome; }
4       @Override
5       public void run() {
6           for (int i = 1; i <= 3; i++) System.out.println(nome + " " + i);
7       }
8   }
9
10  class Tela { }
11  class Jogo extends Tela implements Runnable {
12      @Override
13      public void run() { System.out.println("loop do jogo"); }
14  }
15
16  Contadora c = new Contadora("A");
17  c.start();
18  Thread t = new Thread(new Jogo());
19  t.start();
```

| Linha | O que acontece |
| :--- | :--- |
| 1 | `Contadora` **é** uma `Thread`: herda o `start()` |
| 11 | `Jogo` já herda de `Tela`. Java só permite **um** `extends` (Módulo 2, Passo 10), então `extends Tela, Thread` **não compila**. A saída é `implements Runnable` |
| 17 | inicia a contadora: imprime `A 1`, `A 2`, `A 3` |
| 18 | o `Jogo` não tem `start()` (não é uma `Thread`): ele é **entregue** a uma `Thread` nova |
| 19 | essa thread roda o `run()` do `Jogo` |

É exatamente o caso do *Jungle Hunt* que o professor mostrou: a classe do jogo já herda de `Applet`, então ela **implementa `Runnable`** e cria `new Thread(this)`.

**Regras:** `extends Thread` quando a classe não herda de mais nada; `implements Runnable` quando ela **já herda** de outra classe. Nos dois casos, quem cria a thread é o `start()` (Passo 10), e ele só pode ser chamado uma vez: o segundo `start()` no mesmo objeto lança `IllegalThreadStateException`.

### Sua vez
Dentro do `run()` da `Contadora`, você escreve `Thread.sleep(100);`, sem `try/catch`. Compila? E se puser `throws InterruptedException` na assinatura do `run()`?

> [!TIP]
> **Resposta: nenhum dos dois compila.** Sem `try/catch`, a checada `InterruptedException` não foi tratada (Passo 6). E o `throws` também não vale: o `run()` original de `Thread` não declara nenhuma exceção checada, e a sobrescrita não pode prometer mais que o pai (Passo 8). A única saída é `try { Thread.sleep(100); } catch (InterruptedException e) { }`.

---

## Passo 14: dados compartilhados e `synchronized`

**A ideia:** quando duas threads mexem **no mesmo dado** ao mesmo tempo, uma pode apagar o trabalho da outra. `x++` parece uma ação só, mas são três: **ler** o valor, **somar** 1 e **guardar**. Analogia: duas pessoas atualizando o mesmo quadro de placar. As duas leem "10", as duas escrevem "11", e um ponto se perde.

```java
1   class Contador {
2       int valor = 0;
3       void inc() { valor++; }
4   }
5
6   Contador k = new Contador();
7   Runnable r = () -> { for (int i = 0; i < 100000; i++) k.inc(); };
8   Thread t1 = new Thread(r), t2 = new Thread(r);
9   t1.start(); t2.start();
10  t1.join(); t2.join();
11  System.out.println(k.valor);
```

O dedo do ponto que se perde:

| Momento | `t1` | `t2` | `valor` |
| :--- | :--- | :--- | :--- |
| 1 | lê 10 | | 10 |
| 2 | | lê 10 | 10 |
| 3 | soma e guarda 11 | | 11 |
| 4 | | soma e guarda 11 | **11** (deveria ser 12) |

O certo seria 200000. Rodando de verdade, três vezes seguidas, saiu **165185**, **101704** e **200000**. Isso se chama **condição de corrida**: o resultado depende de quem chega primeiro, e o pior é que às vezes **parece** funcionar.

A correção é uma palavra:

```java
3       synchronized void inc() { valor++; }
```

`synchronized` é um **cadeado**: enquanto uma thread está dentro do método, a outra espera na porta. Com ele, o resultado é sempre `200000`.

**Regra:** dado compartilhado entre threads e alterado por elas → o método que altera leva `synchronized`.

### Sua vez
Por que o `join()` da linha 10 é necessário para imprimir o resultado certo?

> [!TIP]
> **Resposta:** sem o `join()`, o `main` imprimiria o `valor` **enquanto as threads ainda estão contando** (Passo 11), e sairia um número qualquer, mesmo com `synchronized`. O `join()` garante que as duas terminaram.

---

## Passo 15: a 4ª lista (classe abstrata + polimorfismo no carrinho)

**A ideia:** a EletricShop junta quase tudo da 1ª prova: classe **abstrata** com um método que cada filha calcula do seu jeito, **herança** com `super(...)` e uma **lista da mãe** que guarda filhas diferentes. Analogia: o caixa da loja pergunta "qual o preço à vista?" a cada produto, sem saber se é celular ou computador; cada um responde do seu jeito.

```java
1   abstract class Mercadoria {
2       private int codigo; private String nome;
3       private double preco; private double desconto;
4       Mercadoria(int codigo, String nome, double preco, double desconto) { ... }
5       // getters
6       public abstract double precoAVista();
7   }
8   class Celular extends Mercadoria {
9       Celular(int c, String n, double p, double d) { super(c, n, p, d); }
10      @Override
11      public double precoAVista() { return getPreco() - getPreco() * getDesconto() / 100; }
12  }
13  class Computador extends Mercadoria {
14      private String configuracao;
15      Computador(int c, String n, double p, String conf) {
16          super(c, n, p, 10);                       // desconto fixo: não vem de fora
17          configuracao = conf;
18      }
19      @Override
20      public double precoAVista() { return getPreco() - 0.1 * getPreco(); }
21  }
```

| Linha | Por quê |
| :--- | :--- |
| 1 e 6 | ninguém compra uma "mercadoria genérica": a classe é `abstract` e obriga as filhas a calcular o preço à vista (Módulo 2, Passo 17) |
| 11 | `getPreco()` e não `preco`: o atributo é `private` na mãe, então a filha **não enxerga** (Módulo 2, Passo 10) |
| 16 | o computador tem desconto **fixo**: o construtor nem recebe desconto e passa `10` direto para a mãe |

E o carrinho, com um `ArrayList` **da mãe**:

```java
22  List<Mercadoria> itens = new ArrayList<>();
23  itens.add(new Celular(1, "Galaxy", 1000, 5));
24  itens.add(new Computador(2, "Notebook", 3000, "i7 16GB"));
25  double total = 0;
26  for (Mercadoria m : itens) {
27      total += m.precoAVista();
28  }
```

| Volta | Objeto real | Versão que roda | Conta | `total` |
| :--- | :--- | :--- | :--- | :--- |
| 1ª | Celular | linha 11 | 1000 − 1000 × 5 / 100 = 950 | 950.0 |
| 2ª | Computador | linha 20 | 3000 − 0,1 × 3000 = 2700 | 3650.0 |

É o polimorfismo do Módulo 2 (Passo 14): a lista é do tipo da mãe, e cada objeto responde com a sua versão.

**Regras:** método abstrato na mãe + `@Override` em cada filha; filha usa os getters da mãe para chegar aos atributos `private`; valor fixo vai direto no `super(...)`; lista da mãe + método sobrescrito = cada item calcula do seu jeito.

### Sua vez
`Mercadoria m = new Computador(3, "PC", 2000, "x");` Quanto dá `m.precoAVista()`? E `m.getDesconto()`? E `new Mercadoria(...)` compila?

> [!TIP]
> **Resposta: `1800.0`, `10.0` e não compila.** O objeto real é um Computador: 2000 − 200 = 1800. O desconto 10 foi passado no `super(...)`. E `Mercadoria` é abstrata: não vira objeto.

---

## E agora?

Se acertou a maioria dos "sua vez", você já sabe o necessário para as questões da prova passada. Para treinar mais:

*   [Simulado](../modulo8/lista_exercicios_prep.md), **grupo F** (questões 49 a 52), no formato da AV2, que é o modelo da prova final; depois o **grupo E** (41 a 48).
*   [Exercícios](../modulo8/lista_exercicios.md), **grupo E**: `Aluno` e `Filme`, mais duas discursivas no mesmo molde.
*   A [teoria](../modulo8/teoria.md), no mesmo formato, cobre o que ficou de fora daqui: os tipos de erro, `Error`, exceção própria, qual exceção lançar, o `Cliente`, os métodos de `Thread`, o *Jungle Hunt*, o Spring e a prova passada.
