# Módulo 8: Revisão para a 2ª Prova de POO (Exceções e Threads)

Este módulo existe para a **segunda prova** de POO do prof. Maurício Braga. Ele cobre o material que o professor passou depois da primeira prova: os slides de **Exceções**, os **Exercícios de exceções** (Cliente e Pilha), os slides de **Threads**, o exemplo **cadastro de clientes com Spring Boot e JPA** e a **4ª Lista** (EletricShop). O código do jogo *Jungle Hunt 4K* que ele mostrou também está aqui, porque é um bom exemplo de thread em código real.

Diferente do Módulo 7, este aqui **ensina** a matéria do começo, sem pressupor que você leu outro módulo. Threads não aparecem em nenhum outro lugar do curso.

> [!IMPORTANT]
> **Se esta teoria parecer densa demais, comece pelo [Passo a passo](../modulo8/passo_a_passo.md).** Ele ensina a mesma matéria uma ideia por vez, acompanhando o código linha por linha, com um exercício curto e a resposta em cada passo.

> [!TIP]
> **Ordem sugerida para o dia da prova:**
> 1. Seções 1 a 9 (exceções), que são o grosso da prova.
> 2. Rode o [Exemplo 1](../modulo8/Exemplo1.java) **tentando prever a saída antes**.
> 3. Faça o [Desafio 1](../modulo8/Exercicio1.java) (a Pilha) sem olhar a solução do professor.
> 4. Seções 10 a 14 (threads), depois o [Exemplo 2](../modulo8/Exemplo2.java) e o [Desafio 2](../modulo8/Exercicio2.java).
> 5. **Seções 17 e 18: a prova do período passado resolvida e o que volta da 1ª prova.** Se o tempo estiver curto, comece por elas.
> 6. Seções 15 e 16 (Spring e 4ª lista), mais leves.
> 7. Termine com o [Simulado](../modulo8/lista_exercicios_prep.md), no papel, principalmente o grupo E.

---

## 1. O que é uma exceção

Uma exceção é um **objeto** que representa um problema que aconteceu durante a execução. Quando algo dá errado, o Java (ou você) **cria** esse objeto e o **lança**. A partir daí, o fluxo normal do programa para, e o Java sai procurando alguém que saiba lidar com aquele problema.

**Analogia:** pense num alarme de incêndio num prédio. Quando o alarme dispara num andar (o `throw`), o trabalho daquele andar para na hora. O alarme sobe pelo prédio procurando um brigadista (um `catch`). Se algum andar tem brigadista, ele resolve, e o prédio segue funcionando. Se ninguém resolve até o térreo (o `main`), o prédio é evacuado: o programa morre e imprime aquela mensagem vermelha, o **stack trace**.

```
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
    at Teste.main(Teste.java:14)
```

Leia o stack trace de cima para baixo: **qual exceção**, **qual mensagem**, e **em que linha** ela nasceu.

### Os três tipos de erro (slides 3 a 6)

| Tipo | Quem causa | O que fazer | Exemplo |
| :--- | :--- | :--- | :--- |
| **Programação** | O programador | **Corrigir o código.** Tratar com exceção é "falha de projeto" | Acessar índice fora do array |
| **Execução ou ambiente** | O usuário ou o ambiente | **Antecipar e tratar** com código | Abrir arquivo que não existe, queda da rede |
| **Sistema** | Hardware ou JVM | Nada; não dá para prevenir | Falta de memória, bug da JVM |

> [!IMPORTANT]
> O ponto que mais cai: **erro de programação se corrige, não se trata.** Se o seu `for` estoura o array, o certo é consertar a condição do `for`, e não envolver tudo num `try/catch`. O slide 32 repete: "exceções não devem ser usadas para controle de fluxo (quebra de laço) nem para corrigir bugs".

---

## 2. A árvore de exceções (slide 8)

Toda exceção é uma classe, e todas descendem de `Throwable` ("coisa que pode ser lançada"):

```
Throwable
├── Error                         erro de SISTEMA: não se trata
│   └── VirtualMachineError
│       ├── StackOverflowError    recursão infinita
│       └── OutOfMemoryError      acabou a memória
└── Exception                     erros de programação e de ambiente
    ├── RuntimeException          NÃO CHECADAS
    │   ├── ArithmeticException            divisão inteira por zero
    │   ├── NullPointerException           chamar método em null
    │   ├── IndexOutOfBoundsException
    │   │   └── ArrayIndexOutOfBoundsException
    │   ├── IllegalArgumentException       parâmetro inválido
    │   └── ClassCastException             cast impossível
    └── IOException               CHECADAS (tudo que não é Runtime)
        ├── EOFException
        └── FileNotFoundException
```

Como é herança, vale tudo o que você já sabe de polimorfismo: uma `FileNotFoundException` **é uma** `IOException`, que **é uma** `Exception`. Isso importa no `catch`, como vamos ver na seção 4.

---

## 3. Checadas contra não checadas (slide 21)

Esta é a divisão que mais cai na prova.

| | **Checadas** | **Não checadas** |
| :--- | :--- | :--- |
| Quem são | `Exception` e filhas, **menos** `RuntimeException` | `RuntimeException` e filhas (e os `Error`) |
| O compilador cobra? | **Sim.** Você é obrigado a tratar (`try/catch`) **ou** declarar (`throws`) | **Não.** Trate se quiser |
| Se ignorar | **Não compila** | Compila; se acontecer, o programa morre |
| Exemplos | `IOException`, `InterruptedException`, `FileNotFoundException` | `NullPointerException`, `ArithmeticException`, `IllegalArgumentException` |

**Analogia:** a exceção checada é o remédio de receita controlada: a farmácia (o compilador) não deixa sair sem a receita assinada (o `try/catch` ou o `throws`). A não checada é o remédio de balcão: ninguém confere na hora, mas se você tomar errado, o problema aparece depois.

```java
void ler() {
    throw new IOException("falhou");          // NÃO COMPILA: checada sem tratar nem declarar
}

void ler() throws IOException {
    throw new IOException("falhou");          // compila: declarou
}

void validar() {
    throw new IllegalArgumentException("x");  // compila: não checada, ninguém cobra
}
```

> [!NOTE]
> Por que existe essa divisão? Porque as checadas são problemas que **podem acontecer mesmo com o código certo** (o arquivo sumiu, a rede caiu), então o Java obriga você a pensar neles. As não checadas costumam ser **bug** (passar null, dividir por zero), e a solução é corrigir o código, não encher tudo de `try/catch`.

---

## 4. `try`, `catch` e `finally` (slides 12 a 17)

```java
try {
    // código que pode lançar exceção
} catch (TipoDaExcecao1 e) {
    // roda se TipoDaExcecao1 (ou uma filha dela) for lançada
} catch (TipoDaExcecao2 e) {
    // roda se TipoDaExcecao2 for lançada
} finally {
    // roda (quase) sempre, com erro ou sem erro
}
// continuação do código
```

### O fluxo, passo a passo

1. O `try` executa linha por linha.
2. **Se nenhuma exceção acontecer:** todos os `catch` são pulados, o `finally` roda e o código segue depois do bloco.
3. **Se uma exceção acontecer numa linha:** o **resto do `try` é abandonado** (as linhas depois dela não rodam). O Java testa os `catch` **de cima para baixo** e executa o **primeiro** cujo tipo combine. Depois roda o `finally` e segue depois do bloco.
4. **Se nenhum `catch` combinar:** o `finally` roda **mesmo assim**, e a exceção continua subindo para quem chamou o método.

**Analogia:** os `catch` são uma fila de seguranças, cada um treinado para um tipo de problema. O problema passa pela fila e é resolvido pelo **primeiro** que souber lidar com ele. Os seguintes nem ficam sabendo.

### Regras que caem

*   **Só um `catch` executa**, mesmo que vários sirvam (slide 16).
*   **O mais específico vem primeiro** (slide 16). Se o genérico vier antes, o específico fica inalcançável, e isso é **erro de compilação**:

    ```java
    try { ... }
    catch (Exception e) { ... }
    catch (ArithmeticException e) { ... }   // NÃO COMPILA: "has already been caught"
    ```

    Na ordem certa (`ArithmeticException` primeiro, `Exception` depois), compila.
*   Um `catch` de **exceção checada que o `try` nunca lança** também não compila. Por exemplo, um `catch (IOException e)` em volta de um `System.out.println`. (`catch (Exception e)` é a exceção à regra: sempre compila, porque `Exception` inclui as `RuntimeException`.)
*   O `try` precisa de pelo menos um `catch` **ou** um `finally`. `try` sozinho não compila. `try` + `finally` sem `catch` compila.

### O `finally` (slide 15)

É o bloco da "limpeza garantida": fechar arquivo, fechar conexão, liberar recurso. Ele roda:

*   quando o `try` termina normalmente;
*   quando um `catch` tratou a exceção;
*   quando **nenhum** `catch` tratou (roda, e depois a exceção continua subindo);
*   **até quando o `try` ou o `catch` tem `return`**: o `finally` roda antes de o método realmente devolver o valor.

Ele **não** roda só em quatro casos (slide 15):
1. Uma exceção não tratada **dentro do próprio `finally`** (ele para no meio);
2. Morte da thread;
3. `System.exit()`;
4. O computador desligar.

> [!WARNING]
> **Pegadinha clássica:** "o `finally` não roda se o `try` tem `return`". **Falso.** Ele roda sim. O [Exemplo 1](../modulo8/Exemplo1.java), bloco 3, mostra isso rodando.

### Os dois exemplos dos slides, explicados

**Slide 9:** o `while (i < 4)` percorre um array de **3** nomes. Imprime `James Kirk`, `Spock`, `Leonard McCoy` e, quando `i` vale 3, estoura com `ArrayIndexOutOfBoundsException: 3`. Os índices válidos vão de **0 a 2**. Esse é um **erro de programação**: o certo é trocar o 4 por `nomes.length`, e não pôr `try/catch`.

**Slide 14:** `x` vale de 0 a 4 e `y` de 0 a 9 (sorteados), e `z` tem 5 posições.
*   Se `x == 0`: a linha `y/x` lança `ArithmeticException`. A **segunda linha do `try` nem roda**. Imprime "Problema Aritmético ...".
*   Se `x != 0` e `y >= 5`: a primeira linha imprime, e `z[y]` lança `ArrayIndexOutOfBoundsException`. Imprime "Problema no Índice ...".
*   Se `x != 0` e `y < 5`: as duas linhas imprimem, nenhum `catch` roda.
*   **Em todos os casos**, "prosseguindo normalmente" é impresso, porque a exceção foi tratada e o programa seguiu.

---

## 5. `throw` contra `throws` (slides 18 a 20)

Os dois nomes são parecidos, mas fazem coisas opostas:

| | `throw` | `throws` |
| :--- | :--- | :--- |
| O que faz | **Lança** uma exceção **agora** | **Avisa** que o método **pode** lançar |
| Onde fica | **Dentro** do corpo do método | Na **assinatura**, depois dos parâmetros |
| Vem acompanhado de | **Um objeto**: `throw new X("msg");` | **Tipos**, separados por vírgula: `throws X, Y` |

```java
public void metodoTeste() throws MalformedURLException, EOFException {  // throws: AVISA
    URL url = new URL(enderecoURL);                // este construtor pode lançar MalformedURLException
    if (!terminado) {
        throw new EOFException("Conteúdo de arquivo inválido");   // throw: LANÇA
    }
}
```

**Analogia:** o `throws` é a placa na porta da fábrica dizendo "aqui dentro pode haver risco químico". O `throw` é o vazamento acontecendo de fato. A placa avisa quem entra (quem **chama** o método) para vir preparado.

### Passar a exceção adiante (slide 11)

Quando um código pode lançar uma exceção checada, você tem **duas opções**:
1. **Capturar e tratar** ali mesmo com `try/catch`;
2. **Passar adiante** com `throws`, e então quem chamou o seu método passa a ter as mesmas duas opções.

Se ninguém tratar até o `main`, e o `main` também declarar `throws`, o programa morre com o stack trace.

---

## 6. Sobrescrita e `throws` (slides 22 a 25)

Quando uma subclasse sobrescreve um método, ela **não pode prometer problemas maiores** que o método original. Se a classe pai tem:

```java
public class BaseClass {
    public void metodo() throws IOException { }
}
```

| Sobrescrita na subclasse | Compila? | Por quê |
| :--- | :--- | :--- |
| `void metodo() throws IOException` | ✅ | a mesma exceção |
| `void metodo()` | ✅ | promete **menos** (nenhuma) |
| `void metodo() throws EOFException, MalformedURLException` | ✅ | as duas são **filhas** de `IOException` |
| `void metodo() throws IOException, IllegalAccessException` | ❌ | `IllegalAccessException` é checada e **não é** filha de `IOException` |
| `void metodo() throws Exception` | ❌ | `Exception` é **mais genérica** que `IOException` |

**Por que essa regra existe?** Por causa do polimorfismo. Imagine:

```java
BaseClass b = new NaoCompilaDois();   // a variável é do tipo pai
try {
    b.metodo();
} catch (IOException e) { ... }       // quem chamou só se preparou para IOException
```

Quem escreveu esse `try` olhou para `BaseClass` e se preparou para `IOException`. Se o objeto real pudesse lançar uma `Exception` genérica, ela escaparia do `catch` sem ninguém esperar. A regra garante que **o filho nunca surpreende quem confiou no contrato do pai**.

**Analogia:** o pai assinou um contrato dizendo "posso atrasar a entrega". O filho que assume o contrato pode dizer "posso atrasar" ou "nunca atraso", mas não pode dizer "posso atrasar e também posso sumir com a carga".

> [!NOTE]
> A regra vale para exceções **checadas**. Uma `RuntimeException` (como `IllegalArgumentException`) pode aparecer no `throws` do filho à vontade, porque ninguém é obrigado a tratá-la mesmo. O slide não menciona isso; use só se a questão perguntar especificamente sobre não checadas.

---

## 7. Criando a sua própria exceção (slides 26 a 29)

Quando nenhuma exceção pronta descreve bem o problema, você cria uma. A receita do professor tem três partes:

1. **Herdar** de `Exception` (vira **checada**) ou de `RuntimeException` (vira **não checada**). O professor sempre usa `Exception`.
2. Um construtor **sem argumentos**, com uma mensagem padrão.
3. Um construtor que **recebe a mensagem**, para quem quiser detalhar.

```java
class DivisaoPorZeroException extends Exception {     // extends Exception → checada

    public DivisaoPorZeroException() {
        super("Tentativa de divisão por zero.");       // mensagem padrão vai para Exception
    }

    public DivisaoPorZeroException(String mensagem) {
        super(mensagem);                               // mensagem de quem lançou
    }
}
```

O `super(mensagem)` entrega a mensagem para a classe `Exception`, que a guarda. Depois, quem capturar pega de volta com `e.getMessage()`.

Usando:

```java
public static int divisaoInteira(int numerador, int denominador)
        throws DivisaoPorZeroException {               // é checada: precisa declarar
    if (denominador == 0)
        throw new DivisaoPorZeroException("Divisão por zero!");
    return numerador / denominador;
}
```

E quem chama **é obrigado** a tratar:

```java
try {
    System.out.println(divisaoInteira(10, 0));
} catch (DivisaoPorZeroException e) {
    System.out.println("Erro: " + e.getMessage());     // Erro: Divisão por zero!
}
```

### O que você consegue tirar do objeto da exceção

| Método | Devolve |
| :--- | :--- |
| `e.getMessage()` | só a mensagem: `Divisão por zero!` |
| `e.toString()` (ou `"..." + e`) | o nome completo da classe (com o pacote) + a mensagem: `modulo8.DivisaoPorZeroException: Divisão por zero!` |
| `e.printStackTrace()` | imprime o caminho completo (classe, mensagem e as linhas) |

No slide 14, `"Problema Aritmético " + e` usa o `toString()`, então imprime `Problema Aritmético java.lang.ArithmeticException: / by zero`.

---

## 8. Quando usar cada tipo (slides 30 a 32)

O slide 30 pergunta: **"que exceções devem ser lançadas por um método, checadas ou não checadas?"** A resposta do slide 31:

| Situação | Tipo | Exemplo |
| :--- | :--- | :--- |
| **Validar parâmetro** (uso correto do método) | **Não checada** | `IllegalArgumentException` no setter |
| **Regra de negócio** | **Checada** | `PilhaCheiaException`, `SaldoInsuficienteException` |
| **Problema de ambiente** (banco, rede) | **Checada** | `IOException`, `SQLException` |

E as duas regras do "Lembre-se" (slide 32):
1. **Não use exceção para controle de fluxo.** Nada de `try/catch` para sair de um `for` ou para esconder bug.
2. **Não crie exceção nova se já existe uma pronta** que diz a mesma coisa. Para parâmetro errado, já existem `NullPointerException`, `IllegalArgumentException` e `UnsupportedOperationException`.

---

## 9. Validação no setter: o molde do `Cliente` e do `Produto`

Este é o exercício que o professor repetiu nos slides, na lista de exercícios **e** na 4ª lista (questão 6, `Produto`). A chance de cair alguma versão dele é alta.

```java
class Cliente {
    private int codigo;           // encapsulamento: tudo private
    private String nome;
    private String cpf;

    public Cliente(int codigo, String nome, String cpf) {
        setCodigo(codigo);        // o construtor CHAMA os setters...
        setNome(nome);            // ...e assim a validação fica escrita num lugar só
        setCpf(cpf);
    }

    public void setCodigo(int codigo) {
        if (codigo <= 0)
            throw new IllegalArgumentException("Código inválido: " + codigo);
        this.codigo = codigo;     // só chega aqui se passou na validação
    }

    public void setNome(String nome) {
        if (nome == null || nome.equals(""))     // null PRIMEIRO! (ver abaixo)
            throw new IllegalArgumentException("Nome inválido: " + nome);
        this.nome = nome;
    }
    // setCpf igual ao setNome; getters normais
}
```

**Por que o construtor chama os setters?** Se o construtor fizesse `this.codigo = codigo` direto, daria para criar um `Cliente` com código -5, e a validação do setter nunca rodaria. Chamando o setter, **nenhum caminho** cria um objeto inválido.

**Por que `nome == null` vem antes de `nome.equals("")`?** Por causa do curto-circuito do `||`. Se `nome` for `null`, a primeira parte já é verdadeira e o Java **nem avalia** a segunda. Na ordem invertida, `null.equals("")` lançaria `NullPointerException` antes de chegar à sua validação.

**Por que `IllegalArgumentException` e não uma exceção própria checada?** Seção 8: validação de parâmetro é caso de **não checada**, e a exceção pronta já diz exatamente o que aconteceu.

> [!TIP]
> Para o `Produto` da 4ª lista, o raciocínio é o mesmo. A única decisão sua é o que conta como inválido: código `<= 0`, nome `null` ou vazio, preço `< 0` (preço zero pode ser aceitável, um brinde; justifique a escolha se a prova pedir).

---

## 10. O que é uma thread (slides 2 e 3)

Até agora, todo programa que você escreveu tinha **uma linha de execução**: o `main` começa, roda uma instrução depois da outra, e termina. Uma **thread** é uma linha de execução a mais, rodando **ao mesmo tempo** dentro do mesmo programa.

**Analogia:** um restaurante com um cozinheiro só (uma thread) faz um prato de cada vez. Com três cozinheiros (três threads), três pratos ficam prontos em paralelo. Eles dividem a mesma cozinha (a mesma memória do programa), e é daí que vêm tanto a vantagem quanto o perigo, como a seção 13 mostra.

Exemplos do dia a dia: o navegador baixando um arquivo enquanto você continua rolando a página; um jogo que desenha a tela numa thread enquanto outra lê o teclado.

O próprio `main` já é uma thread, chamada `"main"`. É por isso que o stack trace diz `Exception in thread "main"`.

---

## 11. Os dois jeitos de criar uma thread (slides 4, 5 e 7)

Em ambos, o trabalho da thread fica no método **`run()`**.

### Jeito 1: herdar de `Thread`

```java
class MinhaThread extends Thread {
    private String nome;

    public MinhaThread(String nome) { this.nome = nome; }

    @Override
    public void run() {                       // o trabalho da thread
        for (int i = 0; i < 10; i++)
            System.out.println("Thread " + nome + ": " + i);
        System.out.println("Thread " + nome + " concluída!");
    }
}

// no main:
new MinhaThread("1").start();
new MinhaThread("2").start();
```

### Jeito 2: implementar `Runnable` e entregar para uma `Thread`

```java
class MinhaThreadRunnable implements Runnable {
    private String nome;

    public MinhaThreadRunnable(String nome) { this.nome = nome; }

    @Override
    public void run() { /* mesmo corpo */ }
}

// no main:
Runnable tarefa = new MinhaThreadRunnable("1");
Thread t1 = new Thread(tarefa);               // a Thread recebe a tarefa no construtor
t1.start();
```

**Analogia:** no jeito 1, a classe **é** o trabalhador. No jeito 2, a classe é só a **ordem de serviço** (o `Runnable`), e você contrata um trabalhador genérico (`new Thread(...)`) para executá-la.

### Qual escolher?

| | `extends Thread` | `implements Runnable` |
| :--- | :--- | :--- |
| Código | Um pouco mais curto | Uma linha a mais (`new Thread(r)`) |
| Herança | **Gasta a única herança** da classe | A classe continua livre para herdar de outra |
| Uso | Exemplos simples | **O preferido** na prática |

O ponto decisivo é a herança: **Java só permite herdar de uma classe.** Se a sua classe já herda de algo, `extends Thread` fica impossível, e `Runnable` é a única saída. O *Jungle Hunt* (seção 14) é exatamente esse caso.

---

## 12. `start()` contra `run()`, e os métodos úteis (slides 6 e 8)

### A pegadinha número 1 de threads

```java
MinhaThread t = new MinhaThread("1");
t.start();   // CERTO: cria uma thread NOVA, e é ELA que chama o run()
t.run();     // ERRADO: chama o run() como um método comum, NA THREAD ATUAL
```

Chamar `run()` direto **não cria thread nenhuma**. O código roda em sequência, na thread do `main`, e o programa perde todo o paralelismo. Ele compila e funciona, só que sem paralelismo. Por isso é uma pegadinha tão boa: o erro não aparece.

E `start()` só pode ser chamado **uma vez** por objeto. A segunda chamada lança `IllegalThreadStateException`. Uma thread que terminou não renasce; para rodar de novo, crie outro objeto.

### Quem decide a ordem: o sistema operacional

Com duas threads imprimindo de 0 a 9, a saída pode vir intercalada de um jeito diferente a cada execução. O sistema operacional distribui as "fatias de tempo" do processador como quer. **Não existe ordem garantida entre threads**, a não ser que você a force (com `join`, por exemplo).

`setPriority(n)` (de 1 a 10) é só uma **sugestão** para o sistema operacional. Não garante nada.

### Os métodos do slide 8

| Método | O que faz | Detalhe que cai |
| :--- | :--- | :--- |
| `start()` | Inicia a thread (que chama o `run()`) | Uma vez só |
| `sleep(ms)` | Pausa a thread **atual** por `ms` milissegundos | `static`; **lança `InterruptedException` (checada)** |
| `join()` | A thread atual **espera** a outra terminar | **lança `InterruptedException` (checada)** |
| `yield()` | A thread atual cede a vez para outra | É só uma dica ao escalonador |
| `wait()` | Suspende a thread até alguém chamar `notifyAll()` | São métodos de `Object`, usados dentro de `synchronized` |

### Onde as duas matérias se encontram

`Thread.sleep` e `join` lançam **`InterruptedException`, que é checada**. Então isto **não compila**:

```java
public static void main(String[] args) {
    Thread.sleep(500);        // NÃO COMPILA: InterruptedException não tratada
}
```

Você precisa de uma das duas saídas da seção 5:

```java
try {
    Thread.sleep(500);
} catch (InterruptedException e) {
    System.out.println("Fui interrompida.");
}
```

ou `public static void main(String[] args) throws InterruptedException`. É uma questão que junta as duas matérias numa linha só, e por isso é forte candidata a cair.

> [!NOTE]
> Dentro do `run()`, a saída do `throws` **não existe**: o `run()` sobrescreve o de `Runnable`, que não declara nenhuma exceção checada (seção 6!). Por isso, nas soluções do professor, o `sleep` dentro do `run()` sempre está num `try/catch`.

### O `join()` na prática: o juiz na linha de chegada

```java
t1.start(); t2.start(); t3.start();     // as três correm ao mesmo tempo
try {
    t1.join();                           // o main espera t1 terminar
    t2.join();                           // depois t2 (se já terminou, passa direto)
    t3.join();
} catch (InterruptedException e) { ... }
System.out.println("Todos os downloads foram concluídos!");
```

Sem os `join()`, essa última mensagem provavelmente apareceria **logo no começo**, antes de qualquer download terminar: o `main` dispara as threads e segue em frente sem esperar ninguém.

---

## 13. Dados compartilhados e `synchronized`

As threads de um programa dividem a mesma memória. Se duas mexem na **mesma** variável ao mesmo tempo, o resultado pode sair errado.

**Exemplo clássico:** `contador++` parece uma operação só, mas são três passos: **ler** o valor, **somar 1**, **gravar**. Se duas threads leem o valor 10 ao mesmo tempo, as duas gravam 11, e um incremento se perde. Isso se chama **condição de corrida** (*race condition*). O [Exemplo 2](../modulo8/Exemplo2.java), bloco 4, mostra isso acontecendo de verdade.

**Analogia:** duas pessoas editando a mesma planilha sem sincronizar. As duas abrem a versão com "10", cada uma soma 1 e salva "11". Deveria dar 12.

A solução é o **`synchronized`**: só uma thread por vez entra no bloco protegido. As outras esperam na porta.

```java
synchronized (Dragao.class) {   // a "chave" do bloco: um objeto que todas as threads compartilham
    podio.add(nome);            // só uma thread por vez executa isto
}
```

Na Corrida dos Dragões (slide 15), o `podio` é **`static`**: existe **uma lista só** para todos os dragões. Por isso o `add` precisa estar protegido. Se fosse um atributo comum (sem `static`), cada dragão teria a sua própria lista e não haveria disputa nenhuma.

Também dá para marcar o **método inteiro**: `public synchronized void depositar(double v) { ... }`.

---

## 14. Lendo código real: o *Jungle Hunt 4K*

O professor mostrou o código de um jogo inteiro escrito em um arquivo só (o "4K" é porque ele cabia em 4 kilobytes). A maior parte é desenho de sprite e física, que **não é matéria**. O que interessa para a prova são estas partes:

```java
public class a extends Applet implements Runnable {   // (1)

    private boolean[] a = new boolean[32768];          // (2) teclas pressionadas

    @Override
    public void start() {
        enableEvents(8);
        new Thread(this).start();                      // (3)
    }

    public void run() {                                // (4) o "game loop"
        ...
        while (true) {
            ... atualiza a física, desenha a tela ...
            while (nextFrameStartTime - System.nanoTime() > 0) {
                Thread.yield();                        // (5)
            }
        }
    }

    public static void main(String[] args) throws Throwable {   // (6)
        ...
        Thread.sleep(250);
        applet.start();
    }
}
```

1.  **`extends Applet implements Runnable`:** a classe **já herda** de `Applet` (a classe dos programas que rodavam dentro do navegador). Como Java só tem herança simples, `extends Thread` seria impossível. Por isso ela implementa `Runnable`. É o argumento da seção 11 num código de verdade.
2.  **`boolean[] a`:** guarda quais teclas estão apertadas. Quem **escreve** nesse array é o `processKeyEvent`, que roda na thread de eventos da interface gráfica (outra thread, criada pelo Java). Quem **lê** é o `run()`, na thread do jogo. São **duas threads compartilhando um dado**, como na seção 13.
3.  **`new Thread(this).start()`:** a classe passa **a si mesma** como `Runnable` para uma `Thread` nova, e a inicia. Fica igual ao jeito 2 da seção 11, só que o Runnable é o próprio objeto (`this`).
4.  **O `run()` é um laço infinito (`while (true)`):** a cada volta, ele atualiza o jogo e redesenha a tela, uns 60 quadros por segundo. Isso é um *game loop*, e ele precisa de uma thread própria; se rodasse na thread da interface, a janela travaria.
5.  **`Thread.yield()`:** enquanto ainda não é hora do próximo quadro, a thread cede o processador para outras, em vez de travar a CPU calculando à toa.
6.  **`main(...) throws Throwable`:** o `main` chama `Thread.sleep(250)`, que lança `InterruptedException` (checada). Em vez de `try/catch`, o autor escolheu **passar adiante** com `throws`, e usou o tipo mais genérico possível, `Throwable`, para cobrir qualquer coisa. Num exercício, o mais correto seria `throws InterruptedException`.

> [!NOTE]
> Para ir além (não deve cair): o array `a` é lido e escrito por threads diferentes **sem** `synchronized` nem `volatile`. Funciona na prática, mas o Java não garante que a thread do jogo veja na hora a tecla que a outra thread gravou. Num programa sério, isso seria um defeito.

---

## 15. Spring Boot com JPA: o cadastro de clientes

O exemplo 3 do professor monta uma aplicação web com banco de dados em quatro camadas. Para a prova, o importante é **reconhecer cada peça e o papel dela**. Escrever um projeto Spring do zero no papel é pouco provável.

### O caminho de uma requisição

```
Navegador ──► ClienteController ──► ClienteService ──► ClienteRepository ──► Banco H2
 (URL)         (recebe a URL)       (regra de negócio)   (fala com o banco)    (arquivo)
                    │
                    └──► devolve o nome da página Thymeleaf ("clientes" → templates/clientes.html)
```

| Camada | Anotação | Papel | Analogia |
| :--- | :--- | :--- | :--- |
| `model/Cliente` | `@Entity`, `@Id`, `@GeneratedValue` | Vira uma **tabela**; cada objeto é uma linha | A ficha do cliente |
| `repository/ClienteRepository` | `@Repository`, `extends JpaRepository<Cliente, Long>` | Salva, busca e apaga no banco | O arquivista |
| `service/ClienteService` | `@Service` | Regra de negócio; chama o repository | O gerente |
| `controller/ClienteController` | `@Controller`, `@GetMapping`, `@PostMapping` | Recebe a URL e escolhe a página | O atendente do balcão |

### Detalhes que costumam cair

*   **`JpaRepository<Cliente, Long>`:** o primeiro tipo é a **entidade**; o segundo é o **tipo do `@Id`**. A interface já vem com `save`, `findById`, `findAll` e `deleteById`, e você **não implementa nada**: o Spring gera a classe sozinho.
*   **`@GeneratedValue(strategy = GenerationType.IDENTITY)`:** o **banco** gera o id (1, 2, 3...). Por isso o id começa `null` num cliente novo.
*   **`save()` insere ou atualiza:** sem id, faz `INSERT`; com id, faz `UPDATE`. É por isso que o formulário de edição tem `<input type="hidden" name="id">`: o mesmo `/salvar` serve para cadastrar e para alterar.
*   **`findById` devolve um `Optional<Cliente>`**, uma "caixa que pode estar vazia". O `.orElse(null)` do service abre a caixa e devolve `null` se não achou.
*   **Injeção de dependência pelo construtor:** o controller não faz `new ClienteService()`. Ele **pede** um no construtor, e o Spring entrega pronto.
*   **`@Controller` contra `@RestController`:** o `@Controller` devolve o **nome de uma página** HTML; o `@RestController` devolve **dados** (JSON). O exemplo do professor usa `@Controller` + Thymeleaf.
*   **`return "redirect:/"`:** em vez de montar uma página, manda o navegador abrir a URL `/` (a listagem).
*   **`@PathVariable Long id`:** pega o `{id}` de `/editar/{id}` ou `/remover/{id}`.
*   **`@Valid` + `BindingResult`:** o `@Valid` aplica as regras da entidade (`@NotBlank`, `@Email`, `@Size`, `@Min`, `@Max`). O `BindingResult` guarda os erros: se `result.hasErrors()`, volta para o formulário.
*   **`spring.jpa.hibernate.ddl-auto=update`:** o Hibernate cria ou altera a tabela sozinho, a partir da classe `@Entity`.
*   **`spring.datasource.url=jdbc:h2:file:./data/clientes-db`:** H2 **em arquivo**, então os dados sobrevivem quando a aplicação reinicia. (Com `jdbc:h2:mem:...`, sumiriam.)

> [!WARNING]
> **Olho clínico:** no `Cliente` do professor, o campo `idade` é `int` (primitivo) com `@NotNull`. Um `int` **nunca** é `null` (o valor padrão é 0), então esse `@NotNull` não faz nada. Para funcionar, o campo teria que ser `Integer`. É o tipo de detalhe que pode virar questão de V ou F.

Para ir mais fundo, o [Módulo 6](../modulo6/teoria.md) tem os Passos 6 a 14 sobre cada camada e um projeto Spring que roda de verdade.

---

## 16. A 4ª lista: EletricShop (classe abstrata, herança e `ArrayList`)

A lista revisa a matéria da primeira prova. O desenho das classes:

```
          Mercadoria  (abstract)
          - codigo, nome, preco, desconto
          + precoAVista()  (abstract)
              ▲                   ▲
              │                   │
          Celular            Computador
     preço - preço*desc/100   + configuracao
                              desconto fixo de 10%

Carrinho
- codigoCliente, nome
- ArrayList<Mercadoria> mercadorias
+ procurar(int), cadastrar(Mercadoria), remover(Mercadoria), conteudo()
```

### Os pontos que importam

*   **Classe abstrata não pode ser instanciada:** `new Mercadoria(...)` não compila. Ela existe para ser **herdada**.
*   **Método abstrato não tem corpo** (termina em `;`), e a primeira subclasse concreta é **obrigada** a implementá-lo. Se `Celular` esquecer o `precoAVista()`, não compila.
*   **Atributos `private` do pai não são acessíveis no filho.** Por isso a fórmula da questão 2 usa os **getters**: `getPreco() - getPreco() * getDesconto() / 100`.
*   **Desconto fixo do `Computador`:** o construtor dele **não recebe** o desconto; ele passa o 10 direto para o pai: `super(codigo, nome, preco, 10);`.
*   **Nome do método:** o enunciado escreve `preço_a_vista()`, mas acento não é boa prática em identificador e a convenção Java é camelCase: `precoAVista()`.
*   **Polimorfismo no `Carrinho`:** a lista é de `Mercadoria`, mas cada item é um `Celular` ou `Computador`. No `conteudo()`, `m.precoAVista()` chama **a versão do objeto real**. O carrinho não precisa saber de que tipo cada item é.
*   **`procurar` devolve `null` se não achar.** Quem chama precisa testar antes de usar o resultado, senão vem um `NullPointerException`.
*   **O enunciado fala em "vetor cheio", mas a lista pede um `ArrayList`,** que cresce sozinho e nunca enche. Se for implementar, a mensagem de erro do `cadastrar` fica só para a mercadoria nula. Se a prova cobrar isso, aponte a contradição.

---

## 17. A prova do período passado: o que ela ensina

A 2ª prova do período passado foi repassada por outros alunos. Ela **não prevê** as questões de hoje, mas mostra o **estilo** do professor. E o estilo traz um recado importante: **a prova é cumulativa**. Quase toda questão junta um assunto novo com um da primeira prova.

| Questão | Formato | Assunto novo | Assunto da 1ª prova junto |
| :--- | :--- | :--- | :--- |
| 01 (2,2 pts) | Discursiva: escrever a classe `Livro` | `IllegalArgumentException` | Herança, encapsulamento, sobrecarga de construtores, pacote pela URL, `@Override`, `toString` |
| 02 (1,0) | Tem erro? Em qual linha? Senão, valores de X, Y e Z | Exceção própria, `try/catch/finally` | Classe abstrata, sobrescrita com `throws` |
| 03 (0,8) | O que imprime? (7 alternativas) | `extends Thread`, `start`, `join` | `private` fora do polimorfismo |
| 04 (1,0) | Marque **todas** as corretas | `catch`, `run`/`start`, `sleep`, `RuntimeException` | `@Override` |

As questões dela estão resolvidas a seguir, e as variações estão no [Simulado](../modulo8/lista_exercicios_prep.md), grupo E.

### Questão 04 (marque as corretas): **A e E**

*   **A) Vários `catch` num único `try`.** ✅ Verdadeira. É a fila de seguranças da seção 4.
*   **B) Iniciar uma thread chamando `run()` direto.** ❌ Falsa. `run()` direto é um método comum, executado na thread atual (seção 12).
*   **C) O `sleep` volta "precisamente" no tempo passado.** ❌ Falsa. O `sleep(500)` garante **pelo menos** 500 ms parada. Quando acorda, a thread ainda espera o sistema operacional lhe dar a vez. Analogia: o despertador toca às 7h, mas você levanta quando consegue.
*   **D) `@Override` é obrigatória para a sobrescrita funcionar.** ❌ Falsa. Sem ela, a sobrescrita funciona igual. A anotação só pede ao compilador que **confira** se você está mesmo sobrescrevendo; se errar o nome do método, ele avisa. É recomendada, não obrigatória.
*   **E) `RuntimeException` é não checada.** ✅ Verdadeira (seção 3).

> [!TIP]
> Em V ou F, desconfie de palavras absolutas como **"precisamente"**, **"obrigatória"**, **"sempre"** e **"nunca"**. Elas costumam marcar a afirmação falsa.

### Questão 03 (o que imprime): **C) Processo original iniciando**

```java
class Processo extends Thread {
    private void inicio()     { System.out.print("Processo original "); }
    protected void executar() { System.out.print("execução "); }
    public void run() { inicio(); executar(); }
}

public class ProcessoFilho extends Processo {
    private void inicio()     { System.out.print("Processo novo "); }
    protected void executar() { System.out.print("iniciando "); }

    public static void main(String[] args) throws Exception {
        Processo p = new ProcessoFilho();
        p.start();
        p.join();
    }
}
```

**A thread é distração.** O `start()` só faz o `run()` rodar numa thread nova, e o `join()` só espera ela acabar. A pergunta de verdade é de **polimorfismo**:

*   **`inicio()` é `private`:** método privado **não é herdado**, então **não pode ser sobrescrito**. O `inicio()` do filho é um método **novo**, que só tem o mesmo nome. Dentro do `run()` (escrito em `Processo`), a chamada fica amarrada à versão de `Processo`: **"Processo original"**.
*   **`executar()` é `protected`:** é sobrescrito de verdade. Vale a versão do **objeto real** (`ProcessoFilho`): **"iniciando"**.

Analogia: um método `private` é como uma anotação no diário pessoal do pai. O filho pode ter um diário com o mesmo nome, mas quando o pai lê, lê o dele.

**Variações conferidas no JDK:**
*   Com os dois `inicio()` `protected`: **"Processo novo iniciando"** (agora o `inicio` também é sobrescrito).
*   Com `p.run()` no lugar de `p.start()`: a saída é **a mesma**, mas tudo roda na thread `main`. O `run()` direto continua imprimindo; ele só não cria thread nova.

### Questão 02 (tem erro?): **sim, na linha 9**

```java
 1  class TransporteException extends Exception { }
 2  class OnibusException extends TransporteException { }
 3
 4  abstract class Veiculo {
 5      abstract void iniciar() throws OnibusException;
 6  }
 7
 8  public class Carro extends Veiculo {
 9      void iniciar() throws TransporteException {
10          throw new TransporteException();
11      }
12      public static void main(String[] args) {
13          int x = 0, y = 0, z = 0;
14          Carro c = new Carro();
15          try {
16              c.iniciar();
17              x++;
18          }
19          catch (TransporteException e) {
20              y++;
21          }
22          finally {
23              z++;
24          }
25      }
26  }
```

As linhas 1 e 2 montam uma família: `TransporteException` é a **mãe**, `OnibusException` é a **filha**. O pai (linha 5) promete "posso lançar `OnibusException`". O filho (linha 9) declara `TransporteException`, que é **mais genérica**: está prometendo um problema **maior** que o pai prometeu. Pela regra da seção 6, não compila: *iniciar() in Carro cannot override iniciar() in Veiculo*.

**Como achar a linha certa:** o erro aparece na **declaração do método do filho** (linha 9), não no `throw` (linha 10) nem na chamada (linha 16).

**Variações conferidas no JDK:**

| Se a linha 9 (e a 10) fossem... | Resultado |
| :--- | :--- |
| `void iniciar() throws OnibusException { throw new OnibusException(); }` | Compila. **X = 0, Y = 1, Z = 1**. O `x++` é pulado porque a linha 16 lança; o `catch` pega (a filha **é uma** `TransporteException`); o `finally` roda sempre. |
| `void iniciar() { }` (sem `throws`, sem `throw`) | **Não compila, linha 19!** A variável `c` é do tipo `Carro`, e o `iniciar()` de `Carro` não lança nada. O `catch` de uma exceção **checada** que nunca pode acontecer é proibido (seção 4). |
| `void iniciar() { }` e a linha 14 como `Veiculo c = new Carro();` | Compila. **X = 1, Y = 0, Z = 1**. Agora o compilador olha o tipo `Veiculo`, que **declara** `OnibusException`, então o `catch` é permitido. Na execução nada é lançado: `x++` roda, o `catch` não roda, o `finally` roda. |

> [!IMPORTANT]
> A segunda variação mostra um detalhe fino: **o compilador decide o que é permitido olhando o TIPO DA VARIÁVEL**, não o objeto real. O objeto real só decide o que **roda** na execução. É a mesma ideia do polimorfismo da 1ª prova, agora aplicada às exceções.

### Questão 01 (discursiva): o molde da classe `Livro`

O enunciado pede uma classe `Livro` (título e número de páginas) para o sistema SmartBook do site `www.bookcenter.com`, herdando de `class Publicacao { }`, com encapsulamento, dois construtores (um só com o título, com **ZERO** páginas), anotação sempre que sobrescrever, pacote pela regra da URL, `IllegalArgumentException` para valores inválidos e um `toString`. Este código foi compilado e testado:

```java
package com.bookcenter.smartbook;                    // (1) URL ao contrário + projeto

public class Livro extends Publicacao {              // (2) herança

    private String titulo;                           // (3) encapsulamento
    private int numeroPaginas;

    public Livro(String titulo) {                    // (4) sobrecarga: só o título
        this(titulo, 0);                             //     this(...) na PRIMEIRA linha
    }

    public Livro(String titulo, int numeroPaginas) { // (5) construtor completo
        setTitulo(titulo);                           //     chama os setters
        setNumeroPaginas(numeroPaginas);
    }

    public String getTitulo() { return titulo; }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty())     // (6) null primeiro
            throw new IllegalArgumentException("Título inválido: " + titulo);
        this.titulo = titulo;
    }

    public int getNumeroPaginas() { return numeroPaginas; }

    public void setNumeroPaginas(int numeroPaginas) {
        if (numeroPaginas < 0)                       // (7) < 0, e NÃO <= 0
            throw new IllegalArgumentException("Número de páginas inválido: " + numeroPaginas);
        this.numeroPaginas = numeroPaginas;
    }

    @Override                                        // (8) anotação ao sobrescrever
    public String toString() {
        return "Livro [titulo=" + titulo + ", numeroPaginas=" + numeroPaginas + "]";
    }
}
```

1.  **Pacote:** `www.bookcenter.com` + SmartBook vira `com.bookcenter.smartbook`. O `www` sai, a ordem inverte, tudo em minúsculas, e o pacote é a **primeira linha** do arquivo.
2.  **`extends Publicacao`:** a herança pedida.
3.  **Atributos `private`**, com getters e setters.
4.  **`this(titulo, 0)`:** um construtor chama o outro. Tem que ser a **primeira linha**, senão não compila (*call to this must be first statement in constructor*).
5.  **O construtor chama os setters**, o mesmo molde do `Cliente` (seção 9). Assim, nenhum caminho cria um livro inválido.
6.  **`null` primeiro**, por causa do curto-circuito do `||`. O `trim()` faz um título só com espaços também contar como vazio.
7.  **A pegadinha escondida:** se validar `numeroPaginas <= 0`, o construtor que passa **ZERO** lançaria exceção sempre. O próprio enunciado diz que zero é válido.
8.  **`@Override` no `toString`:** `toString` vem de `Object`, a mãe de todas as classes, então escrevê-lo é sobrescrever.

> [!TIP]
> Quase toda discursiva do professor é **este molde**: pacote, `extends`, `private`, dois construtores com `this(...)`, setters com `IllegalArgumentException`, `@Override toString`. Treine escrevê-lo de memória no papel. É a questão que vale mais pontos.

---

## 18. Revisão relâmpago da 1ª prova (o que volta na 2ª)

Como a prova é cumulativa, estes pontos da primeira prova podem voltar misturados com exceções e threads. Detalhes no [Módulo 7](../modulo7/teoria.md).

| Assunto | A regra | Onde aprofundar |
| :--- | :--- | :--- |
| **Pacote** | Domínio ao contrário + projeto, minúsculas, sem `www`: `www.soundwave.com` + MusicBox vira `com.soundwave.musicbox`. Um `.br` no fim vira o começo: `www.loja.com.br` + Vendas vira `br.com.loja.vendas` | Módulo 7, Passo 1 |
| **`this(...)` e `super(...)`** | Chamam outro construtor (da própria classe ou do pai). Só podem ser a **primeira linha**, e por isso nunca aparecem juntos no mesmo construtor | Módulo 7, Passo 2 |
| **Sobrecarga** | Mesmo nome, **parâmetros diferentes**. Mudar só o tipo de retorno não compila | Módulo 7, Passo 3 |
| **Sobrescrita** | Mesmo nome e mesmos parâmetros, no filho. Vale o **objeto real** | Módulo 2, Passos 12 e 13 |
| **Fora do polimorfismo** | `private` (não é herdado), `static` (pertence à classe) e `final` (não pode ser sobrescrito) | Módulo 7, Passo 4 |
| **`@Override`** | Opcional, mas recomendada: o compilador confere se a sobrescrita existe de fato | Módulo 2, Passo 12 |
| **Tipo da variável e tipo do objeto** | O **tipo da variável** decide o que **compila** (quais métodos, quais exceções). O **objeto real** decide o que **roda** | Módulo 2, Passo 13 |
| **Classe abstrata** | Não instancia; método abstrato obriga a subclasse concreta a implementar | Seção 16 deste módulo |

---

## 19. Checklist final (leia antes de entrar na sala)

- [ ] Sei desenhar a árvore `Throwable` → `Error` / `Exception` → `RuntimeException`.
- [ ] Sei dizer se uma exceção é checada ou não checada, e o que o compilador exige de cada uma.
- [ ] `catch` específico **antes** do genérico; só **um** `catch` roda; o resto do `try` é abandonado.
- [ ] `finally` roda até com `return`; não roda com `System.exit()`.
- [ ] `throw new X()` lança (no corpo); `throws X` avisa (na assinatura).
- [ ] Sobrescrita: o filho pode lançar a mesma, uma filha ou nenhuma; nunca uma mais genérica nem uma checada nova.
- [ ] Exceção própria: `extends Exception` + dois construtores com `super(...)`.
- [ ] Validação de parâmetro → `IllegalArgumentException` (não checada); regra de negócio → checada.
- [ ] Construtor chama os setters; `null` testado antes de `.equals`.
- [ ] `start()` cria a thread; `run()` direto **não** cria. `start()` só uma vez.
- [ ] `sleep` e `join` lançam `InterruptedException` (checada) → `try/catch`. Dentro do `run()`, não dá para usar `throws`.
- [ ] `join()` faz a thread atual esperar a outra terminar.
- [ ] `Runnable` quando a classe já herda de outra (o *Jungle Hunt*).
- [ ] Dado compartilhado entre threads → `synchronized`.
- [ ] Spring: Entity / Repository / Service / Controller, `JpaRepository<Entidade, TipoDoId>`, `save` insere ou atualiza.
- [ ] Classe abstrata não instancia; método abstrato obriga o filho a implementar.
- [ ] `private` fica fora do polimorfismo: dentro do pai, vale a versão do pai.
- [ ] O tipo da variável decide o que compila; o objeto real decide o que roda.
- [ ] Sei escrever de memória o molde da classe `Livro` (pacote, `extends`, `this(...)`, validação, `@Override toString`).
- [ ] `@Override` é opcional; `sleep` garante "pelo menos", não "precisamente".
