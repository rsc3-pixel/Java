# Lista de Exercícios Prep: Módulo 8 - Simulado da 2ª Prova de POO (52 Questões)

Simulado no **estilo** do prof. Maurício: verdadeiro ou falso, "o que será impresso", "compila ou não" e conceitos. Cobre exceções, threads, o Spring do cadastro de clientes, a 4ª lista, no grupo E variações da prova do período passado e, no grupo F, o formato da AV2 deste período, que é o modelo da prova final. São 52 questões; se o tempo estiver curto, comece pelo grupo F e depois o E. **Todas as saídas e todos os "compila ou não" foram conferidos rodando no JDK 21.**

**Como usar:** responda tudo no papel, **sem rodar nada**, e só depois abra o "Ver resposta" de cada questão. Anote as que errou e releia o passo correspondente do [Passo a passo](../modulo8/passo_a_passo.md) ou da [teoria](../modulo8/teoria.md).

---

## Grupo A: Verdadeiro ou falso (1 a 12)

Para cada afirmação, responda **V** ou **F**.

### 1. Toda exceção em Java é, direta ou indiretamente, uma subclasse de `Throwable`.

> [!TIP]
> **Resposta: V.** `Throwable` é a raiz: abaixo dela ficam `Error` e `Exception`. Só objetos de `Throwable` (ou filhas) podem ser usados com `throw` e `catch`.

### 2. `NullPointerException` é uma exceção checada.

> [!TIP]
> **Resposta: F.** É **não checada**: herda de `RuntimeException`. O compilador não obriga a tratá-la.

### 3. Exceções da família `Error`, como `OutOfMemoryError`, devem ser capturadas e tratadas pelo programador.

> [!TIP]
> **Resposta: F.** `Error` representa erro de **sistema** (falta de memória, bug da JVM). Os slides dizem que não há nada que o programador possa fazer para antecipar e prevenir esses erros.

### 4. Mesmo que mais de um bloco `catch` seja compatível com a exceção lançada, apenas um deles é executado.

> [!TIP]
> **Resposta: V.** Os `catch` são testados de cima para baixo e só o **primeiro** compatível roda. Os outros são ignorados.

### 5. O bloco `finally` não é executado quando o bloco `try` contém um `return`.

> [!TIP]
> **Resposta: F.** Roda sim. O `finally` executa **antes** de o método devolver o valor (questão 15 mostra isso). Ele só não roda com `System.exit()`, morte da thread, exceção dentro do próprio `finally` ou o computador desligado.

### 6. A palavra `throws`, na assinatura de um método, lança a exceção imediatamente.

> [!TIP]
> **Resposta: F.** O `throws` só **avisa** que o método **pode** lançar. Quem lança é o `throw`, no corpo do método, com um objeto: `throw new X();`.

### 7. Uma classe de exceção criada pelo programador precisa obrigatoriamente herdar diretamente de `Exception`.

> [!TIP]
> **Resposta: F.** Pode herdar de qualquer subclasse de `Throwable` (slide 26). O mais comum é `Exception` (checada) ou `RuntimeException` (não checada), e pode ser também uma filha delas, como `IOException`.

### 8. Chamar o método `run()` de um objeto `Thread` diretamente cria uma nova linha de execução.

> [!TIP]
> **Resposta: F.** `run()` chamado direto é só um método comum, executado **na thread atual**. Quem cria a thread nova é o `start()` (questão 20 mostra isso).

### 9. O método `start()` de uma mesma thread pode ser chamado várias vezes.

> [!TIP]
> **Resposta: F.** Uma segunda chamada lança `IllegalThreadStateException`. Uma thread terminada não reinicia; para rodar de novo, crie outro objeto.

### 10. O compilador obriga o programador a tratar ou declarar uma `IOException`.

> [!TIP]
> **Resposta: V.** `IOException` é **checada**: ou `try/catch`, ou `throws` na assinatura. Sem nenhum dos dois, não compila.

### 11. Erros de programação, como acessar um índice fora do array, devem ser tratados com `try/catch`.

> [!TIP]
> **Resposta: F.** Erro de programação se **corrige no código** (trocar o `<= 4` por `< nomes.length`, por exemplo). Tratar com exceção é "falha de projeto", e o slide 32 diz que exceção não deve ser usada para corrigir bug.

### 12. `Thread.sleep()` lança uma exceção checada.

> [!TIP]
> **Resposta: V.** Lança `InterruptedException`, que é checada. Por isso o `sleep` sempre aparece dentro de `try/catch` nas soluções do professor.

---

## Grupo B: O que será impresso? (13 a 21)

Escreva a saída exata de cada trecho.

### 13.
```java
try {
    System.out.print("1 ");
    String s = null;
    s.length();
    System.out.print("2 ");
} catch (NullPointerException e) {
    System.out.print("3 ");
} finally {
    System.out.print("4 ");
}
System.out.println("5");
```

> [!TIP]
> **Resposta: `1 3 4 5`**
>
> `s.length()` em `s == null` lança `NullPointerException`. O `"2 "` **não** é impresso, porque o resto do `try` é abandonado. O `catch` imprime `3`, o `finally` imprime `4`, e como a exceção foi tratada, o programa segue e imprime `5`.

### 14.
```java
static void m() {
    try {
        int[] v = new int[2];
        v[2] = 1;
    } catch (ArithmeticException e) {
        System.out.print("A ");
    } finally {
        System.out.print("B ");
    }
    System.out.print("C ");
}

// no main:
try {
    m();
} catch (RuntimeException e) {
    System.out.print("D ");
}
System.out.println("E");
```

> [!TIP]
> **Resposta: `B D E`**
>
> `v[2]` num array de 2 posições lança `ArrayIndexOutOfBoundsException`. O único `catch` de `m()` é de `ArithmeticException`, que **não combina**. Então: o `finally` roda (`B`), a exceção **continua subindo**, e por isso o `"C "` **não** é impresso. No `main`, `catch (RuntimeException e)` combina (é a classe mãe), imprime `D`, e o programa segue com `E`.
>
> **Pegadinha:** muita gente põe o `C`. Ele só seria impresso se `m()` tivesse tratado a exceção.

### 15.
```java
static int f() {
    try {
        return 1;
    } finally {
        System.out.print("F ");
    }
}

// no main:
System.out.println(f());
```

> [!TIP]
> **Resposta: `F 1`**
>
> Para imprimir, o `println` precisa primeiro do valor de `f()`. Dentro de `f()`, o `return 1` é preparado, mas o `finally` roda **antes** de o método devolver, e imprime `F `. Só então o `1` chega ao `println`.

### 16.
```java
try {
    throw new IllegalArgumentException("idade negativa");
} catch (RuntimeException e) {
    System.out.print("R:" + e.getMessage() + " ");
} catch (Exception e) {
    System.out.print("E ");
}
```

> [!TIP]
> **Resposta: `R:idade negativa`**
>
> `IllegalArgumentException` é filha de `RuntimeException`, então cai no primeiro `catch`. O segundo é ignorado. Repare que a ordem compila: `RuntimeException` é **mais específica** que `Exception`.

### 17.
```java
class MinhaEx extends Exception {
    MinhaEx() { super("padrao"); }
    MinhaEx(String m) { super(m); }
}

static void lanca() throws MinhaEx {
    throw new MinhaEx();
}

// no main:
try {
    lanca();
} catch (MinhaEx e) {
    System.out.println(e.getMessage());
}
```

> [!TIP]
> **Resposta: `padrao`**
>
> `lanca()` usa o construtor **sem argumento**, que repassa a mensagem padrão `"padrao"` com `super(...)`. O `getMessage()` devolve exatamente essa mensagem.

### 18.
```java
try {
    try {
        int z = 0;
        int x = 1 / z;
    } catch (ArithmeticException e) {
        System.out.print("A ");
        throw new IllegalStateException();
    } finally {
        System.out.print("B ");
    }
    System.out.print("X ");
} catch (IllegalStateException e) {
    System.out.print("C ");
}
```

> [!TIP]
> **Resposta: `A B C`**
>
> A divisão lança `ArithmeticException`, o `catch` interno imprime `A` e **lança outra exceção** (`IllegalStateException`). O `finally` interno roda mesmo assim (`B`). Como a nova exceção não foi tratada no bloco interno, o `"X "` **não** é impresso, e ela é capturada pelo `catch` externo (`C`).

### 19.
```java
for (int i = 0; i < 3; i++) {
    try {
        System.out.print(10 / (i - 1) + " ");
    } catch (ArithmeticException e) {
        System.out.print("X ");
    }
}
```

> [!TIP]
> **Resposta: `-10 X 10`**
>
> `i = 0`: `10 / -1 = -10`. `i = 1`: `10 / 0` lança `ArithmeticException`, imprime `X`. `i = 2`: `10 / 1 = 10`. Como o `try` está **dentro** do `for`, a exceção da segunda volta não interrompe o laço: só aquela volta é afetada.
>
> **Compare:** se o `try` estivesse **fora** do `for`, a saída seria `-10 X` e o laço pararia.

### 20. (O `main` declara `throws InterruptedException`.)
```java
Thread t = new Thread(() -> System.out.print(Thread.currentThread().getName() + " "));
t.run();
t.start();
t.join();
```
*Dica: a primeira thread criada pelo programa sem nome recebe o nome padrão `Thread-0`.*

> [!TIP]
> **Resposta: `main Thread-0`**
>
> O mesmo objeto, o mesmo `run()`. Com `t.run()`, quem executa é a própria thread do `main`, por isso imprime `main`. Com `t.start()`, uma thread nova é criada, e ela se chama `Thread-0`. Essa é a prova concreta de que `run()` direto **não cria thread**.

### 21. (O `main` declara `throws InterruptedException`.)
```java
Thread u = new Thread(() -> System.out.print("T "));
u.start();
u.join();
System.out.println("M");
```
A saída é sempre a mesma? E se a linha `u.join();` for apagada?

> [!TIP]
> **Resposta: `T M`, sempre.**
>
> O `join()` faz o `main` esperar `u` terminar antes de imprimir `M`. **Sem o `join()`**, a saída deixa de ser garantida: pode sair `T M` ou `M T`, dependendo de qual thread o sistema operacional executar primeiro. Na prova, a resposta certa para "qual a saída sem o `join`?" é: **não dá para garantir**.

---

## Grupo C: Compila ou não compila? (22 a 33)

Para cada trecho, responda **compila** ou **não compila** e, se não compilar, diga o motivo.

### 22.
```java
void m() {
    throw new Exception("x");
}
```

> [!TIP]
> **Resposta: Não compila.** `Exception` (genérica) é **checada**. O método precisa de `throws Exception` ou de um `try/catch`. Erro: *unreported exception Exception; must be caught or declared to be thrown*.

### 23.
```java
void m() {
    throw new RuntimeException("x");
}
```

> [!TIP]
> **Resposta: Compila.** `RuntimeException` é **não checada**: ninguém obriga a declarar.

### 24.
```java
try {
    new FileReader("a.txt");     // pode lançar FileNotFoundException
} catch (Exception e) {
} catch (IOException e) {
}
```

> [!TIP]
> **Resposta: Não compila.** `catch (Exception e)` já captura tudo, então o `catch (IOException e)` logo abaixo é **inalcançável**. Erro: *exception IOException has already been caught*. Na ordem inversa (específico primeiro), compilaria.

### 25.
```java
try {
    System.out.println("oi");
} finally {
    System.out.println("fim");
}
```

> [!TIP]
> **Resposta: Compila.** `try` com `finally` e **sem** `catch` é válido. O que não pode é `try` sozinho (questão 33).

### 26.
```java
public static void main(String[] args) {
    Thread.sleep(100);
}
```

> [!TIP]
> **Resposta: Não compila.** `Thread.sleep` lança `InterruptedException` (checada), e o `main` não trata nem declara. Para corrigir: `try/catch` ou `main(String[] args) throws InterruptedException`.

### 27.
```java
class Pai   { void m() throws IOException { } }
class Filho extends Pai { void m() throws FileNotFoundException { } }
```

> [!TIP]
> **Resposta: Compila.** `FileNotFoundException` é **filha** de `IOException`: o filho promete um problema **mais específico**, que o `catch (IOException)` de quem usa o pai continua cobrindo.

### 28.
```java
class Pai   { void m() throws IOException { } }
class Filho extends Pai { void m() throws Exception { } }
```

> [!TIP]
> **Resposta: Não compila.** `Exception` é **mais genérica** que `IOException`. Quem chama através de uma variável `Pai` só se preparou para `IOException`. Erro: *m() in Filho cannot override m() in Pai*.

### 29.
```java
abstract class Mercadoria { abstract double precoAVista(); }
// em outro método:
Mercadoria m = new Mercadoria();
```

> [!TIP]
> **Resposta: Não compila.** Classe abstrata **não pode ser instanciada**. Erro: *Mercadoria is abstract; cannot be instantiated*. Ela só pode ser usada como tipo de variável, apontando para um filho concreto: `Mercadoria m = new Celular(...);`.

### 30.
```java
class Tarefa implements Runnable {
    public void run() throws InterruptedException {
        Thread.sleep(10);
    }
}
```

> [!TIP]
> **Resposta: Não compila.** O `run()` de `Runnable` **não declara nenhuma exceção**, e a sobrescrita não pode prometer mais que o original (é a mesma regra da questão 28). Erro: *run() in Tarefa cannot implement run() in Runnable*. Por isso o `sleep` dentro do `run()` sempre vai num `try/catch`.

### 31.
```java
try {
    int x = 1;
} catch (IOException e) {
}
```

> [!TIP]
> **Resposta: Não compila.** `IOException` é checada, e nada dentro do `try` pode lançá-la. O compilador recusa um `catch` impossível. Erro: *exception IOException is never thrown in body of corresponding try statement*. (Com `catch (Exception e)` compilaria, porque `Exception` também cobre as não checadas.)

### 32.
```java
abstract class Mercadoria { abstract double precoAVista(); }
class Celular extends Mercadoria { }
```

> [!TIP]
> **Resposta: Não compila.** `Celular` é concreta (não é `abstract`), então é **obrigada** a implementar `precoAVista()`. Erro: *Celular is not abstract and does not override abstract method precoAVista()*.

### 33.
```java
try {
    int x = 1;
}
```

> [!TIP]
> **Resposta: Não compila.** `try` precisa de pelo menos um `catch` ou um `finally`. Erro: *'try' without 'catch', 'finally' or resource declarations*.

---

## Grupo D: Múltipla escolha (34 a 40)

### 34. Um método `setIdade(int idade)` recebe um valor negativo. Seguindo as recomendações do professor, qual exceção ele deve lançar?
*   a) `Exception`
*   b) `IllegalArgumentException`
*   c) `Error`
*   d) Uma exceção nova criada só para isso, `IdadeNegativaException`, herdando de `Exception`

> [!TIP]
> **Resposta: b.** Validação de parâmetro é caso de exceção **não checada**, e `IllegalArgumentException` já existe e diz exatamente o que aconteceu. A letra d contraria o slide 32: não crie exceção nova quando já existe uma que transmite a mesma mensagem. A letra c é para erro de sistema, e a letra a obrigaria todo mundo que chama o setter a tratar a exceção sem necessidade.

### 35. Em `public interface ClienteRepository extends JpaRepository<Cliente, Long>`, o `Long` representa:
*   a) A quantidade máxima de registros da tabela
*   b) O tipo do atributo anotado com `@Id` na entidade `Cliente`
*   c) O tipo de retorno do método `findAll()`
*   d) A versão do banco de dados

> [!TIP]
> **Resposta: b.** `JpaRepository<Entidade, TipoDoId>`. Como o `id` do `Cliente` é `Long`, o segundo parâmetro é `Long`. É por isso que `findById` e `deleteById` recebem um `Long`.

### 36. No cadastro de clientes do professor, o mesmo endpoint `/salvar` serve tanto para cadastrar quanto para alterar um cliente. Por quê?
*   a) Porque o `@PostMapping` sempre apaga o registro antigo antes de inserir
*   b) Porque o método `save()` do repositório insere quando o id é nulo e atualiza quando o id já existe, e o formulário envia o id num campo oculto
*   c) Porque o H2 não permite `UPDATE`
*   d) Porque o `@Valid` decide se é inserção ou alteração

> [!TIP]
> **Resposta: b.** O `save()` decide sozinho: id `null` vira `INSERT`, id preenchido vira `UPDATE`. O `<input type="hidden" name="id">` do formulário de edição leva o id junto, e assim a mesma rota serve para os dois casos.

### 37. Um método de um `@Controller` termina com `return "clientes";`. O que acontece?
*   a) O texto "clientes" é enviado ao navegador como JSON
*   b) O Spring renderiza a página `templates/clientes.html` (Thymeleaf)
*   c) O navegador é redirecionado para a URL `/clientes`
*   d) O Spring busca no banco a tabela `clientes`

> [!TIP]
> **Resposta: b.** Num `@Controller`, a `String` devolvida é o **nome da view**. O Thymeleaf procura `src/main/resources/templates/clientes.html`. A letra c seria `return "redirect:/clientes";`, e a letra a seria o comportamento de um `@RestController`.

### 38. Três threads adicionam o próprio nome na mesma `static List<String> podio`. Para que serve o `synchronized` em volta do `podio.add(nome)`?
*   a) Para que as threads terminem na ordem em que foram iniciadas
*   b) Para que só uma thread por vez execute o `add`, evitando que operações simultâneas corrompam a lista
*   c) Para que o `main` espere as threads terminarem
*   d) Para que a lista deixe de ser compartilhada

> [!TIP]
> **Resposta: b.** O `synchronized` garante que só **uma** thread por vez execute o bloco. Ele não define a ordem de chegada (a), não faz ninguém esperar o fim das threads, que é o papel do `join` (c), e não muda o fato de a lista ser compartilhada (d); ele só protege o acesso a ela.

### 39. No *Jungle Hunt 4K*, a classe principal é declarada como `public class a extends Applet implements Runnable`. Por que ela implementa `Runnable` em vez de herdar de `Thread`?
*   a) Porque `Runnable` é mais rápido que `Thread`
*   b) Porque `Thread` não tem o método `run()`
*   c) Porque a classe já herda de `Applet`, e Java não permite herdar de duas classes
*   d) Porque applets não podem usar threads

> [!TIP]
> **Resposta: c.** Java tem herança **simples**: uma classe só pode ter uma mãe direta. Como `a` já herda de `Applet`, a única forma de rodar o *game loop* numa thread é implementar `Runnable` e fazer `new Thread(this).start()`.

### 40. Sobre a 4ª lista (EletricShop), qual afirmação é **correta**?
*   a) `Celular` pode deixar de implementar `precoAVista()`, já que não tem atributos novos
*   b) `Celular` acessa `preco` diretamente, porque herda os atributos `private` de `Mercadoria`
*   c) No `Carrinho`, a chamada `m.precoAVista()` num item do `ArrayList<Mercadoria>` executa a versão do objeto real (Celular ou Computador)
*   d) É possível criar `new Mercadoria(...)` desde que se passem todos os parâmetros

> [!TIP]
> **Resposta: c.** É polimorfismo: o tipo da variável é `Mercadoria`, mas o método executado é o do **objeto real**. A letra a está errada porque o método abstrato obriga a implementação, independentemente de atributos novos. A letra b está errada porque atributos `private` não são acessíveis no filho (por isso a fórmula usa `getPreco()`). A letra d está errada porque classe abstrata não se instancia, com ou sem parâmetros.

---

## Grupo E: No formato da prova do período passado (41 a 48)

Variações das questões da prova passada, resolvida na [teoria, Passo 11](../modulo8/teoria.md). Para as questões 42 a 44, use estas linhas de base:

```java
class TransporteException extends Exception { }
class OnibusException extends TransporteException { }

abstract class Veiculo {
    abstract void iniciar() throws OnibusException;
}
// e um main com:
int x = 0, y = 0, z = 0;
Carro c = new Carro();
try {
    c.iniciar();
    x++;
} catch (TransporteException e) {
    y++;
} finally {
    z++;
}
```

### 41. V ou F: um método `private` da classe pai pode ser sobrescrito pela classe filha.

> [!TIP]
> **Resposta: F.** Método `private` **não é herdado**, então não existe sobrescrita. Se o filho escrever um método com o mesmo nome, é um método **novo**. Por isso, na questão 03 da prova passada, o `run()` do pai chama o `inicio()` do próprio pai.

### 42. Se a classe `Carro` for:
```java
public class Carro extends Veiculo {
    void iniciar() throws OnibusException {
        throw new OnibusException();
    }
}
```
O código compila? Se sim, quanto valem X, Y e Z no final?

> [!TIP]
> **Resposta: Compila. X = 0, Y = 1, Z = 1.**
>
> `OnibusException` é exatamente o que o pai declara, então a sobrescrita é válida. A linha `c.iniciar()` lança, e o `x++` logo abaixo é **pulado**. O `catch (TransporteException e)` pega a `OnibusException`, porque a filha **é uma** `TransporteException`, e faz `y++`. O `finally` roda sempre: `z++`.

### 43. Se a classe `Carro` for:
```java
public class Carro extends Veiculo {
    void iniciar() { }
}
```
O código compila? Se sim, quanto valem X, Y e Z? Se não, onde está o erro?

> [!TIP]
> **Resposta: Não compila. O erro está na linha do `catch`.**
>
> A sobrescrita em si é válida (o filho pode lançar **menos**, inclusive nada). O problema é outro: a variável `c` é do tipo `Carro`, e o `iniciar()` de `Carro` não declara nenhuma exceção. Então o compilador sabe que o `try` **nunca** lança `TransporteException`, e um `catch` de exceção **checada** impossível é proibido. Erro: *exception TransporteException is never thrown in body of corresponding try statement*.

### 44. Mesma classe `Carro` da questão 43, mas com a linha `Carro c = new Carro();` trocada por `Veiculo c = new Carro();`. Compila? Se sim, quanto valem X, Y e Z?

> [!TIP]
> **Resposta: Compila. X = 1, Y = 0, Z = 1.**
>
> Agora a variável é do tipo `Veiculo`, cujo `iniciar()` **declara** `OnibusException`. Para o compilador, o `try` pode lançar, e o `catch` é permitido. Na execução, quem roda é o `iniciar()` do `Carro`, que não lança nada: o `x++` roda, o `catch` não roda, o `finally` roda.
>
> **O recado das questões 43 e 44:** o **tipo da variável** decide o que compila; o **objeto real** decide o que roda.

### 45. Na questão 03 da prova passada (`Processo` e `ProcessoFilho`), troque o modificador dos **dois** métodos `inicio()` de `private` para `protected`. O que será impresso?

> [!TIP]
> **Resposta: `Processo novo iniciando`.**
>
> Com `protected`, o `inicio()` passa a ser herdado e sobrescrito de verdade. Os dois métodos seguem o objeto real (`ProcessoFilho`).

### 46. Ainda na questão 03 original (com `private`), troque `p.start();` por `p.run();`. O que será impresso, e em qual thread o código roda?

> [!TIP]
> **Resposta: `Processo original iniciando`, tudo na thread `main`.**
>
> O `run()` chamado direto é um método comum: imprime a mesma coisa, mas **não cria thread nova**. A saída igual engana; a diferença está em quem executa.

### 47. Marque **todas** as corretas:
*   a) O bloco `finally` é executado mesmo quando o `try` contém um `return`.
*   b) A anotação `@Override` faz o compilador verificar se o método realmente sobrescreve um método da classe pai.
*   c) O método `join()` faz a thread que o chama esperar o término da outra thread.
*   d) Uma exceção que herda de `RuntimeException` precisa ser declarada com `throws`.
*   e) Um sistema `Vendas` do site `www.lojaonline.com.br` deve ficar no pacote `br.com.lojaonline.vendas`.

> [!TIP]
> **Resposta: a, b, c, e.**
>
> a) V: o `finally` roda antes de o método devolver o valor.
>
> b) V: se o método não sobrescrever nada (nome errado, parâmetro diferente), o compilador acusa erro.
>
> c) V: é o "juiz na linha de chegada".
>
> d) **F**: `RuntimeException` e filhas são **não checadas**; declarar é opcional.
>
> e) V: `www` sai e a ordem inverte, então `.br` vem primeiro: `br.com.lojaonline`, mais o projeto `vendas`.

### 48. O construtor abaixo compila? Por quê?
```java
public Livro(String titulo) {
    this.titulo = titulo;
    this(titulo, 0);
}
```

> [!TIP]
> **Resposta: Não compila.** `this(...)` (e também `super(...)`) só pode ser a **primeira linha** do construtor. Erro: *call to this must be first statement in constructor*. O certo é ter só o `this(titulo, 0);`; quem atribui o título é o outro construtor.

---

## Grupo F: No formato da AV2, o modelo da prova final (49 a 52)

O professor avisou que a prova final segue o estilo da AV2 deste período (resolvida na [teoria, Passo 13](../modulo8/teoria.md)): criar uma classe, analisar um código e conteúdo aplicado. Estas quatro questões repetem os quatro formatos dela. Use esta classe de base nas questões 49 e 50:

```java
1   class SaldoInsuficienteException extends Exception {
2       public SaldoInsuficienteException(String msg) { super(msg); }
3   }
4
5   public class Conta {
6       public static void sacar(double saldo, double valor) throws SaldoInsuficienteException {
7           if (valor > saldo) {
8               throw new SaldoInsuficienteException("Saldo insuficiente");
9           }
10          System.out.print("Saque realizado ");
11      }
12
13      public static void main(String[] args) {
14          try {
15              sacar(100, 200);
16          } catch (SaldoInsuficienteException e) {
17              System.out.print(e.getMessage());
18          }
19      }
20  }
```

### 49. Mudando **só** a linha 1 para `class SaldoInsuficienteException extends RuntimeException {`, o que acontece ao compilar e executar?
*   A) Imprime na tela: Saldo insuficiente
*   B) Imprime na tela: Saque realizado
*   C) Imprime na tela: Saque realizado Saldo insuficiente
*   D) O código compila, mas lança uma exceção não tratada em tempo de execução
*   E) Nada será impresso
*   F) O código dará erro de compilação

> [!TIP]
> **Resposta: A.** Agora a exceção é **não checada**. O `throws` da linha 6 continua permitido (é só um aviso opcional), e o `catch` da linha 16 também: não checadas sempre podem aparecer, então o compilador não reclama. Na execução, 200 > 100, a linha 8 lança, a linha 10 é pulada e o `catch` imprime `Saldo insuficiente` (conferido no JDK).

### 50. Voltando à classe original (com `extends Exception` e o `throws` da linha 6), troque a linha 15 por `sacar(300, 200);`. O que acontece?
*   A) Imprime na tela: Saldo insuficiente
*   B) Imprime na tela: Saque realizado
*   C) Imprime na tela: Saque realizado Saldo insuficiente
*   D) O código compila, mas lança uma exceção não tratada em tempo de execução
*   E) Nada será impresso
*   F) O código dará erro de compilação

> [!TIP]
> **Resposta: B.** Compila: a linha 6 avisa a checada e o `main` a trata. Na execução, 200 **não** é maior que 300, então o `if` é pulado, nada é lançado, a linha 10 imprime `Saque realizado ` e o `catch` não roda (conferido no JDK). Compare com a AV2: lá a linha 6 não tinha o `throws`, e o código nem compilava.

### 51. Analise as afirmativas e marque a opção correta:
( ) `Thread.sleep(500)` pausa a thread que está executando aquela linha, mesmo que seja escrito como `outra.sleep(500)`.

( ) Chamar `setPriority(10)` numa thread garante que ela termine antes das outras.

( ) Chamar `start()` duas vezes no mesmo objeto lança `IllegalThreadStateException`.

*   A) V, V, V
*   B) V, V, F
*   C) V, F, V
*   D) V, F, F
*   E) F, V, V
*   F) F, V, F
*   G) F, F, V
*   H) F, F, F

> [!TIP]
> **Resposta: C (V, F, V).** O `sleep` é `static`: o objeto antes do ponto não importa, e quem dorme é a thread atual (conferido: o `main` ficou parado). A prioridade é só uma **sugestão** ao sistema operacional, e "garante" é palavra absoluta. E uma thread terminada não recomeça: o segundo `start()` lança `IllegalThreadStateException` (conferido).

### 52. Marque **apenas** as alternativas corretas:
*   A) A anotação `@Service` é uma especialização da anotação `@Component`.
*   B) Toda classe com `@Entity` precisa de um atributo com `@Id`; sem ele, a aplicação não sobe.
*   C) Em `JpaRepository<Curso, Long>`, o `Long` é o tipo da chave primária da entidade.
*   D) Sem a anotação `@Table`, o projeto não compila.
*   E) Para rodar uma aplicação web, o Spring Boot exige um servidor Tomcat instalado à parte.

> [!TIP]
> **Resposta: A, B e C.**
>
> A) V: `@Service` é marcada com `@Component`, como `@Controller` e `@Repository` (conferido por reflexão).
>
> B) V: sem `@Id`, o Hibernate recusa a entidade na subida: *Entity ... has no identifier (every '@Entity' class must declare or inherit at least one '@Id' ...)* (conferido).
>
> C) V: o primeiro tipo é a entidade, o segundo é o tipo do `@Id`, e precisa ser classe (`Long`, nunca `long`).
>
> D) F: `@Table` é opcional; sem ela, a tabela leva o nome da classe (conferido: `create table produto`).
>
> E) F: o Tomcat vem **embutido** no Spring Boot.
