# Módulo 8: Teoria (o que o Passo a passo não cobre)

Este módulo prepara para a **2ª prova** de POO do prof. Maurício Braga: os slides de **Exceções** e de **Threads**, os **Exercícios de exceções** (Cliente e Pilha), o **cadastro de clientes com Spring Boot e JPA**, a **4ª Lista** (EletricShop) e o jogo *Jungle Hunt 4K*.

O [Passo a passo](../modulo8/passo_a_passo.md) ensina o núcleo da matéria em 15 passos. Esta teoria **completa** o Passo a passo com o que ficou de fora, no mesmo formato, e **não repete** o que ele já ensina:

1. **Uma ideia só**, com uma analogia.
2. **Um código pequeno com as linhas numeradas.**
3. **O "dedo":** a tabela que mostra, linha por linha, por onde o Java passa.
4. **A regra numa frase.**
5. **Sua vez:** uma variação para resolver **no papel**. A resposta fica fechada logo abaixo. **Tente antes de abrir.**

> [!IMPORTANT]
> **Faça o Passo a passo primeiro.** Esta teoria supõe que você já passou pelos 15 passos dele. Quando um assunto já foi ensinado lá, aqui aparece só a referência, por exemplo "(Passo a passo, Passo 6)".

---

## Passo 0: O mapa (onde está cada assunto)

| Assunto | Onde estudar |
| :--- | :--- |
| `try` e `catch`; `finally`; o erro que sobe | Passo a passo, Passos 1, 2 e 3 |
| Vários `catch`; a família das exceções | Passo a passo, Passos 4 e 5 |
| Checadas e não checadas; `throw` e `throws` | Passo a passo, Passos 6 e 7 |
| Sobrescrita com `throws`; `private` fora do polimorfismo | Passo a passo, Passos 8 e 9 |
| `start()` e `run()`; `join()` e `sleep()` | Passo a passo, Passos 10 e 11 |
| O molde da classe `Livro` (a discursiva) | Passo a passo, Passo 12 |
| `extends Thread` e `Runnable`; `synchronized` | Passo a passo, Passos 13 e 14 |
| A 4ª lista (EletricShop) | Passo a passo, Passo 15 |
| Os três tipos de erro e a mensagem vermelha | **Esta teoria, Passo 1** |
| O topo da árvore: `Throwable` e `Error` | **Passo 2** |
| As regras finas do `try`, `catch` e `finally` | **Passo 3** |
| Criar a sua própria exceção | **Passo 4** |
| Checada ou não checada: qual lançar | **Passo 5** |
| Validação no setter (o `Cliente` dos slides) | **Passo 6** |
| O tipo da variável decide o que o `catch` pode pegar | **Passo 7** |
| A caixa de ferramentas da `Thread` | **Passo 8** |
| Lendo código real: o *Jungle Hunt 4K* | **Passo 9** |
| Spring Boot com JPA: o cadastro de clientes | **Passo 10** |
| A prova do período passado | **Passo 11** |
| O que volta da 1ª prova | **Passo 12** |
| **A AV2 resolvida e o molde da entidade JPA (o modelo da prova final)** | **Passo 13** |
| **Os pilares da POO: a teoria e as construções que o professor indicou** | **Passo 14** |

> [!TIP]
> **Ordem de estudo até a prova:**
> 1. **Passo 13 desta teoria (a AV2)**: o professor disse que a final segue o mesmo estilo. Comece por ele e volte a ele no fim.
> 2. **Passo 14 desta teoria (os pilares)**: o professor indicou estudar essa teoria e treinar as construções no papel.
> 3. Passo a passo, Passos 1 a 15.
> 4. Esta teoria, Passos 1 a 12.
> 5. [Exemplo 1](../modulo8/Exemplo1.java) **prevendo a saída antes de rodar**, depois o [Desafio 1](../modulo8/Exercicio1.java) (a Pilha) sem olhar a solução do professor.
> 6. [Exemplo 2](../modulo8/Exemplo2.java) e [Desafio 2](../modulo8/Exercicio2.java) (threads).
> 7. [Simulado](../modulo8/lista_exercicios_prep.md) no papel, cronometrado, começando pelo grupo F (o formato da AV2).

---

## Passo 1: Os três tipos de erro e a mensagem vermelha

**A ideia:** uma exceção é um **objeto** que representa um problema durante a execução. Quando algo dá errado, o Java cria esse objeto e o **lança**. Analogia: um alarme de incêndio. Ele dispara num andar, o trabalho daquele andar para, e o alarme sobe procurando um brigadista (um `catch`). Se ninguém resolve até o térreo (o `main`), o prédio é evacuado: o programa morre e imprime a mensagem vermelha, o **stack trace**.

Este é o exemplo do slide 9:

```java
1   public class Teste {
2       public static void main(String[] args) {
3           String[] nomes = {"James Kirk", "Spock", "Leonard McCoy"};
4           int i = 0;
5           while (i < 4) {
6               System.out.println(nomes[i]);
7               i++;
8           }
9       }
10  }
```

| Volta | `i` | Linha 6 | Imprime |
| :--- | :--- | :--- | :--- |
| 1ª | 0 | `nomes[0]` | `James Kirk` |
| 2ª | 1 | `nomes[1]` | `Spock` |
| 3ª | 2 | `nomes[2]` | `Leonard McCoy` |
| 4ª | 3 | `nomes[3]`: **não existe** (os índices vão de 0 a 2) | o programa morre |

A saída real, rodada no JDK:

```
James Kirk
Spock
Leonard McCoy
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
	at Teste.main(Teste.java:6)
```

Leia a mensagem vermelha em três pedaços: **qual exceção** (`ArrayIndexOutOfBoundsException`), **qual mensagem** (pediu o índice 3 num vetor de tamanho 3) e **em que linha** (`Teste.java:6`).

Os slides 3 a 6 dividem os erros em três tipos:

| Tipo | Quem causa | O que fazer | Exemplo |
| :--- | :--- | :--- | :--- |
| **Programação** | O programador | **Corrigir o código** | O `while (i < 4)` acima |
| **Execução ou ambiente** | O usuário ou o ambiente | **Antecipar e tratar** com `try/catch` | Usuário digita letra onde se pede número; arquivo sumiu; rede caiu |
| **Sistema** | Hardware ou JVM | Nada: não dá para prevenir | Falta de memória |

**Regra:** erro de programação se **corrige**, não se trata. No exemplo, o certo é trocar o `4` por `nomes.length`, e não envolver o laço num `try/catch`. O slide 32 repete: exceção não serve para corrigir bug.

### Sua vez
Classifique cada erro: (a) o usuário digita `abc` quando o programa pede a idade; (b) um `for (int i = 0; i <= v.length; i++)` estoura o vetor; (c) o programa fica sem memória.

> [!TIP]
> **Resposta: (a) execução, (b) programação, (c) sistema.** O (a) não depende do seu código estar certo: o usuário sempre pode digitar errado, então você **trata** (`try/catch` em volta do `parseInt`). O (b) é bug: troque `<=` por `<`. O (c) não tem o que fazer no código.

---

## Passo 2: O topo da árvore (`Throwable`, `Error` e `Exception`)

**A ideia:** o Passo a passo (Passo 5) mostrou a família a partir de `Exception`. Acima dela existe a avó de todas, **`Throwable`** ("o que pode ser lançado"), que tem **duas** filhas: `Exception` e **`Error`**. Analogia: `Exception` é um problema num andar do prédio, que um brigadista resolve. `Error` é o prédio inteiro desabando: não é trabalho de brigadista.

```
Throwable
├── Error                         erro de SISTEMA: não se trata
│   ├── StackOverflowError        recursão infinita
│   └── OutOfMemoryError          acabou a memória
└── Exception
    ├── RuntimeException          NÃO CHECADAS (Passo a passo, Passo 6)
    └── IOException ...           CHECADAS
```

```java
1   static void infinito(int n) {
2       infinito(n + 1);               // chama a si mesmo e nunca para
3   }
4
5   public static void main(String[] args) {
6       try {
7           infinito(0);
8       } catch (Exception e) {
9           System.out.println("peguei");
10      }
11      System.out.println("fim");
12  }
```

| Linha | O que acontece |
| :--- | :--- |
| 7 | `infinito` chama a si mesmo milhares de vezes, até a pilha de chamadas encher |
| 2 | estoura um `StackOverflowError` |
| 8 | o `catch (Exception e)` **não serve**: `Error` não é filha de `Exception`, é **irmã** |
| 11 | **nunca roda**: o erro sobe e o programa morre com `Exception in thread "main" java.lang.StackOverflowError` |

**Regra:** `catch (Exception e)` pega quase tudo, mas **não** pega os `Error`. Só `Throwable` pega os dois, e tratar `Error` é má prática: o certo é corrigir a recursão.

### Sua vez
Se a linha 8 fosse `catch (Throwable t)`, o que imprimiria?

> [!TIP]
> **Resposta: `peguei` e depois `fim`.** `Throwable` é a avó de todos, então pega o `StackOverflowError`. Funciona, mas é esconder o defeito: a correção de verdade é dar um caso de parada para a recursão.

---

## Passo 3: As regras finas do `try`, `catch` e `finally`

**A ideia:** o Passo a passo ensinou o fluxo. Aqui ficam quatro regras de "compila ou não" e "roda ou não" que o professor gosta de cobrar.

**Regra A: o `try` precisa de companhia.** Um `try` sozinho não compila; precisa de pelo menos um `catch` **ou** um `finally`.

```java
1   try {
2       System.out.println("x");
3   }                                  // NÃO COMPILA: 'try' without 'catch', 'finally' ...
```

**Regra B: não se pode pegar uma checada que nunca é lançada.**

```java
1   try {
2       System.out.println("oi");      // println não lança IOException
3   } catch (IOException e) {          // NÃO COMPILA
4   }
```

O compilador acusa: *exception IOException is never thrown in body of corresponding try statement*. Ele sabe que nenhuma linha do `try` lança essa checada, então o `catch` nunca rodaria. Com uma **não checada** (por exemplo `catch (IllegalStateException e)`) ou com `catch (Exception e)`, compila: essas sempre podem aparecer.

**Regra C: o `finally` só não roda em quatro casos** (slide 15): `System.exit()`, morte da thread, exceção dentro do próprio `finally` e o computador desligar.

```java
1   try {
2       System.out.println("A");
3       System.exit(0);                // desliga o programa AQUI
4   } finally {
5       System.out.println("B");       // nunca roda
6   }
```

Imprime só `A`. O `System.exit` encerra a JVM antes de o `finally` ter a vez.

**Regra D: com `return` no `try`, o `finally` roda antes de o valor sair.** O valor do `return` fica guardado, o `finally` roda, e só então o método devolve.

**Regra:** `try` sozinho não compila; `catch` de checada impossível não compila; o `finally` roda até com `return`, e só não roda com `System.exit()` (e nos outros três casos raros).

### Sua vez
O que imprime?
```java
1   static int f() {
2       try {
3           return 1;
4       } finally {
5           System.out.print("F ");
6       }
7   }
8   // no main:
9   System.out.println(f());
```

> [!TIP]
> **Resposta: `F 1`.** Para imprimir, a linha 9 precisa primeiro do valor de `f()`. A linha 3 prepara o `1`, mas o `finally` roda **antes** de o método devolver e imprime `F `. Só depois o `1` chega ao `println`. Quem responde `1 F` imaginou que o `return` sai na hora.

---

## Passo 4: Criando a sua própria exceção (slides 26 a 29)

**A ideia:** quando nenhuma exceção pronta descreve o problema, você cria uma classe. Analogia: um formulário de ocorrência próprio da sua empresa, com um título que todo mundo entende na hora. A receita do professor tem três partes:

1. **Herdar** de `Exception` (vira **checada**) ou de `RuntimeException` (vira **não checada**). O professor usa `Exception`.
2. Um construtor **sem argumentos**, com uma mensagem padrão.
3. Um construtor que **recebe a mensagem**.

```java
1   class DivisaoPorZeroException extends Exception {        // checada
2       public DivisaoPorZeroException() {
3           super("Tentativa de divisão por zero.");          // mensagem padrão
4       }
5       public DivisaoPorZeroException(String mensagem) {
6           super(mensagem);                                  // mensagem de quem lançou
7       }
8   }
9
10  static int divisaoInteira(int numerador, int denominador)
11          throws DivisaoPorZeroException {                  // checada: precisa avisar
12      if (denominador == 0)
13          throw new DivisaoPorZeroException("Divisão por zero!");
14      return numerador / denominador;
15  }
16
17  // no main:
18  try {
19      System.out.println(divisaoInteira(10, 2));
20      System.out.println(divisaoInteira(10, 0));
21      System.out.println("nao chega");
22  } catch (DivisaoPorZeroException e) {
23      System.out.println("Erro: " + e.getMessage());
24  }
```

| Linha | O que acontece | Imprime |
| :--- | :--- | :--- |
| 19 | `10 / 2`, sem problema | `5` |
| 20 | `denominador` é 0: a linha 13 cria a exceção com a mensagem e a lança | |
| 6 | o construtor entrega a mensagem para `Exception` com `super(mensagem)`, que a guarda | |
| 21 | **pulada**: o erro aconteceu na linha 20 | |
| 23 | `getMessage()` devolve a mensagem guardada | `Erro: Divisão por zero!` |

O que dá para tirar do objeto `e`:

| Método | Devolve (saída real) |
| :--- | :--- |
| `e.getMessage()` | só a mensagem: `Divisão por zero!` |
| `e.toString()`, ou `"texto" + e` | o nome da classe e a mensagem: `DivisaoPorZeroException: Divisão por zero!` (com o pacote na frente, se a classe estiver num pacote) |
| `e.printStackTrace()` | imprime a mensagem vermelha completa, com as linhas |

No slide 14, `"Problema Aritmético " + e` usa o `toString()`, e imprime `Problema Aritmético java.lang.ArithmeticException: / by zero`.

**Regra:** exceção própria = `extends Exception` + dois construtores, cada um com `super(...)`. O `super(mensagem)` é o que faz o `getMessage()` funcionar.

### Sua vez
(a) Se a linha 13 fosse `throw new DivisaoPorZeroException();` (sem argumento), o que a linha 23 imprimiria? (b) E se o construtor das linhas 2 a 4 tivesse o corpo vazio, sem o `super(...)`?

> [!TIP]
> **Resposta: (a) `Erro: Tentativa de divisão por zero.` (b) `Erro: null`.** Em (a), o construtor sem argumento passa a mensagem padrão para o `super`. Em (b), ninguém entrega mensagem nenhuma para `Exception`, então o `getMessage()` devolve `null`.

---

## Passo 5: Checada ou não checada: qual lançar? (slides 30 a 32)

**A ideia:** ao escrever um método, você escolhe que tipo de exceção ele lança. A pergunta que decide é: **quem chamou consegue fazer algo útil com esse problema?** Analogia: um parâmetro errado é como entregar um formulário em branco no balcão: a culpa é de quem entregou, e o atendente só devolve (não checada). Já "não tem saldo" é uma situação normal do negócio, que quem chamou **precisa** prever (checada).

| Situação | Tipo | Exemplo |
| :--- | :--- | :--- |
| **Parâmetro inválido** (uso errado do método) | **Não checada** | `IllegalArgumentException` no setter |
| **Regra de negócio** | **Checada** | `SaldoInsuficienteException`, `PilhaCheiaException` |
| **Problema de ambiente** (arquivo, rede, banco) | **Checada** | `IOException`, `SQLException` |

```java
1   class SaldoInsuficienteException extends Exception { ... }   // checada
2
3   class Conta {
4       private double saldo;
5       void depositar(double valor) {                             // sem throws
6           if (valor <= 0)
7               throw new IllegalArgumentException("Valor inválido: " + valor);
8           saldo += valor;
9       }
10      void sacar(double valor) throws SaldoInsuficienteException {
11          if (valor > saldo)
12              throw new SaldoInsuficienteException("Saldo insuficiente");
13          saldo -= valor;
14      }
15  }
16
17  // no main, sem try:
18  conta.depositar(100);       // compila: IllegalArgumentException não é checada
19  conta.sacar(1000);          // NÃO COMPILA: unreported exception SaldoInsuficienteException
```

| Linha | Compila? | Por quê |
| :--- | :--- | :--- |
| 18 | ✅ | `depositar` só pode lançar uma não checada: ninguém é obrigado a tratar |
| 19 | ❌ | `sacar` avisa uma **checada**: o `main` precisa de `try/catch` ou `throws` (Passo a passo, Passo 6) |

E as duas regras do "Lembre-se" (slide 32):
1. **Não use exceção para controle de fluxo**, como sair de um `for` com `try/catch`, nem para esconder bug.
2. **Não crie exceção nova se já existe uma pronta** que diz o mesmo: para parâmetro errado já existem `IllegalArgumentException`, `NullPointerException` e `UnsupportedOperationException`.

**Regra:** parâmetro inválido → `IllegalArgumentException` (não checada). Regra de negócio ou problema de ambiente → checada.

### Sua vez
Que tipo de exceção cada método deve lançar? (a) `setIdade` recebe `-3`; (b) `vender` pede mais unidades do que há em estoque; (c) `carregarConfiguracao` não acha o arquivo.

> [!TIP]
> **Resposta: (a) não checada, (b) checada, (c) checada.** (a) é parâmetro inválido: `IllegalArgumentException`, que já existe pronta. (b) é regra de negócio: uma exceção própria `extends Exception`, como `EstoqueInsuficienteException`. (c) é ambiente: `IOException` (ou a filha `FileNotFoundException`).

---

## Passo 6: Validação no setter (o molde do `Cliente`)

**A ideia:** este exercício aparece nos slides, na lista de exercícios **e** na 4ª lista (questão 6, `Produto`). O setter confere o valor antes de guardar, e o **construtor chama os setters**. Analogia: o porteiro (o setter) confere o documento de todo mundo, e a única porta do prédio (o construtor) passa pelo porteiro. Ninguém entra sem ser conferido.

```java
1   class Cliente {
2       private int codigo;
3       private String nome;
4
5       public Cliente(int codigo, String nome) {
6           setCodigo(codigo);                 // o construtor passa pelo porteiro
7           setNome(nome);
8       }
9
10      public void setCodigo(int codigo) {
11          if (codigo <= 0)
12              throw new IllegalArgumentException("Código inválido: " + codigo);
13          this.codigo = codigo;              // só chega aqui quem passou
14      }
15
16      public void setNome(String nome) {
17          if (nome == null || nome.equals(""))     // null PRIMEIRO
18              throw new IllegalArgumentException("Nome inválido: " + nome);
19          this.nome = nome;
20      }
21  }
```

O dedo em `new Cliente(-5, "Ana")`:

| Linha | O que acontece |
| :--- | :--- |
| 6 | o construtor chama `setCodigo(-5)` |
| 11 | `-5 <= 0` é verdade |
| 12 | lança `IllegalArgumentException` com `Código inválido: -5` |
| 7 e 13 | **nunca rodam**: o objeto **não é criado** |

E em `new Cliente(1, null)`: a linha 17 testa `nome == null`, que é verdade. Pelo curto-circuito do `||` (Módulo 1), o Java nem avalia o `nome.equals("")`, e a linha 18 lança `Nome inválido: null`.

**Regra:** setter valida e lança `IllegalArgumentException`; o construtor chama os setters; `null` é testado **antes** de chamar qualquer método no objeto.

### Sua vez
Se a linha 17 fosse `if (nome.equals("") || nome == null)`, que exceção `new Cliente(1, null)` lançaria?

> [!TIP]
> **Resposta: `NullPointerException`, e não a sua `IllegalArgumentException`.** A primeira coisa avaliada passa a ser `nome.equals("")`, e chamar um método em `null` estoura antes de o `nome == null` ter a chance de rodar. É por isso que o `null` vem primeiro.
>
> Para o `Produto` da 4ª lista, o raciocínio é o mesmo. A decisão sua é o que conta como inválido: código `<= 0`, nome `null` ou vazio, preço `< 0` (preço zero pode ser um brinde; justifique se a prova pedir).

---

## Passo 7: O tipo da variável decide o que o `catch` pode pegar

**A ideia:** na 1ª prova, você viu que o **tipo da variável** decide quais métodos **compilam**, e o **objeto real** decide qual versão **roda** (Módulo 2, Passo 13). Com exceções, vale o mesmo: o compilador olha o **tipo da variável** para saber que exceções uma chamada pode lançar, e junta isso com a Regra B do Passo 3. Analogia: o segurança da porta só deixa entrar quem está na lista de convidados (o tipo da variável), mesmo que a pessoa de verdade (o objeto real) seja outra.

É uma variação da Questão 02 da prova passada:

```java
1   class TransporteException extends Exception { }
2   class OnibusException extends TransporteException { }
3
4   abstract class Veiculo {
5       abstract void iniciar() throws OnibusException;
6   }
7
8   public class Carro extends Veiculo {
9       void iniciar() { }                      // promete MENOS que o pai: pode (Passo a passo, Passo 8)
10
11      public static void main(String[] args) {
12          int x = 0, y = 0, z = 0;
13          Carro c = new Carro();
14          try {
15              c.iniciar();
16              x++;
17          } catch (TransporteException e) {
18              y++;
19          } finally {
20              z++;
21          }
22      }
23  }
```

**Não compila, linha 17.** A variável `c` é do tipo `Carro`, e o `iniciar()` de `Carro` (linha 9) não lança nada. O `catch` de uma **checada** que nunca pode acontecer é proibido (Passo 3, Regra B): *exception TransporteException is never thrown in body of corresponding try statement*.

Agora troque só a linha 13 por `Veiculo c = new Carro();`:

| Linha | O que acontece | `x` | `y` | `z` |
| :--- | :--- | :--- | :--- | :--- |
| 13 | a variável é `Veiculo`, que **declara** `OnibusException` (filha de `TransporteException`): o `catch` passa a ser permitido, e **compila** | 0 | 0 | 0 |
| 15 | roda o `iniciar()` do **objeto real** (`Carro`, linha 9), que não lança nada | 0 | 0 | 0 |
| 16 | soma 1 | **1** | 0 | 0 |
| 17 | sem erro, o `catch` é pulado | 1 | **0** | 0 |
| 20 | o `finally` roda sempre | 1 | 0 | **1** |

Resultado (rodado no JDK): **X = 1, Y = 0, Z = 1**.

**Regra:** o **tipo da variável** decide o que **compila** (inclusive quais `catch` são permitidos); o **objeto real** decide o que **roda**.

### Sua vez
Volte a linha 13 para `Carro c = new Carro();` e troque a linha 9 por `void iniciar() throws OnibusException { throw new OnibusException(); }`. Compila? Se sim, quanto valem X, Y e Z?

> [!TIP]
> **Resposta: compila, com X = 0, Y = 1, Z = 1.** Agora o `iniciar()` de `Carro` declara `OnibusException`, então o `catch` é possível. Na execução, a linha 15 lança: o `x++` da linha 16 é **pulado**, o `catch (TransporteException e)` pega a filha (`y` = 1) e o `finally` roda (`z` = 1).

---

## Passo 8: A caixa de ferramentas da `Thread` (slide 8)

**A ideia:** o Passo a passo ensinou `start()`, `run()`, `join()` e `sleep()`. Aqui está a caixa completa do slide 8, com o detalhe que cada ferramenta tem.

| Método | O que faz | Detalhe que cai |
| :--- | :--- | :--- |
| `start()` | Cria a thread nova, que chama o `run()` | **Uma vez só** por objeto |
| `sleep(ms)` | Pausa a thread **atual** por **pelo menos** `ms` milissegundos | É `static`; lança `InterruptedException` (checada) |
| `join()` | A thread atual espera a outra terminar | Lança `InterruptedException` (checada) |
| `yield()` | A thread atual oferece a vez a outra | Só uma dica ao sistema operacional |
| `setPriority(n)` | Prioridade de 1 a 10 | Só uma **sugestão**: não garante ordem |
| `wait()` e `notifyAll()` | Uma thread espera até outra avisar | São de `Object` e só funcionam dentro de `synchronized` |

Analogia para o "uma vez só": uma corrida que terminou não recomeça com o mesmo corredor. Para correr de novo, entra um corredor novo (um objeto novo).

```java
1   Thread t = new Thread(() -> System.out.println("rodei"));
2   t.start();
3   t.join();
4   t.start();
```

| Linha | O que acontece | Imprime |
| :--- | :--- | :--- |
| 2 | a thread nasce e roda o `run()` | `rodei` |
| 3 | o `main` espera ela terminar | |
| 4 | **segundo `start()` no mesmo objeto** | lança `IllegalThreadStateException` |

**Regra:** `start()` uma vez por objeto; `sleep` e `join` exigem `try/catch` ou `throws`; prioridade e `yield` são sugestões, e a ordem entre threads só é garantida com `join()`.

### Sua vez
`Thread outra = new Thread(...);` e, no `main`, a linha `outra.sleep(300);`. Quem dorme: a `outra` ou o `main`?

> [!TIP]
> **Resposta: o `main`.** `sleep` é `static`: ele sempre pausa **a thread que está executando aquela linha**, não importa o objeto escrito antes do ponto. Rodando de verdade, o `main` ficou parado cerca de 300 ms. Por isso o certo é escrever `Thread.sleep(300)`: deixa claro que é a thread atual.

---

## Passo 9: Lendo código real: o *Jungle Hunt 4K*

**A ideia:** o professor mostrou um jogo inteiro num arquivo só (o "4K" é porque cabia em 4 kilobytes). Quase tudo é desenho e física, que **não é matéria**. O que interessa é como ele usa thread. Analogia: um parque de diversões funcionando. Um funcionário fica só no portão anotando quem chega (os eventos de teclado), e outro roda o brinquedo sem parar (o *game loop*).

```java
1   public class a extends Applet implements Runnable {
2
3       private boolean[] a = new boolean[32768];            // teclas apertadas
4
5       @Override
6       public void start() {
7           enableEvents(8);
8           new Thread(this).start();
9       }
10
11      public void run() {
12          while (true) {
13              // ... atualiza a física e desenha a tela ...
14              while (nextFrameStartTime - System.nanoTime() > 0) {
15                  Thread.yield();
16              }
17          }
18      }
19
20      public static void main(String[] args) throws Throwable {
21          // ...
22          Thread.sleep(250);
23          applet.start();
24      }
25  }
```

| Linha | O que mostra | Ligação com a matéria |
| :--- | :--- | :--- |
| 1 | a classe **já herda** de `Applet`, então implementa `Runnable` | Java só tem um `extends` (Passo a passo, Passo 13) |
| 3 | quem **escreve** nas teclas é a thread de eventos da janela; quem **lê** é o `run()` | duas threads compartilhando um dado (Passo a passo, Passo 14) |
| 8 | a classe entrega **a si mesma** (`this`) como `Runnable` a uma `Thread` nova | o jeito 2 de criar thread |
| 12 | `while (true)`: o *game loop*, uns 60 quadros por segundo, numa thread própria | sem ela, a janela travaria |
| 15 | enquanto não é hora do próximo quadro, cede a vez | `yield()` (Passo 8) |
| 20 e 22 | o `sleep` lança `InterruptedException` (checada), e o autor escolheu **passar adiante** com `throws` | Passo a passo, Passo 6 |

> [!NOTE]
> Para ir além (não deve cair): o vetor da linha 3 é lido e escrito por threads diferentes **sem** `synchronized`. Funciona na prática, mas o Java não garante que a thread do jogo veja na hora a tecla que a outra gravou. Num programa sério, isso seria um defeito.

**Regra:** classe que já herda de outra → `implements Runnable` + `new Thread(this).start()`.

### Sua vez
O `main` da linha 20 declara `throws Throwable`. Qual seria o `throws` mais correto, e por quê?

> [!TIP]
> **Resposta: `throws InterruptedException`.** É a única checada que o `main` lança (pelo `Thread.sleep` da linha 22). `Throwable` funciona porque cobre tudo, mas esconde de quem lê **qual** problema pode acontecer. Avisar a exceção exata é o que o `throws` existe para fazer.

---

## Passo 10: Spring Boot com JPA: o cadastro de clientes

**A ideia:** o exemplo 3 do professor monta uma aplicação web com banco de dados em quatro camadas. Para a prova, o importante é **reconhecer cada peça e o papel dela**: escrever um projeto Spring do zero no papel é pouco provável. Analogia: um restaurante. O atendente do balcão (Controller) recebe o pedido, o gerente (Service) aplica as regras da casa, o estoquista (Repository) busca e guarda no depósito (o banco), e a ficha de cada cliente (a `@Entity`) é o formato do que fica guardado.

```
Navegador ──► ClienteController ──► ClienteService ──► ClienteRepository ──► Banco H2
 (URL)         (recebe a URL)       (regra de negócio)   (fala com o banco)    (arquivo)
                    │
                    └──► devolve o NOME da página ("clientes" → templates/clientes.html)
```

| Camada | Anotação | Papel |
| :--- | :--- | :--- |
| `model/Cliente` | `@Entity`, `@Id`, `@GeneratedValue` | Vira uma **tabela**; cada objeto é uma linha |
| `repository/ClienteRepository` | `@Repository`, `extends JpaRepository<Cliente, Long>` | Salva, busca e apaga no banco |
| `service/ClienteService` | `@Service` | Regra de negócio; chama o repository |
| `controller/ClienteController` | `@Controller`, `@GetMapping`, `@PostMapping` | Recebe a URL e escolhe a página |

Os detalhes que costumam cair:

| Detalhe | O que significa |
| :--- | :--- |
| `JpaRepository<Cliente, Long>` | O primeiro tipo é a **entidade**; o segundo é o **tipo do `@Id`**. `save`, `findById`, `findAll` e `deleteById` vêm prontos |
| `@GeneratedValue(strategy = GenerationType.IDENTITY)` | O **banco** gera o id (1, 2, 3...). Num cliente novo, o id começa `null` |
| `save()` | Sem id, faz `INSERT`; com id, faz `UPDATE`. Por isso o formulário de edição tem um `<input type="hidden" name="id">` |
| `findById(id)` | Devolve um `Optional<Cliente>`; o `.orElse(null)` devolve `null` se não achou |
| Injeção pelo construtor | O controller não faz `new ClienteService()`: ele **pede** um no construtor e o Spring entrega |
| `@Controller` contra `@RestController` | `@Controller` devolve o **nome de uma página** (Thymeleaf); `@RestController` devolve **dados** (JSON) |
| `return "redirect:/"` | Manda o navegador abrir a URL `/` em vez de montar uma página |
| `@PathVariable Long id` | Pega o `{id}` de `/editar/{id}` |
| `@Valid` + `BindingResult` | O `@Valid` aplica `@NotBlank`, `@Email`, `@Size`...; se `result.hasErrors()`, volta para o formulário |
| `jdbc:h2:file:./data/clientes-db` | H2 em **arquivo**: os dados sobrevivem ao reiniciar. Com `jdbc:h2:mem:...`, sumiriam |

> [!WARNING]
> **Olho clínico:** no `Cliente` do professor, o campo `idade` é `int` (primitivo) com `@NotNull`. Um `int` **nunca** é `null` (o padrão é 0), então esse `@NotNull` não tem efeito. Para funcionar, o campo teria que ser `Integer`. É o tipo de detalhe que vira V ou F.

Para ver cada camada rodando de verdade, o [Módulo 6](../modulo6/teoria.md) tem os Passos 6 a 14 e um projeto Spring completo.

**Regra:** Controller recebe, Service decide, Repository guarda; `JpaRepository<Entidade, TipoDoId>`; `save` insere ou atualiza conforme o id.

### Sua vez
O formulário de edição esquece o `<input type="hidden" name="id">`. O que acontece quando o usuário edita um cliente e clica em salvar?

> [!TIP]
> **Resposta: o Spring cria um cliente novo, duplicado, em vez de alterar o antigo.** Sem o campo escondido, o objeto chega ao `save()` com o id `null`, e `save` com id `null` faz `INSERT`. O cliente antigo continua lá, sem a alteração.

---

## Passo 11: A prova do período passado

**A ideia:** esta é a 2ª prova do **período passado**. A AV2 **deste** período, que é o modelo da prova final, está no Passo 13. A do período passado mostra o **estilo** do professor, e o recado principal é que **a prova é cumulativa**: quase toda questão junta um assunto novo com um da 1ª prova. Analogia: uma receita nova que usa os temperos de sempre.

| Questão | Formato | Assunto novo | Da 1ª prova | Onde está resolvida |
| :--- | :--- | :--- | :--- | :--- |
| 01 (2,2 pts) | Discursiva: a classe `Livro` | `IllegalArgumentException` | Herança, encapsulamento, sobrecarga de construtores, pacote, `@Override`, `toString` | Passo a passo, Passo 12 |
| 02 (1,0) | Tem erro? Em qual linha? Senão, X, Y e Z | Exceção própria, `try/catch/finally` | Classe abstrata, sobrescrita | Passo a passo, Passo 8; e o Passo 7 daqui |
| 03 (0,8) | O que imprime? | `extends Thread`, `start`, `join` | `private` fora do polimorfismo | Passo a passo, Passo 9 |
| 04 (1,0) | Marque **todas** as corretas | `catch`, `run`, `sleep`, `RuntimeException` | `@Override` | abaixo |

A Questão 04, alternativa por alternativa (gabarito: **A e E**):

| Alternativa | V ou F | Por quê |
| :--- | :--- | :--- |
| A) Vários `catch` num único `try` | **V** | Passo a passo, Passo 4 |
| B) Iniciar uma thread chamando `run()` direto | F | `run()` direto roda na thread atual (Passo a passo, Passo 10) |
| C) O `sleep` volta "precisamente" no tempo passado | F | Garante **pelo menos** aquele tempo (Passo a passo, Passo 11) |
| D) `@Override` é obrigatória para sobrescrever | F | É opcional: só pede ao compilador que confira |
| E) `RuntimeException` é não checada | **V** | Passo a passo, Passo 6 |

**Regra:** em V ou F, desconfie de palavras absolutas como **"precisamente"**, **"obrigatória"**, **"sempre"** e **"nunca"**: elas costumam marcar a afirmação falsa.

### Sua vez
V ou F: (a) "O bloco `finally` sempre é executado." (b) "Uma exceção checada pode ser ignorada pelo programador." (c) "`join()` faz a thread que o chama esperar a outra terminar."

> [!TIP]
> **Resposta: (a) F, (b) F, (c) V.** (a) tem o "sempre": o `finally` não roda com `System.exit()` (Passo 3). (b) a checada **não pode** ser ignorada: sem `try/catch` ou `throws`, não compila. (c) é a definição do `join()`.

---

## Passo 12: O que volta da 1ª prova

**A ideia:** como a prova é cumulativa, estes pontos da 1ª prova podem voltar misturados com exceções e threads. Analogia: a revisão das fundações antes de subir o andar novo.

| Assunto | A regra | Onde aprofundar |
| :--- | :--- | :--- |
| **Pacote** | Domínio ao contrário + projeto, minúsculas, sem `www`: `www.soundwave.com` + MusicBox vira `com.soundwave.musicbox` | Módulo 7, Passo 1 |
| **`this(...)` e `super(...)`** | Chamam outro construtor (da própria classe ou do pai); só podem ser a **primeira linha** | Módulo 7, Passo 2 |
| **Sobrecarga** | Mesmo nome, **parâmetros diferentes**; mudar só o retorno não compila | Módulo 7, Passo 3 |
| **Sobrescrita** | Mesmo nome e mesmos parâmetros, no filho; vale o **objeto real** | Módulo 2, Passos 12 e 13 |
| **Fora do polimorfismo** | `private`, `static` e `final` não são sobrescritos | Módulo 7, Passo 4 |
| **`@Override`** | Opcional, mas recomendada | Módulo 2, Passo 12 |
| **Tipo da variável e objeto real** | A variável decide o que **compila**; o objeto decide o que **roda** | Módulo 2, Passo 13; e o Passo 7 daqui |
| **Classe abstrata** | Não instancia; o método abstrato obriga a filha concreta a implementar | Passo a passo, Passo 15 |

**Regra:** toda questão nova pode esconder uma regra velha. Ao ler uma questão de exceção ou thread, procure também o `private`, o `this(...)`, o tipo da variável e a classe abstrata.

### Sua vez
O sistema `Vendas` do site `www.lojaonline.com.br` fica em que pacote?

> [!TIP]
> **Resposta: `br.com.lojaonline.vendas`.** O `www` sai e a ordem inverte inteira, então o `.br`, que estava no fim, vem primeiro. Depois o nome do sistema, tudo em minúsculas.

---

## Passo 13: A AV2 resolvida (o modelo da prova final)

**A ideia:** o professor avisou que a **prova final segue o estilo da AV2**: criar uma classe, analisar um código e conteúdo aplicado. Então a AV2 é o melhor treino que existe. Analogia: o jogo de volta do campeonato, contra o mesmo time; vale estudar o jogo de ida lance por lance.

| Questão | Formato | Vale | Assunto |
| :--- | :--- | :--- | :--- |
| 01 | Escrever a classe `Curso` como **entidade JPA** | 3,0 | Encapsulamento, sobrecarga de construtores, `@Entity`, `@Id`, pacote, `@Override toString` |
| 02 | "O que acontece ao compilar e executar?" | 1,0 | Exceção checada sem `throws` |
| 03 | V ou F, escolher a sequência | 0,8 | Threads |
| 04 | Marque **todas** as corretas | 1,2 | Spring Boot e JPA |

### Questão 02: compila? (resposta: **F, erro de compilação**)

```java
1   class SaldoInsuficienteException extends Exception {
2       public SaldoInsuficienteException(String msg) { super(msg); }
3   }
4
5   public class Conta {
6       public static void sacar(double saldo, double valor) {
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

O dedo, só que fazendo as perguntas do **compilador** antes de executar qualquer coisa:

| Pergunta | Onde olhar | Resposta |
| :--- | :--- | :--- |
| A exceção é checada? | Linha 1: `extends Exception`, e não `RuntimeException` | **Sim** |
| Quem lança, trata ou avisa? | Linha 8 lança; a linha 6 **não tem `throws`** e não há `try` em volta | **Não**: erro na linha 8 |
| O `catch` da linha 16 é possível? | `sacar` não declara essa checada | **Não**: segundo erro, na linha 16 |

O `javac` acusou exatamente os dois: *unreported exception SaldoInsuficienteException; must be caught or declared to be thrown* (linha 8) e *exception SaldoInsuficienteException is never thrown in body of corresponding try statement* (linha 16).

**A pegadinha:** a alternativa A ("Imprime Saldo insuficiente") é o que o código imprimiria **se compilasse**. Com `throws SaldoInsuficienteException` na linha 6, ele compila e imprime exatamente isso (conferido). O professor montou a questão para quem pula a pergunta "compila?".

**Regra:** antes de responder "o que imprime", pergunte "compila?". Exceção que herda de `Exception` exige `throws` em quem lança (Passo a passo, Passos 6 e 7).

### Questão 03: V ou F sobre threads (resposta: **F, que é F, V, F**)

| Afirmação | V ou F | Por quê |
| :--- | :--- | :--- |
| Depois de terminar, uma thread pode ser reiniciada com `start()` | **F** | O segundo `start()` lança `IllegalThreadStateException` (Passo 8) |
| `join()` faz a thread que o chama esperar a outra terminar | **V** | É a definição do `join()` (Passo a passo, Passo 11) |
| A JVM **sempre** garante a ordem de threads de mesma prioridade | **F** | Ninguém garante ordem entre threads, nem com prioridade; e tem o "sempre" (Passo 11) |

### Questão 04: marque as corretas (resposta: **C e D**)

| Afirmação | V ou F | Conferido |
| :--- | :--- | :--- |
| A) O tipo do ID em `JpaRepository<T, ID>` pode ser primitivo, como `long` ou `int` | F | `JpaRepository<Produto, long>` **não compila**: *unexpected type, required: reference*. Generics só aceitam classes: use `Long` |
| B) O Spring Boot exige um Tomcat externo instalado | F | O Tomcat vem **embutido**: o projeto do Módulo 6 sobe sozinho e o log mostra *Tomcat initialized with port 8092* |
| C) Uma interface que estende `JpaRepository` não precisa ser implementada à mão | **V** | O Spring cria a implementação em tempo de execução (Módulo 6, Passo 8) |
| D) `@Controller` é uma especialização de `@Component` | **V** | A própria anotação `@Controller` é marcada com `@Component` (conferido por reflexão: `true`). O mesmo vale para `@Service` e `@Repository` |
| E) `@Table` é obrigatória; sem ela, o projeto não compila | F | Sem `@Table` compila e sobe; a tabela só ganha o nome da classe (`create table produto`) |
| F) `@Entity` pode ser omitida se a classe tiver `@Id` | F | Sem `@Entity`, a aplicação **não sobe**: *Not a managed type: class ...Produto* |

### Questão 01: a classe `Curso` (o molde da entidade JPA)

O enunciado: plataforma **eduplataforma**, site **www.edusystems.com.br**; classe que guarda **id, título e valor**; encapsulamento; **dois construtores** (um sem parâmetros e um com **todas** as variáveis de instância); anotações para **entidade JPA**, **id com incremento automático** e ao **sobrescrever**; pacote pela regra "URL + projeto + pacote das classes salvas no banco"; e um `toString`. Sem Lombok, sem imports.

Este código foi compilado dentro de um projeto Spring Boot:

```java
1   package br.com.edusystems.eduplataforma.model;
2
3   @Entity
4   public class Curso {
5
6       @Id
7       @GeneratedValue(strategy = GenerationType.IDENTITY)
8       private Long id;
9       private String titulo;
10      private double valor;
11
12      public Curso() {
13      }
14
15      public Curso(Long id, String titulo, double valor) {
16          this.id = id;
17          this.titulo = titulo;
18          this.valor = valor;
19      }
20
21      public Long getId() { return id; }
22      public void setId(Long id) { this.id = id; }
23
24      public String getTitulo() { return titulo; }
25      public void setTitulo(String titulo) { this.titulo = titulo; }
26
27      public double getValor() { return valor; }
28      public void setValor(double valor) { this.valor = valor; }
29
30      @Override
31      public String toString() {
32          return "Curso [id=" + id + ", titulo=" + titulo + ", valor=" + valor + "]";
33      }
34  }
```

| Requisito do enunciado | Linha | O detalhe |
| :--- | :--- | :--- |
| Pacote: URL + projeto + pacote das entidades | 1 | `www.edusystems.com.br` sem o `www` e invertido dá `br.com.edusystems`; mais o projeto, `eduplataforma`; mais o pacote das classes salvas no banco, `model` (o nome do exemplo de cadastro de clientes do professor) |
| Entidade JPA | 3 | `@Entity`: sem ela, a aplicação nem sobe (Questão 04, F) |
| Id com incremento automático | 6 e 7 | `@Id` marca a chave; `@GeneratedValue(strategy = GenerationType.IDENTITY)` deixa o **banco** gerar 1, 2, 3... |
| Tipo do id | 8 | `Long`, e não `long`: o `JpaRepository<Curso, Long>` só aceita classe (Questão 04, A), e um curso novo começa com id `null` |
| Encapsulamento | 8 a 10, 21 a 28 | Atributos `private`, com getter e setter |
| Construtor sem parâmetros | 12 | Pedido pelo enunciado **e** exigido pelo JPA para ler do banco (Módulo 6, Passo 7) |
| Construtor com todas as variáveis | 15 | "Todas as variáveis de instância" inclui o `id` |
| Anotação ao sobrescrever | 30 | `toString` vem de `Object`: escrevê-lo é sobrescrever, então leva `@Override` |

**Regra:** o molde da entidade é **pacote (URL invertida + projeto + `model`) → `@Entity` → `@Id` + `@GeneratedValue(IDENTITY)` num `Long id` → atributos `private` → construtor vazio → construtor completo → getters e setters → `@Override toString`**.

### Sua vez
Escreva **no papel**, sem olhar, a entidade `Aluno` (id, nome e mensalidade) do sistema **matriculaweb** da empresa **www.escolaonline.com.br**, com os mesmos requisitos da Questão 01.

> [!TIP]
> **Resposta (compilada num projeto Spring Boot):**
> ```java
> package br.com.escolaonline.matriculaweb.model;
>
> @Entity
> public class Aluno {
>
>     @Id
>     @GeneratedValue(strategy = GenerationType.IDENTITY)
>     private Long id;
>     private String nome;
>     private double mensalidade;
>
>     public Aluno() {
>     }
>
>     public Aluno(Long id, String nome, double mensalidade) {
>         this.id = id;
>         this.nome = nome;
>         this.mensalidade = mensalidade;
>     }
>
>     public Long getId() { return id; }
>     public void setId(Long id) { this.id = id; }
>
>     public String getNome() { return nome; }
>     public void setNome(String nome) { this.nome = nome; }
>
>     public double getMensalidade() { return mensalidade; }
>     public void setMensalidade(double mensalidade) { this.mensalidade = mensalidade; }
>
>     @Override
>     public String toString() {
>         return "Aluno [id=" + id + ", nome=" + nome + ", mensalidade=" + mensalidade + "]";
>     }
> }
> ```
> Confira três pontos fáceis de errar: o pacote começa por `br` (o `.br` do fim vem para a frente); o id é `Long` e tem as **duas** anotações; e existem os **dois** construtores, o vazio inclusive.

---

## Passo 14: Os pilares da POO (a teoria que o professor indicou)

**A ideia:** depois da AV2, o professor indicou estudar a **teoria** destes tópicos e **praticar escrevendo as construções no papel**: classe e objeto, construtor, get e set, encapsulamento, abstração e polimorfismo. Eles aparecem de dois jeitos na prova: como **definição** (V ou F, "marque as corretas") e como **código que você escreve** (a discursiva). Este passo junta os dois num lugar só. Analogia: a planta de uma casa. Cada pilar é uma parte da planta, e a prova pede tanto o nome da parte quanto o desenho dela.

### Cada pilar numa frase

| Conceito | Numa frase (para a teoria) | Analogia | No código | Onde estudar |
| :--- | :--- | :--- | :--- | :--- |
| **Classe e objeto** | A classe é o **molde**; o objeto é uma **instância** criada a partir dele com `new`, com os seus próprios valores | A forma e o bolo: uma forma, vários bolos | `class Animal` é a classe; `new Cachorro("Rex")` cria um objeto | Módulo 2, Passos 1 e 2 |
| **Abstração** | Representar só o que **importa para o sistema** e esconder o resto; em Java, aparece como **classe abstrata** e **interface** | O mapa do metrô: mostra as estações e ignora as ruas | `abstract class Animal` com `public abstract String som();` | Módulo 2, Passos 17 e 18; Módulo 7, Passo 11 |
| **Encapsulamento** | Os dados ficam **escondidos** (`private`) e o acesso passa por métodos (**get** e **set**), que podem conferir o valor | O caixa eletrônico: você não mexe no cofre, só pelos botões | `private String nome;` + `getNome()` e `setNome(...)` | Módulo 2, Passo 7; Módulo 8 teoria, Passo 6 |
| **Herança** | Uma classe **filha** reaproveita o que a **mãe** tem, numa relação "**é um**" | O Cachorro **é um** Animal | `class Cachorro extends Animal` + `super(nome)` | Módulo 2, Passos 10 e 11 |
| **Polimorfismo** | A **mesma chamada** faz coisas diferentes, conforme o **objeto real**; vem da **sobrescrita** | O botão "tocar" do controle: cada aparelho toca do seu jeito | `Animal a = new Gato(...)` e `a.som()` roda a versão do Gato | Módulo 2, Passos 13 a 15; Módulo 7, Passo 4 |

**Abstração tem dois sentidos, e a prova pode cobrar os dois.** O sentido amplo é o da modelagem: num sistema de matrícula, o `Aluno` tem nome e matrícula, mas não a cor do cabelo, porque isso não importa para o sistema. O sentido do Java é a palavra `abstract`: uma classe que **não vira objeto** e serve de molde para as filhas.

### Os cinco num código só

```java
1   abstract class Animal {
2       private String nome;
3
4       public Animal(String nome) {
5           this.nome = nome;
6       }
7
8       public String getNome() { return nome; }
9       public void setNome(String nome) { this.nome = nome; }
10
11      public abstract String som();
12  }
13
14  class Cachorro extends Animal {
15      public Cachorro(String nome) {
16          super(nome);
17      }
18
19      @Override
20      public String som() { return "Au au"; }
21  }
22
23  class Gato extends Animal {
24      public Gato(String nome) {
25          super(nome);
26      }
27
28      @Override
29      public String som() { return "Miau"; }
30  }
31
32  public class Zoologico {
33      public static void main(String[] args) {
34          Animal[] bichos = { new Cachorro("Rex"), new Gato("Mimi") };
35          for (Animal a : bichos) {
36              System.out.println(a.getNome() + ": " + a.som());
37          }
38      }
39  }
```

| Linha | Pilar | O que mostra |
| :--- | :--- | :--- |
| 1 e 11 | Abstração | `abstract class`: ninguém cria um "Animal genérico". O método `som()` não tem corpo: cada filha é **obrigada** a escrever o seu |
| 2 | Encapsulamento | `private`: fora da classe, ninguém mexe no `nome` direto |
| 4 a 6 | Construtor | Mesmo nome da classe, **sem tipo de retorno**; roda no `new` |
| 8 e 9 | Encapsulamento | O get devolve; o set recebe e guarda com `this.nome = nome` |
| 14 e 16 | Herança | `extends Animal`; o `super(nome)` chama o construtor da mãe, que guarda o nome |
| 19 e 20 | Polimorfismo | `@Override`: a filha troca o `som()` da mãe |
| 34 | Classe e objeto | Dois objetos (`new`) de classes diferentes, guardados em caixas do tipo da **mãe** |
| 36 | Polimorfismo | A **mesma linha** imprime `Au au` e depois `Miau`: quem decide é o objeto real |

Saída (conferida no JDK):

```
Rex: Au au
Mimi: Miau
```

**Regra:** o tipo da variável decide o que compila; o objeto real decide o que roda (Módulo 2, Passo 13).

### Construtor, get e set: as regras de escrita

| Peça | Como se escreve | Exemplo |
| :--- | :--- | :--- |
| Construtor | `public` + **nome da classe** + parâmetros. **Sem** tipo de retorno, nem `void` | `public Animal(String nome) { this.nome = nome; }` |
| Getter | Devolve o atributo, **sem** parâmetro. Nome: `get` + atributo com a 1ª letra maiúscula (`is` para `boolean`) | `public String getNome() { return nome; }` |
| Setter | `void`, **recebe** um parâmetro do tipo do atributo e guarda com `this` | `public void setNome(String nome) { this.nome = nome; }` |

### Método `public` e método `private`

O `private` do atributo também vale para o método. O método `public` é o "cardápio": o que **outras classes** podem chamar. O método `private` é um **ajudante interno**, que só a própria classe chama. Analogia: no restaurante, o cliente pede pelo cardápio; cortar e temperar acontece na cozinha, onde ele não entra.

```java
1   class Conta {
2       private double saldo;
3
4       public void depositar(double valor) {
5           if (valorValido(valor)) {
6               saldo = saldo + valor;
7           }
8       }
9
10      public double getSaldo() { return saldo; }
11
12      private boolean valorValido(double valor) {
13          return valor > 0;
14      }
15  }
```

| Chamada | De onde | Compila? |
| :--- | :--- | :--- |
| `valorValido(valor)` (linha 5) | De dentro da `Conta` | **Sim**: o `public` usa o ajudante `private` da mesma classe |
| `c.depositar(100)` | De outra classe, como o `main` | **Sim**: é `public` |
| `c.valorValido(10)` | De outra classe | **Não**: *valorValido(double) has private access in Conta* (conferido) |

Com `depositar(100)` e depois `depositar(-50)`, o saldo fica em `100.0`: o ajudante barra o valor negativo.

**Regra:** `private` quer dizer "só dentro desta classe", em atributo **ou** método. O que o mundo de fora usa fica `public`; o detalhe interno fica `private`. E método `private` não é herdado, por isso **não** é sobrescrito (Passo a passo, Passo 9).

### As pegadinhas de V ou F (todas conferidas no JDK)

| Afirmação | V ou F | Por quê |
| :--- | :--- | :--- |
| Classe abstrata pode ser instanciada com `new` | F | *Animal is abstract; cannot be instantiated* |
| Classe abstrata pode ter construtor | **V** | O `Animal` acima tem; a filha o chama com `super(nome)` |
| Todo método de uma classe abstrata é abstrato | F | `getNome()` e `setNome()` têm corpo |
| Um "construtor" com `void` continua sendo construtor | F | Com `void`, vira um **método** com o nome da classe; o `new P("Ana")` deixa de compilar |
| Se escrevo um construtor com parâmetros, o construtor vazio continua existindo | F | O Java só cria o vazio quando você **não escreve nenhum**: `new Q()` deixa de compilar. Por isso a entidade JPA tem os dois |
| Encapsular é deixar os atributos `public` para facilitar o acesso | F | É o contrário: `private` + get e set |
| Um objeto é uma instância de uma classe | **V** | É a definição |
| Polimorfismo depende de sobrescrita | **V** | Sem a filha trocar o método, todas fariam a mesma coisa |
| Um método `private` pode ser chamado por outra classe | F | Não compila: *has private access* |
| Um método `public` pode chamar um método `private` da mesma classe | **V** | É para isso que o ajudante `private` existe |

### Treino no papel (o que o professor pediu)

Escreva cada construção **à mão**, sem olhar, e só depois confira com o código acima ou digite e rode:

1. Uma classe com três atributos `private`, construtor vazio, construtor completo, get e set de todos e `@Override toString`.
2. Uma classe com um método `public` que usa um método ajudante `private`, como a `Conta` acima.
3. Uma classe `abstract` com um método `abstract` e duas filhas que o sobrescrevem, cada uma com `super(...)` no construtor.
4. Um `main` com um vetor do tipo da mãe, objetos das filhas e um laço que chama o método sobrescrito.
5. A entidade `Curso` da AV2 (Passo 13).

### Sua vez
Escreva no papel a classe abstrata `Forma`, com o atributo `private String nome`, um construtor que recebe o nome, o get do nome e o método abstrato `double area()`. Depois, a filha `Quadrado`, com o atributo `private double lado`, um construtor que recebe nome e lado, e a `area()` sobrescrita. Por fim, diga qual pilar aparece em cada parte.

> [!TIP]
> **Resposta:**
>
> ```java
> abstract class Forma {
>     private String nome;
>
>     public Forma(String nome) {
>         this.nome = nome;
>     }
>
>     public String getNome() { return nome; }
>
>     public abstract double area();
> }
>
> class Quadrado extends Forma {
>     private double lado;
>
>     public Quadrado(String nome, double lado) {
>         super(nome);
>         this.lado = lado;
>     }
>
>     @Override
>     public double area() { return lado * lado; }
> }
> ```
>
> Abstração: `abstract class Forma` e `abstract double area()`. Encapsulamento: os `private` e o `getNome()`. Herança: `extends Forma` e `super(nome)`, que vem **antes** do `this.lado = lado`. Polimorfismo: o `@Override` da `area()`, que faz `Forma f = new Quadrado("q", 3); f.area()` devolver `9.0`.

---

## Resumo

| Passo | A regra |
| :--- | :--- |
| 1 | Leia a mensagem vermelha: exceção, mensagem, linha. Erro de programação se **corrige**, não se trata |
| 2 | `Throwable` tem duas filhas: `Exception` e `Error`. `catch (Exception e)` não pega `Error` |
| 3 | `try` sozinho não compila; `catch` de checada impossível não compila; `finally` roda até com `return` e só não roda com `System.exit()` |
| 4 | Exceção própria: `extends Exception` + dois construtores com `super(...)`; `getMessage()` devolve a mensagem |
| 5 | Parâmetro inválido → `IllegalArgumentException`; regra de negócio ou ambiente → checada |
| 6 | Setter valida; construtor chama os setters; `null` testado primeiro |
| 7 | O tipo da variável decide quais `catch` compilam; o objeto real decide o que roda |
| 8 | `start()` uma vez; `sleep` é `static` e pausa a thread atual; prioridade e `yield` são sugestões |
| 9 | Classe que já herda → `implements Runnable` + `new Thread(this).start()` |
| 10 | Controller → Service → Repository; `JpaRepository<Entidade, TipoDoId>`; `save` insere ou atualiza |
| 11 | A prova é cumulativa; palavras absolutas costumam ser falsas |
| 12 | Toda questão nova pode esconder uma regra da 1ª prova |
| 13 | Antes de "o que imprime", pergunte "compila?"; entidade JPA = pacote + `@Entity` + `@Id` `@GeneratedValue` num `Long` + dois construtores + `@Override toString` |
| 14 | Classe é o molde, objeto é a instância; abstração = só o essencial (`abstract`); encapsulamento = `private` + get e set (método `private` é ajudante interno); polimorfismo = sobrescrita + objeto real; construtor não tem tipo de retorno |

## Checklist final (leia antes de entrar na sala)

- [ ] Sei desenhar a árvore `Throwable` → `Error` / `Exception` → `RuntimeException`.
- [ ] Sei dizer se uma exceção é checada ou não checada, e o que o compilador exige de cada uma.
- [ ] `catch` específico **antes** do genérico; só **um** `catch` roda; o resto do `try` é abandonado.
- [ ] `finally` roda até com `return`; não roda com `System.exit()`.
- [ ] `throw new X()` lança (no corpo); `throws X` avisa (na assinatura).
- [ ] Sobrescrita: o filho pode avisar a mesma, uma filha ou nenhuma; nunca uma mais genérica.
- [ ] Exceção própria: `extends Exception` + dois construtores com `super(...)`.
- [ ] Validação de parâmetro → `IllegalArgumentException`; regra de negócio → checada.
- [ ] Construtor chama os setters; `null` testado antes do `.equals`.
- [ ] `start()` cria a thread; `run()` direto **não** cria. `start()` só uma vez.
- [ ] `sleep` e `join` lançam `InterruptedException` (checada). Dentro do `run()`, não dá para usar `throws`.
- [ ] `Runnable` quando a classe já herda de outra (o *Jungle Hunt*).
- [ ] Dado compartilhado entre threads → `synchronized`.
- [ ] Spring: Entity, Repository, Service, Controller; `save` insere ou atualiza.
- [ ] `private` fica fora do polimorfismo: dentro do pai, vale a versão do pai.
- [ ] O tipo da variável decide o que compila; o objeto real decide o que roda.
- [ ] Sei escrever de memória o molde da classe `Livro`.
- [ ] `@Override` é opcional; `sleep` garante "pelo menos", não "precisamente".
- [ ] Antes de "o que imprime", pergunto "compila?": checada sem `throws` não compila.
- [ ] Sei escrever de memória a entidade `Curso`: pacote `br.com.empresa.projeto.model`, `@Entity`, `@Id` + `@GeneratedValue(strategy = GenerationType.IDENTITY)` num `Long id`, construtor vazio e completo, getters e setters, `@Override toString`.
- [ ] `@Controller`, `@Service` e `@Repository` são especializações de `@Component`; `@Table` é opcional; sem `@Entity` ou sem `@Id`, a aplicação não sobe; o Tomcat vem embutido; o ID do `JpaRepository` é `Long`, nunca `long`.
- [ ] Sei definir numa frase classe e objeto, abstração, encapsulamento, herança e polimorfismo, e apontar cada um num código.
- [ ] Construtor: nome da classe, sem tipo de retorno (com `void` vira método); escrevendo um com parâmetros, o vazio some. Classe abstrata não faz `new`, mas pode ter construtor.
