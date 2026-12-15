# Módulo 4: Erros e arquivos, um passo de cada vez

Até aqui, quando algo dava errado, o programa simplesmente **parava**: uma divisão por zero, uma letra onde se esperava número, uma posição de vetor que não existe. Este módulo tem duas metades:

1. **Exceções (Passos 1 a 10):** como **prever o erro, tratar e manter o programa de pé**.
2. **Arquivos (Passos 11 a 17):** como **salvar dados no disco** para que eles sobrevivam quando o programa fecha.

O formato é o mesmo: **uma ideia**, **código numerado**, **o dedo**, **a regra** e **sua vez** (tente no papel antes de abrir).

> [!TIP]
> Este módulo ensina exceções do zero. O [Passo a passo do Módulo 8](../modulo8/passo_a_passo.md) treina o mesmo assunto **no estilo das questões do professor**. Faça este primeiro.

---

## Passo 1: O que é uma exceção (e como ler a mensagem de erro)

**A ideia:** uma **exceção** é um **alarme** que o Java dispara quando uma linha não consegue ser executada. Se ninguém atender o alarme, o programa **para naquela linha** e mostra uma mensagem. Analogia: o alarme de incêndio. Quando ele toca, todo mundo para o que está fazendo.

```java
1   public class Aula {
2       public static void main(String[] args) {
3           System.out.println("A");
4           int zero = 0;
5           int r = 10 / zero;
6           System.out.println("B");
7       }
8   }
```

| Linha | O que acontece |
| :--- | :--- |
| 3 | imprime `A` |
| 5 | divisão inteira por zero é impossível: **alarme!** O programa para aqui |
| 6 | **nunca roda** |

A mensagem que aparece:

```
Exception in thread "main" java.lang.ArithmeticException: / by zero
	at Aula.main(Aula.java:5)
```

Desmontando:

| Pedaço | O que diz |
| :--- | :--- |
| `Exception in thread "main"` | deu erro no programa principal |
| `java.lang.ArithmeticException` | **o tipo** do erro: erro de conta |
| `/ by zero` | **a mensagem**: divisão por zero |
| `at Aula.main(Aula.java:5)` | **onde**: no método `main`, arquivo `Aula.java`, **linha 5** |

**Regras:** exceção é um erro que acontece **com o programa rodando** (não é erro de compilação). Sem tratamento, o programa para na linha do erro. Leia a mensagem de baixo para cima: **onde** (o número da linha), depois **o quê** (o tipo e a mensagem).

### Sua vez
Que tipo de exceção cada linha dispara? (a) `int[] v = new int[3]; v[3] = 1;` (b) `String s = null; s.length();` (c) `Integer.parseInt("abc");`

> [!TIP]
> **Resposta:** (a) `ArrayIndexOutOfBoundsException` (a posição 3 não existe num vetor de 3). (b) `NullPointerException` (pedir algo a uma caixa vazia). (c) `NumberFormatException` ("abc" não é um número).

---

## Passo 2: `try` e `catch` (o plano A e o plano B)

**A ideia:** o `try` é o **plano A**: "tente fazer isto". O `catch` é o **plano B**: "se der aquele erro, faça isto". Quando uma linha do `try` dispara o alarme, **o resto do `try` é pulado** e o dedo vai direto para o `catch`. Depois do `catch`, o programa **continua normalmente**.

```java
1   int zero = 0;
2   try {
3       System.out.println("A");
4       int x = 10 / zero;
5       System.out.println("B");
6   } catch (ArithmeticException e) {
7       System.out.println("C");
8   }
9   System.out.println("D");
```

| Linha | O que acontece | Saída |
| :--- | :--- | :--- |
| 3 | | `A` |
| 4 | **alarme** (`ArithmeticException`) | |
| 5 | **pulada**: vem depois do erro, dentro do `try` | |
| 6 | o `catch` é do mesmo tipo do alarme: o dedo entra | |
| 7 | | `C` |
| 9 | o programa segue vivo | `D` |

Saída: `A C D`.

Desmontando a linha 6: `catch` ("se pegar") `(ArithmeticException e)` (um erro **deste tipo**, que vou chamar de `e`). O `e` é o próprio alarme, um objeto: `e.getMessage()` devolve a mensagem (`/ by zero`).

**Regra:** deu erro no `try` → o resto do `try` é pulado → roda o `catch` do tipo certo → o programa continua depois. Não deu erro → o `catch` é pulado inteiro.

### Sua vez
Mesmo código, mas com `int zero = 2;` na linha 1. O que imprime?

> [!TIP]
> **Resposta: `A B D`.** Sem erro, o `try` roda inteiro (`A`, a conta dá 5, `B`), o `catch` é pulado e o programa segue (`D`).

---

## Passo 3: `finally` (roda sempre)

**A ideia:** o `finally` é o bloco do "**aconteça o que acontecer**". Ele roda **com erro ou sem erro**, e roda **até quando há um `return`** no `try` ou no `catch`. Analogia: apagar a luz ao sair do escritório. Se o dia foi bom ou ruim, a luz é apagada do mesmo jeito.

```java
1   static int testa(int n) {
2       try {
3           return 10 / n;
4       } catch (ArithmeticException e) {
5           return -1;
6       } finally {
7           System.out.println("fim " + n);
8       }
9   }
10
11  System.out.println(testa(2));
12  System.out.println(testa(0));
```

| Chamada | Caminho do dedo | Saída |
| :--- | :--- | :--- |
| `testa(2)` | linha 3: a conta dá 5, o `return 5` **fica guardado**; antes de sair, roda o `finally` | `fim 2`, depois `5` |
| `testa(0)` | linha 3: alarme; linha 5: `return -1` guardado; antes de sair, o `finally` | `fim 0`, depois `-1` |

Repare: o `fim` aparece **antes** do número, porque o `finally` roda **antes** de o método realmente devolver o valor para a linha 11 ou 12.

Para que serve na prática? Para **fechar** coisas abertas: um arquivo, uma conexão com o banco. Se o `close()` ficasse só no `try`, um erro o pularia (Passo 11 mostra a forma moderna).

**Regras:** o `finally` roda sempre, inclusive com `return`. O `try` precisa de um `catch` **ou** de um `finally`: um `try` sozinho **não compila**.

### Sua vez
O que imprime?
```java
static int teste() {
    try { return 1; }
    finally { System.out.println("finally"); }
}
...
System.out.println(teste());
```

> [!TIP]
> **Resposta: `finally` e depois `1`.** O `return 1` é guardado, o `finally` imprime, e só então o 1 chega ao `println` de fora.

---

## Passo 4: Vários `catch` (só um roda, e a ordem importa)

**A ideia:** um `try` pode ter **vários `catch`**, um para cada tipo de erro. O dedo testa os `catch` **de cima para baixo** e entra **só no primeiro que servir**. Analogia: uma triagem de hospital, com várias salas; você entra na primeira sala que atende o seu caso.

```java
1   try {
2       String s = null;
3       s.length();
4   } catch (ArithmeticException e) {
5       System.out.println("cálculo");
6   } catch (ArrayIndexOutOfBoundsException e) {
7       System.out.println("índice");
8   } catch (Exception e) {
9       System.out.println("genérico");
10  }
```

| Linha | Pergunta | Resultado |
| :--- | :--- | :--- |
| 3 | alarme: `NullPointerException` | |
| 4 | é um erro de cálculo? Não | pula |
| 6 | é um erro de índice? Não | pula |
| 8 | `Exception` pega **qualquer** exceção comum | entra: `genérico` |

**A pegadinha de compilação:** se o `catch (Exception e)` viesse **primeiro**, ele pegaria tudo, e os `catch` de baixo nunca teriam chance. O Java recusa: **não compila** (*exception ArithmeticException has already been caught*).

**Regra:** só **um** `catch` roda, o primeiro que servir. Ordem: do **mais específico** para o **mais genérico**, com `Exception` por último.

### Sua vez
Troque as linhas 2 e 3 por `int[] v = new int[3]; v[5] = 1;`. Qual `catch` roda?

> [!TIP]
> **Resposta: o da linha 6, imprime `índice`.** O alarme é `ArrayIndexOutOfBoundsException`. O primeiro `catch` não serve, o segundo serve, e o terceiro nem é olhado.

---

## Passo 5: A árvore das exceções (a mãe pega as filhas)

**A ideia:** exceções são **classes**, organizadas numa árvore de herança (Módulo 2, Passo 10). Um `catch` de uma classe **mãe** pega também todas as **filhas**, porque a filha **é uma** mãe.

```
                   Throwable
                  /         \
             Error           Exception
        (não trate)          /        \
                 RuntimeException    IOException, outras
                 /    |     \           (checadas, Passo 6)
     Arithmetic  NullPointer  ArrayIndexOutOfBounds,
     NumberFormat, IllegalArgument...
                 (não checadas, Passo 6)
```

| Ramo | O que é | Exemplo |
| :--- | :--- | :--- |
| `Error` | falha grave da própria JVM: **não se trata** | `OutOfMemoryError` (acabou a memória) |
| `Exception` | problemas do programa, que dá para tratar | todos os outros |
| `RuntimeException` | filha de `Exception`: erros de **lógica** do programador | divisão por zero, `null`, índice |

Por isso `catch (RuntimeException e)` pega uma `ArrayIndexOutOfBoundsException`: ela é filha.

Quando duas exceções diferentes recebem **o mesmo tratamento**, dá para juntar num `catch` só, com `|` (lê-se "ou"):

```java
1   try {
2       Integer.parseInt("abc");
3   } catch (ArithmeticException | NumberFormatException e) {
4       System.out.println("número ruim: " + e.getMessage());
5   }
```

Imprime `número ruim: For input string: "abc"`.

**Regras:** o `catch` da mãe pega as filhas. No `catch` com `|`, os tipos **não podem ser mãe e filha** entre si (`ArithmeticException | RuntimeException` não compila: a mãe já pega a filha).

### Sua vez
Um `catch (Exception e)` pega uma `NumberFormatException`? E um `OutOfMemoryError`?

> [!TIP]
> **Resposta: a primeira sim, o segundo não.** `NumberFormatException` desce de `Exception` (passando por `RuntimeException`). `OutOfMemoryError` está no ramo `Error`, que é irmão de `Exception`, não filho.

---

## Passo 6: Checadas e não checadas (quando o compilador obriga)

**A ideia:** existem dois grupos, e a diferença é **se o compilador te obriga a tratar**:

| | **Não checadas** (`RuntimeException` e filhas) | **Checadas** (as outras `Exception`) |
| :--- | :--- | :--- |
| O compilador obriga a tratar? | **não** | **sim**: senão, não compila |
| De onde vêm | **erro seu** de lógica | algo **de fora**, que você não controla |
| Exemplos | `ArithmeticException`, `NullPointerException`, `NumberFormatException`, `IllegalArgumentException` | `IOException`, `FileNotFoundException`, `InterruptedException` |

A lógica: se o arquivo pode **não existir** (o usuário apagou), isso não é culpa sua, e o compilador quer saber **o que você vai fazer** nesse caso. Já dividir por zero é um bug seu: o certo é corrigir o código, e o compilador não te obriga a nada.

Com uma checada, você tem **duas saídas**: tratar (`try/catch`) ou avisar que vai repassar (`throws`, Passo 9).

| Código | Compila? | Por quê |
| :--- | :--- | :--- |
| `new FileReader("a.txt");` solto num método | **não** | `FileNotFoundException` é checada e ninguém tratou |
| o mesmo dentro de `try { } catch (IOException e) { }` | sim | tratou |
| o mesmo num método com `throws IOException` | sim | avisou que repassa |
| `Integer.parseInt("x");` solto | sim | `NumberFormatException` é não checada |

**Regras:** checada = trate ou declare `throws`, senão não compila. Não checada = o compilador deixa passar (mas ela ainda para o programa se acontecer).

### Sua vez
`Thread.sleep(10);` sozinho dentro de um método sem `throws`. Compila? (Dica: `sleep` pode lançar `InterruptedException`.)

> [!TIP]
> **Resposta: não compila.** `InterruptedException` é checada (não desce de `RuntimeException`). O erro é *unreported exception InterruptedException; must be caught or declared to be thrown*: "trate ou declare".

---

## Passo 7: O alarme sobe pelas chamadas (propagação)

**A ideia:** se o erro acontece num método e **ninguém ali** tem um `catch`, o alarme **sobe** para quem chamou aquele método, e assim por diante, até achar um `catch`. Se chegar ao `main` e ninguém tratar, o programa para. Analogia: uma reclamação que sobe na empresa: atendente, supervisor, gerente... até alguém resolver.

```java
1   static void c() {
2       System.out.println("c começa");
3       int zero = 0;
4       int r = 10 / zero;
5       System.out.println("c termina");
6   }
7   static void b() {
8       System.out.println("b começa");
9       c();
10      System.out.println("b termina");
11  }
12  static void a() {
13      System.out.println("a começa");
14      try {
15          b();
16      } catch (ArithmeticException e) {
17          System.out.println("a tratou: " + e.getMessage());
18      }
19      System.out.println("a termina");
20  }
```

Chamando `a()`:

| Passo | Onde | O que acontece | Saída |
| :--- | :--- | :--- | :--- |
| 1 | linha 13 | | `a começa` |
| 2 | linha 15 → 8 | entra em `b` | `b começa` |
| 3 | linha 9 → 2 | entra em `c` | `c começa` |
| 4 | linha 4 | **alarme**. `c` não tem `catch`: a linha 5 é pulada e o alarme **sobe** para `b` | |
| 5 | linha 9 | `b` também não tem `catch`: a linha 10 é pulada e o alarme **sobe** para `a` | |
| 6 | linha 15 | estava dentro do `try` de `a`: o `catch` da linha 16 serve | `a tratou: / by zero` |
| 7 | linha 19 | `a` segue normalmente | `a termina` |

`c termina` e `b termina` **nunca aparecem**.

**Regra:** o alarme sobe método por método, pulando o resto de cada um, até achar um `catch` que sirva. Trate onde você sabe **o que fazer** com o erro.

### Sua vez
Se o `try/catch` estivesse dentro de `c` (em volta da linha 4), o que imprimiria?

> [!TIP]
> **Resposta:** `a começa`, `b começa`, `c começa`, a mensagem do `catch` de `c`, `c termina`, `b termina`, `a termina`. O erro é tratado ali mesmo, então nada sobe e todos os métodos terminam normalmente.

---

## Passo 8: `throw` (disparar o alarme você mesmo)

**A ideia:** até aqui, quem disparava o alarme era o Java. Com **`throw`**, **você** dispara, quando uma regra do seu sistema é quebrada. É o que o professor pede nos setters: "lance `IllegalArgumentException` se o valor for inválido".

```java
1   static void validarIdade(int idade) {
2       if (idade < 0) {
3           throw new IllegalArgumentException("Idade negativa: " + idade);
4       }
5       System.out.println("ok " + idade);
6   }
7
8   validarIdade(20);
9   try {
10      validarIdade(-3);
11  } catch (IllegalArgumentException e) {
12      System.out.println("erro: " + e.getMessage());
13  }
```

Desmontando a linha 3:

| Pedaço | O que significa |
| :--- | :--- |
| `throw` | **dispare** o alarme agora |
| `new IllegalArgumentException(...)` | crie um alarme do tipo "argumento inválido" |
| `"Idade negativa: " + idade` | a **mensagem**, que depois sai no `e.getMessage()` |

| Linha | O que acontece | Saída |
| :--- | :--- | :--- |
| 8 | 20 não cai no `if`: chega à linha 5 | `ok 20` |
| 10 | -3 cai no `if`: o `throw` dispara, **a linha 5 é pulada** | |
| 12 | o `catch` pega e lê a mensagem | `erro: Idade negativa: -3` |

**Regra:** `throw new TipoDaExcecao("mensagem");` dispara o erro e **encerra o método** ali, como um `return`. É o jeito certo de um setter recusar um valor.

### Sua vez
Escreva um `setPreco(double preco)` que lance `IllegalArgumentException` se o preço for negativo.

> [!TIP]
> **Resposta:**
> ```java
> public void setPreco(double preco) {
>     if (preco < 0) {
>         throw new IllegalArgumentException("Preço inválido");
>     }
>     this.preco = preco;
> }
> ```

---

## Passo 9: `throws` (avisar que o método pode repassar o erro)

**A ideia:** `throw` e `throws` têm nomes parecidos e funções diferentes:

| | `throw` | `throws` |
| :--- | :--- | :--- |
| Onde | **dentro** do método | **na assinatura**, depois dos parênteses |
| O que faz | **dispara** o alarme agora | **avisa** que o método pode deixar um alarme subir |
| Analogia | apertar o botão do alarme | a placa na porta: "aqui pode tocar alarme" |

```java
1   static void lerArquivo() throws IOException {
2       new FileReader("dados.txt");      // pode lançar uma checada
3   }
4
5   public static void main(String[] args) {
6       try {
7           lerArquivo();
8       } catch (IOException e) {
9           System.out.println("Falha na leitura.");
10      }
11  }
```

| Linha | Por quê |
| :--- | :--- |
| 1 | `lerArquivo` não quer tratar a checada (Passo 6): declara `throws` e **repassa** para quem chamar |
| 7 | agora **quem chama** herda a obrigação: precisa tratar (`try/catch`) ou também declarar `throws` |

**Regras:** `throws` serve principalmente para as **checadas**, que obrigam a tratar ou declarar. Para não checadas é opcional. Uma exceção checada **sua**, disparada com `throw`, também exige `throws` na assinatura (ou um `try/catch` em volta).

### Sua vez
`class SemSaldo extends Exception { }` e um método `void sacar() { throw new SemSaldo(); }`, sem `throws`. Compila?

> [!TIP]
> **Resposta: não.** `SemSaldo` herda de `Exception` (não de `RuntimeException`), então é **checada**. O método dispara mas não avisa: *unreported exception SemSaldo*. Conserto: `void sacar() throws SemSaldo { ... }`.

---

## Passo 10: Criando a sua própria exceção

**A ideia:** você pode criar um tipo de alarme com o **nome do seu problema**, como `SaldoInsuficienteException`. Fica mais claro do que um erro genérico, e quem chama pode tratar esse caso em separado. É só uma classe que herda de uma exceção:
* `extends Exception` → **checada** (o compilador obriga a tratar);
* `extends RuntimeException` → **não checada**.

```java
1   class SaldoInsuficienteException extends Exception {
2       SaldoInsuficienteException(String msg) {
3           super(msg);                       // entrega a mensagem para a mãe guardar
4       }
5   }
6
7   class Conta {
8       double saldo = 100;
9       void sacar(double v) throws SaldoInsuficienteException {
10          if (v > saldo) {
11              throw new SaldoInsuficienteException("Saldo insuficiente: tem " + saldo);
12          }
13          saldo -= v;
14      }
15  }
16
17  Conta c = new Conta();
18  try {
19      c.sacar(30);
20      c.sacar(500);
21      System.out.println("não chega");
22  } catch (SaldoInsuficienteException e) {
23      System.out.println(e.getMessage());
24  }
25  System.out.println(c.saldo);
```

| Linha | O que acontece | `saldo` | Saída |
| :--- | :--- | :--- | :--- |
| 19 | 30 cabe: saca | 70.0 | |
| 20 | 500 não cabe: `throw` na linha 11 | 70.0 | |
| 21 | **pulada** | | |
| 23 | | | `Saldo insuficiente: tem 70.0` |
| 25 | | | `70.0` |

A linha 3, `super(msg)`, chama o construtor da mãe (Módulo 2, Passo 11), que **guarda a mensagem**. É ela que o `getMessage()` devolve depois.

Diferença entre os dois jeitos de mostrar:
* `e.getMessage()` → só a mensagem: `Saldo insuficiente: tem 70.0`
* `System.out.println(e)` → o **nome da classe** e a mensagem: `SaldoInsuficienteException: Saldo insuficiente: tem 70.0` (se a classe estiver num pacote, o nome sai com o pacote na frente).

**Regras:** exceção própria = classe que herda de `Exception` (checada) ou `RuntimeException` (não checada), com um construtor que recebe a mensagem e chama `super(msg)`.

### Sua vez
Quando usar checada e quando não checada na sua exceção?

> [!TIP]
> **Resposta:** use **checada** quando quem chamou **pode fazer algo** a respeito (saldo insuficiente: mostrar o saldo e pedir outro valor). Use **não checada** quando é **uso errado** do código, que deve ser corrigido (passar um preço negativo: `IllegalArgumentException`).

---

## Passo 11: Fechar o que foi aberto (`try` com recursos)

**A ideia:** arquivos e conexões precisam ser **fechados** depois do uso, senão ficam presos. O jeito moderno é abrir o recurso **entre parênteses logo depois do `try`**: o Java fecha sozinho no fim, **com erro ou sem erro**. Analogia: uma porta com mola, que fecha sozinha depois que você passa.

```java
1   try (Recurso r = new Recurso("arq")) {
2       System.out.println("usando");
3       int x = 1 / zero;
4   } catch (ArithmeticException e) {
5       System.out.println("catch");
6   }
```

Supondo que `Recurso` imprima `abre` ao nascer e `fecha` ao ser fechado:

| Passo | O que acontece | Saída |
| :--- | :--- | :--- |
| 1 | abre o recurso (linha 1) | `abre arq` |
| 2 | linha 2 | `usando` |
| 3 | linha 3: alarme | |
| 4 | **antes** de ir para o `catch`, o Java fecha o recurso | `fecha arq` |
| 5 | o `catch` roda | `catch` |

**Regra:** `try (Tipo nome = new Tipo(...)) { ... }` fecha o recurso sozinho, antes do `catch`. Use sempre com arquivos. (Funciona com qualquer classe que implemente a interface `AutoCloseable`.)

### Sua vez
Sem o erro da linha 3, o que imprime?

> [!TIP]
> **Resposta: `abre arq`, `usando`, `fecha arq`.** O recurso é fechado no fim do `try` do mesmo jeito. O `catch` não roda.

---

## Passo 12: A classe `File` (um caminho, não o conteúdo)

**A ideia:** `File` representa **o endereço** de um arquivo no disco, não o que tem dentro. O objeto existe mesmo que o arquivo não exista. Analogia: um endereço anotado num papel. Ter o papel não garante que a casa existe.

```java
1   File f = new File("dados.txt");
2   System.out.println(f.exists());
3   System.out.println(f.getName());
4   File pasta = new File("relatorios");
5   pasta.mkdir();
```

| Linha | O que faz |
| :--- | :--- |
| 1 | só anota o caminho; **não cria** nada no disco |
| 2 | `exists()`: o arquivo existe? `true` ou `false` |
| 3 | `getName()`: o nome, `dados.txt` |
| 5 | `mkdir()`: cria a pasta (`mkdirs()` cria também as pastas de cima que faltarem) |

**A pegadinha do Windows:** dentro de um texto, a barra invertida `\` é especial (como em `\n`, que pula linha). Então `"C:\dados\a.txt"` **não compila**. Escreva `"C:\\dados\\a.txt"` (barra dobrada) ou, melhor, `"C:/dados/a.txt"`, que o Java aceita em qualquer sistema.

**Regra:** `File` é o caminho; para ler ou escrever o conteúdo, usam-se as classes dos próximos passos.

### Sua vez
`new File("relatorio.txt")` cria o arquivo no disco?

> [!TIP]
> **Resposta: não.** Só cria o **objeto** com o caminho. O arquivo só passa a existir quando alguém escreve nele (Passo 13).

---

## Passo 13: Escrevendo num arquivo

**A ideia:** para escrever, usa-se o `FileWriter` (que escreve no disco) dentro de um `BufferedWriter` (que junta o texto e grava em blocos, mais rápido). O detalhe que **apaga dados sem querer** é o segundo parâmetro do `FileWriter`:
* `new FileWriter("log.txt")` → **apaga** o que havia e começa do zero;
* `new FileWriter("log.txt", true)` → **acrescenta** no fim.

Analogia: um caderno. Sem o `true`, você **arranca todas as folhas** antes de escrever; com o `true`, continua na próxima folha em branco.

```java
1   try (BufferedWriter w = new BufferedWriter(new FileWriter("log.txt"))) {
2       w.write("um");
3       w.newLine();
4       w.write("dois");
5       w.newLine();
6   }
7   try (BufferedWriter w = new BufferedWriter(new FileWriter("log.txt", true))) {
8       w.write("três");
9       w.newLine();
10  }
```

Desmontando a linha 1, de dentro para fora:

| Pedaço | O que faz |
| :--- | :--- |
| `new FileWriter("log.txt")` | abre o arquivo para escrever (apagando o conteúdo) |
| `new BufferedWriter(...)` | "embrulha" o escritor para gravar em blocos e ganhar o `newLine()` |
| `try ( ... )` | fecha sozinho no fim (Passo 11). **Sem fechar, o texto pode nem ser gravado** |

| Linha | Conteúdo do arquivo depois |
| :--- | :--- |
| 1 a 6 | `um`, `dois` |
| 7 a 10 | `um`, `dois`, `três` (o `true` acrescentou) |

Esse código precisa estar num método com `throws IOException` ou dentro de um `try/catch (IOException e)`: as exceções de arquivo são **checadas** (Passo 6).

**Regra:** sem `true`, sobrescreve; com `true`, acrescenta. `newLine()` pula linha. Sempre dentro de `try` com recursos.

### Sua vez
Depois disso tudo, roda um terceiro bloco igual ao da linha 1 (sem `true`) escrevendo só `quatro`. O que fica no arquivo?

> [!TIP]
> **Resposta: só `quatro`.** Sem o `true`, o arquivo é apagado antes de escrever. `um`, `dois` e `três` se perdem.

---

## Passo 14: Lendo um arquivo linha por linha

**A ideia:** para ler, usa-se o `FileReader` dentro de um `BufferedReader`. O método `readLine()` devolve **a próxima linha**, e devolve **`null`** quando o arquivo acaba. Analogia: ler um livro com o dedo, linha por linha, até a página em branco.

Arquivo `nomes.txt` com três linhas: `Ana`, `Bruno`, `Carla`.

```java
1   int cont = 0;
2   try (BufferedReader r = new BufferedReader(new FileReader("nomes.txt"))) {
3       String linha;
4       while ((linha = r.readLine()) != null) {
5           cont++;
6           System.out.println(cont + ": " + linha);
7       }
8   }
```

A linha 4 é a mais estranha, porque faz **duas coisas de uma vez**. Desmontando, de dentro para fora:

| Pedaço | O que faz |
| :--- | :--- |
| `r.readLine()` | lê a próxima linha do arquivo |
| `linha = ...` | guarda o que leu na caixa `linha` |
| `( ... ) != null` | compara **o que foi guardado** com `null` |
| `while` | se não for `null`, entra; se for, o arquivo acabou |

| Volta | `readLine()` devolveu | `cont` | Saída |
| :--- | :--- | :--- | :--- |
| 1ª | "Ana" | 1 | `1: Ana` |
| 2ª | "Bruno" | 2 | `2: Bruno` |
| 3ª | "Carla" | 3 | `3: Carla` |
| 4ª | `null`: acabou | 3 | sai do laço |

Se o arquivo **não existir**, o `new FileReader(...)` lança `FileNotFoundException`.

**Regra:** `while ((linha = r.readLine()) != null)` é o molde da leitura: lê, guarda e confere numa linha só.

### Sua vez
Por que não dá para escrever só `while (r.readLine() != null) { System.out.println(r.readLine()); }`?

> [!TIP]
> **Resposta:** cada `readLine()` **consome** uma linha. Esse código lê uma linha no teste do `while` e **outra** no `println`: imprimiria só uma linha a cada duas (e um `null` no fim, se o número de linhas for ímpar). Por isso a linha lida é **guardada** numa variável.

---

## Passo 15: O atalho moderno, a classe `Files`

**A ideia:** para arquivos pequenos, existe um jeito curto, sem `while`: a classe `Files` lê ou escreve **o arquivo inteiro** de uma vez.

```java
1   Path caminho = Path.of("dados.txt");
2   Files.writeString(caminho, "olá");               // escreve (apaga o anterior)
3   String tudo = Files.readString(caminho);         // lê tudo num texto só
4   List<String> linhas = Files.readAllLines(caminho); // lê numa lista, uma linha por item
```

| Linha | O que faz |
| :--- | :--- |
| 1 | `Path` é a versão moderna do `File`: o caminho |
| 2 | grava o texto |
| 3 | `tudo` vale `"olá"` |
| 4 | uma lista (Módulo 3) com cada linha do arquivo |

**Regra:** `Files` é prático, mas carrega **o arquivo inteiro na memória**. Para arquivos grandes, use o `BufferedReader` do Passo 14.

### Sua vez
Para ler um arquivo de log com 2 GB, qual dos dois você usaria?

> [!TIP]
> **Resposta: o `BufferedReader`, linha por linha.** O `readAllLines` tentaria pôr os 2 GB na memória de uma vez e poderia derrubar o programa com `OutOfMemoryError`.

---

## Passo 16: Salvar objetos em texto (CSV)

**A ideia:** um arquivo só guarda **texto**. Para salvar um objeto, você o transforma numa **linha** com os atributos separados por um símbolo, como `;`. Para carregar, faz o caminho de volta: **corta** a linha (`split`) e **converte** cada pedaço (`Integer.parseInt`, `Double.parseDouble`). Esse formato se chama **CSV**.

```java
1   String linha = "7;Caneta;2.5";
2   String[] partes = linha.split(";");
3   int codigo = Integer.parseInt(partes[0]);
4   String nome = partes[1];
5   double preco = Double.parseDouble(partes[2]);
```

| Linha | O que acontece | Valor |
| :--- | :--- | :--- |
| 2 | `split(";")` corta nos `;` e devolve um vetor de textos | `{"7", "Caneta", "2.5"}` |
| 3 | `"7"` ainda é **texto**; `parseInt` converte para número | `7` |
| 4 | o nome já é texto | `"Caneta"` |
| 5 | converte para `double` | `2.5` |

O caminho de ida (objeto → linha) é só concatenar: `codigo + ";" + nome + ";" + preco`.

E se uma linha do arquivo estiver **estragada**? Ponha o `try` **dentro** do laço, para uma linha ruim não impedir a leitura das outras:

```java
1   while ((linha = r.readLine()) != null) {
2       if (linha.isBlank()) continue;              // pula linha vazia
3       try {
4           String[] p = linha.split(";");
5           double preco = Double.parseDouble(p[2]);
6           soma += preco;
7       } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
8           System.out.println("ignorada: " + linha);
9       }
10  }
```

Com o arquivo `1;Caneta;2.5`, `1;Lápis;abc`, uma linha vazia e `3;Borracha`:

| Linha do arquivo | O que acontece | `soma` |
| :--- | :--- | :--- |
| `1;Caneta;2.5` | tudo certo | 2.5 |
| `1;Lápis;abc` | `parseDouble("abc")`: `NumberFormatException` → `ignorada` | 2.5 |
| (vazia) | `continue` (Módulo 1, Passo 15) | 2.5 |
| `3;Borracha` | só 2 pedaços: `p[2]` não existe → `ArrayIndexOutOfBoundsException` → `ignorada` | 2.5 |

**Regras:** `split` devolve um vetor de **textos**; converta com `parseInt` e `parseDouble`. Texto que não é número lança `NumberFormatException`. Um `try` dentro do laço isola a linha ruim.

### Sua vez
`"10;20;30".split(";")` tem quantas posições? Quanto vale `Integer.parseInt(partes[0]) + 1`? E `partes[0] + 1`?

> [!TIP]
> **Resposta: 3 posições.** `Integer.parseInt("10") + 1` é **11** (conta). Já `partes[0] + 1` é `"10" + 1`, que **cola** os textos: `"101"` (Módulo 1, Passo 6).

---

## Passo 17: Os dois maus hábitos

**A ideia:** tratar exceção é decidir **o que fazer** com o erro. Dois hábitos fazem o contrário:

**1. Engolir a exceção** (o pior de todos):

```java
try {
    operacaoImportante();
} catch (Exception e) {
    // nada aqui
}
```

O erro aconteceu e **ninguém nunca vai saber**. O programa segue com dados errados. No mínimo, mostre a mensagem (`e.getMessage()`) ou repasse o erro.

**2. Usar exceção no lugar de um `if`:**

```java
try {
    return v[indice];
} catch (ArrayIndexOutOfBoundsException e) {
    return -1;
}
```

Era mais simples e mais barato conferir antes: `if (indice >= 0 && indice < v.length)`. Exceção é para o **inesperado**, não para o que um `if` resolve.

**Regras:** nunca deixe um `catch` vazio. Se um `if` evita o erro, use o `if`. Trate a exceção onde você sabe o que fazer com ela.

### Sua vez
Um `NullPointerException` aparece no seu código. É melhor pôr um `try/catch` em volta ou outra coisa?

> [!TIP]
> **Resposta: outra coisa.** `NullPointerException` é sintoma de que alguma caixa ficou vazia sem ninguém conferir. O certo é **descobrir por que ficou `null`** e conferir antes (`if (x != null)`), não esconder o erro com `catch`.

---

## Resumo: as regras do módulo

| # | Regra |
| :--- | :--- |
| 1 | Exceção é erro com o programa rodando; sem tratamento, ele para na linha do erro |
| 2 | Erro no `try` → pula o resto do `try` → roda o `catch` do tipo certo → segue |
| 3 | `finally` roda sempre, até com `return`; `try` sozinho não compila |
| 4 | Só um `catch` roda; do específico para o genérico, senão não compila |
| 5 | O `catch` da mãe pega as filhas; `Error` não se trata |
| 6 | Checada (`Exception`): trate ou declare `throws`. Não checada (`RuntimeException`): opcional |
| 7 | O erro sobe método por método até achar um `catch` |
| 8 | `throw new Tipo("msg")` dispara o erro e encerra o método |
| 9 | `throws` na assinatura avisa que o método repassa o erro |
| 10 | Exceção própria: herda de `Exception` ou `RuntimeException` e chama `super(msg)` |
| 11 | `try (recurso)` fecha sozinho, antes do `catch` |
| 12 | `File` é só o caminho; no Windows, use `/` ou `\\` |
| 13 | `FileWriter` sem `true` apaga; com `true` acrescenta |
| 14 | `while ((linha = r.readLine()) != null)` lê até o fim |
| 15 | `Files` lê tudo de uma vez: só para arquivos pequenos |
| 16 | `split` corta; `parseInt` e `parseDouble` convertem; `try` dentro do laço isola a linha ruim |
| 17 | Nunca `catch` vazio; se um `if` resolve, use o `if` |
