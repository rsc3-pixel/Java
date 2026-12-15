# Módulo 2: Orientação a Objetos, um passo de cada vez

No Módulo 1, tudo morava dentro do `main`. Isso serve para programas pequenos. Num sistema de verdade (alunos, contas, produtos), você precisa de um jeito de **juntar os dados de uma coisa e as ações dessa coisa no mesmo lugar**. Esse jeito é a **Orientação a Objetos** (POO), e ela é o centro das provas de POO.

O formato é o mesmo do Módulo 1:

1. **Uma ideia só**, com uma analogia.
2. **Código com as linhas numeradas.**
3. **O "dedo":** a tabela que mostra, linha por linha, o que acontece.
4. **A regra numa frase.**
5. **Sua vez**, com a resposta escondida. **Tente no papel antes de abrir.**

> [!IMPORTANT]
> Este módulo usa muito o **Passo 3 do Módulo 1** (`=` copia o valor) e o **Passo 9** (`String` guarda um endereço). Se não lembrar deles, releia antes.

---

## Passo 1: Classe e objeto (a forma e o bolo)

**A ideia:** uma **classe** é a **forma de bolo**: descreve o formato, mas não é um bolo. Um **objeto** é **um bolo feito com a forma**. Com uma forma você faz quantos bolos quiser, e cada um pode ter um recheio diferente.

A classe diz duas coisas:
* o que cada objeto **tem** (os **atributos**, que são variáveis dentro da classe);
* o que cada objeto **faz** (os **métodos**).

```java
1   class Cachorro {
2       String nome;                 // atributo: todo cachorro TEM nome
3       int idade;                   // atributo: todo cachorro TEM idade
4
5       void latir() {               // método: todo cachorro SABE latir
6           System.out.println(nome + " diz au au");
7       }
8   }
```

Agora, no `main`, fazemos os bolos:

```java
10  Cachorro a = new Cachorro();
11  a.nome = "Rex";
12  a.idade = 3;
13  Cachorro b = new Cachorro();
14  b.nome = "Bob";
15  a.latir();
16  b.latir();
17  System.out.println(b.idade);
```

Desmontando a linha 10:

| Pedaço | O que significa |
| :--- | :--- |
| `Cachorro` | o **tipo** da caixa: ela vai guardar um cachorro |
| `a` | o nome da caixa |
| `new Cachorro()` | **faça um bolo novo** com a forma `Cachorro` |

E o **ponto** (`a.nome`, `a.latir()`) quer dizer "**do objeto `a`**": `a.nome` é "o nome do cachorro `a`".

| Linha | O que acontece | Cachorro `a` | Cachorro `b` |
| :--- | :--- | :--- | :--- |
| 10 | nasce um cachorro, com os atributos **vazios** | nome=`null`, idade=0 | |
| 11 e 12 | preenche o `a` | nome=Rex, idade=3 | |
| 13 | nasce **outro** cachorro, independente | Rex, 3 | nome=`null`, idade=0 |
| 14 | preenche só o `b` | Rex, 3 | nome=Bob, idade=0 |
| 15 | `latir` usa o `nome` **do `a`** | | imprime `Rex diz au au` |
| 16 | `latir` usa o `nome` **do `b`** | | imprime `Bob diz au au` |
| 17 | ninguém mexeu na idade do `b` | | imprime `0` |

**Regras:**
* Cada `new` cria um objeto **novo**, com os **seus próprios** atributos.
* Atributo que ninguém preencheu começa com o **valor padrão**: `0` para números, `false` para `boolean`, `null` para `String` e outros objetos.
* Dentro do método, `nome` significa "o nome **do objeto que está antes do ponto**".

### Sua vez
```java
Cachorro c = new Cachorro();
c.latir();
```

> [!TIP]
> **Resposta: `null diz au au`.** Ninguém preencheu o `nome` do `c`, então ele vale `null` (o padrão de `String`). Não dá erro: concatenar `null` num texto apenas escreve "null".

---

## Passo 2: A caixa guarda o endereço (referência)

**A ideia:** a caixa `a` **não guarda o cachorro**. Ela guarda o **endereço** de onde o cachorro mora, como o Módulo 1 mostrou com `String`. Analogia: a caixa é um **controle remoto**, e o objeto é a **televisão**. `Cachorro b = a;` não cria uma TV nova: faz **um segundo controle da mesma TV**.

```java
1   Cachorro a = new Cachorro();
2   a.nome = "Rex";
3   Cachorro b = a;
4   b.nome = "Thor";
5   System.out.println(a.nome);
6   System.out.println(a == b);
7   Cachorro c = new Cachorro();
8   c.nome = "Thor";
9   System.out.println(a == c);
```

| Linha | O que acontece | Objetos que existem |
| :--- | :--- | :--- |
| 1 e 2 | um cachorro (vamos chamar de **TV1**), nome Rex; `a` aponta para ele | TV1 (Rex) |
| 3 | `=` copia **o endereço**: agora `b` também aponta para a TV1 | TV1 (Rex) |
| 4 | muda o nome **da TV1**, usando o controle `b` | TV1 (Thor) |
| 5 | `a` aponta para a mesma TV1 | imprime `Thor` |
| 6 | `==` em objetos compara **endereços**: mesmo endereço | imprime `true` |
| 7 e 8 | outro `new`: **TV2**, também chamada Thor | TV1 (Thor), TV2 (Thor) |
| 9 | endereços diferentes, mesmo com o nome igual | imprime `false` |

**Regras:**
* `b = a` com objetos **não copia o objeto**; copia o endereço. Mexer por `b` muda o que `a` vê.
* `==` em objetos pergunta "**é o mesmo objeto?**", nunca "têm o mesmo conteúdo?".

### Sua vez
Lembre do Passo 18 do Módulo 1: o método recebe **uma cópia** do que você passa. Aqui, o que é copiado é o endereço.
```java
1   static void renomeia(Cachorro x) { x.nome = "Max"; }
2   static void troca(Cachorro x) { x = new Cachorro(); x.nome = "Zeca"; }
3
4   Cachorro d = new Cachorro();
5   d.nome = "Rex";
6   renomeia(d);
7   System.out.println(d.nome);
8   troca(d);
9   System.out.println(d.nome);
```

> [!TIP]
> **Resposta: `Max` e depois `Max`.**
> Na linha 6, `x` recebe uma cópia do **endereço** de `d`: é um segundo controle da mesma TV. Mudar `x.nome` muda o cachorro de `d`. Imprime `Max`.
> Na linha 8, o método faz `x = new Cachorro()`: o controle `x` passa a apontar para **outra TV**. O `Zeca` vai para esse cachorro novo, que some quando o método acaba. O `d` nunca deixou de apontar para o cachorro original, que continua `Max`.

---

## Passo 3: O método mexe no objeto que está antes do ponto

**A ideia:** um método de objeto trabalha **com os atributos de quem o chamou**. `c1.depositar(100)` mexe no saldo **do `c1`**, e de mais ninguém.

```java
1   class Conta {
2       double saldo;
3       void depositar(double v) {
4           saldo = saldo + v;
5       }
6   }
7
8   Conta c1 = new Conta();
9   Conta c2 = new Conta();
10  c1.depositar(100);
11  c2.depositar(50);
12  c1.depositar(30);
13  System.out.println(c1.saldo + " " + c2.saldo);
```

| Linha | Quem chamou | `saldo` do `c1` | `saldo` do `c2` |
| :--- | :--- | :--- | :--- |
| 8 e 9 | | 0.0 | 0.0 |
| 10 | `c1`: a linha 4 roda com o saldo **do c1** | 100.0 | 0.0 |
| 11 | `c2` | 100.0 | 50.0 |
| 12 | `c1` de novo | 130.0 | 50.0 |
| 13 | | imprime `130.0 50.0` | |

**Regra:** o mesmo código (a linha 4) serve para todos os objetos; o que muda é **de quem** é o atributo, e isso é decidido pelo que vem antes do ponto.

### Sua vez
Depois da linha 13, roda `c2 = c1; c2.depositar(5);`. Quanto valem `c1.saldo` e `c2.saldo`?

> [!TIP]
> **Resposta: 135.0 e 135.0.** `c2 = c1` faz `c2` apontar para a **mesma conta** do `c1` (Passo 2). O depósito de 5 vai para essa conta, que os dois enxergam. A conta antiga do `c2`, com 50, ficou sem nenhum controle apontando para ela.

---

## Passo 4: Construtor (o objeto nasce pronto)

**A ideia:** nos passos anteriores o objeto nascia vazio e você preenchia campo a campo. É fácil esquecer um. O **construtor** é um bloco que **roda sozinho no `new`** e obriga o objeto a nascer preenchido. Analogia: a ficha de matrícula. Sem preencher a ficha, você não vira aluno.

Como reconhecer um construtor:
* tem **o mesmo nome da classe**;
* **não tem tipo de retorno**, nem `void`.

```java
1   class Aluno {
2       String nome;
3       double nota;
4
5       Aluno(String n) {                       // construtor
6           System.out.println("construtor");
7           nome = n;
8           nota = 0;
9       }
10  }
11
12  System.out.println("antes");
13  Aluno x = new Aluno("Ana");
14  System.out.println("depois " + x.nome);
```

| Linha | O que acontece | Saída |
| :--- | :--- | :--- |
| 12 | | `antes` |
| 13 | o `new` cria o objeto e **o dedo pula para o construtor** com `n` = "Ana" | |
| 6 a 8 | roda o construtor: imprime e preenche | `construtor` |
| 13 | o dedo volta: `x` recebe o endereço do aluno pronto | |
| 14 | | `depois Ana` |

**A pegadinha mais comum de prova:** se você **não escreve nenhum** construtor, o Java cria um vazio, invisível (`Aluno() { }`). Mas, **no momento em que você escreve um**, o invisível **desaparece**. Com a classe acima, `new Aluno()` (sem nome) **não compila**.

**Regras:** construtor = nome da classe e sem retorno; roda uma vez, no `new`. Escreveu algum construtor? O vazio invisível deixou de existir.

### Sua vez
A classe `Produto` tem **só** este construtor: `Produto(String nome, double preco)`. Quais linhas compilam?
1. `new Produto();`
2. `new Produto("Caneta", 2.5);`
3. `new Produto("Caneta");`

> [!TIP]
> **Resposta: só a 2.** O construtor exige exatamente um `String` e um `double`. A 1 não compila porque o construtor vazio sumiu quando o outro foi escrito. A 3 não compila porque falta o preço.

---

## Passo 5: `this` (quando o parâmetro e o atributo têm o mesmo nome)

**A ideia:** é comum dar ao parâmetro o mesmo nome do atributo (`nome` e `nome`). Aí surgem **duas caixas com a mesma etiqueta**, e o Java sempre escolhe **a mais próxima**, que é o parâmetro. `this.nome` quer dizer "**o atributo `nome` deste objeto**". Analogia: duas pessoas chamadas Ana na sala; `this.nome` é "a Ana **da casa**", não a visita.

```java
1   class Aluno {
2       String nome;
3       Aluno(String nome) {
4           nome = nome;          // ERRADO
5       }
6   }
7   System.out.println(new Aluno("Ana").nome);
```

| Linha | O que acontece |
| :--- | :--- |
| 3 | existem duas caixas `nome`: o **atributo** (vazio, `null`) e o **parâmetro** ("Ana") |
| 4 | os dois `nome` são o **parâmetro** (o mais próximo): copia "Ana" para ele mesmo. O atributo não é tocado |
| 7 | imprime `null` |

Corrigido:

```java
4           this.nome = nome;     // atributo deste objeto = parâmetro
```

Agora imprime `Ana`.

**Regra:** dentro de um método ou construtor, `nome` sozinho é a caixa **mais próxima** (o parâmetro, se houver um com esse nome). `this.nome` é sempre **o atributo**. Compila sem o `this`, mas não faz o que você quer.

### Sua vez
Se o construtor fosse `Aluno(String n) { nome = n; }`, precisaria de `this`?

> [!TIP]
> **Resposta: não.** Os nomes são diferentes (`n` e `nome`), então `nome` só pode ser o atributo. O `this` só é **necessário** quando há conflito de nomes. Mesmo assim, muitos programadores (e o professor) escrevem `this.nome` sempre, para deixar claro.

---

## Passo 6: Dois construtores e o `this(...)`

**A ideia:** uma classe pode ter **vários construtores**, com parâmetros diferentes (é a sobrecarga do Módulo 1, Passo 19). Para não repetir código, o construtor curto **chama o completo** com `this(...)`, passando um valor padrão no lugar do que falta. Analogia: o "combo padrão" da lanchonete. Pediu só o lanche? O atendente preenche o resto com o padrão.

```java
1   class Produto {
2       String nome;
3       double preco;
4
5       Produto(String nome) {
6           this(nome, 10.0);                 // chama o construtor da linha 10
7           System.out.println("curto");
8       }
9
10      Produto(String nome, double preco) {
11          this.nome = nome;
12          this.preco = preco;
13          System.out.println("completo");
14      }
15  }
16
17  Produto p = new Produto("Caneta");
18  System.out.println(p.preco);
```

| Passo | Onde o dedo está | O que acontece | Saída |
| :--- | :--- | :--- | :--- |
| 1 | linha 17 | só um texto: o Java escolhe o construtor de **um** parâmetro (linha 5) | |
| 2 | linha 6 | `this("Caneta", 10.0)`: o dedo **pula** para o construtor da linha 10 | |
| 3 | linhas 11 a 13 | preenche nome e preço, imprime | `completo` |
| 4 | linha 7 | o dedo **volta** e termina o construtor curto | `curto` |
| 5 | linha 18 | | `10.0` |

**Regra:** `this(...)` chama outro construtor da **mesma classe** e precisa ser **a primeira linha** do construtor. Qualquer coisa antes dele (até um `println`) faz **não compilar**.

### Sua vez
Troque a ordem das linhas 6 e 7 (o `println` antes do `this`). O que acontece?

> [!TIP]
> **Resposta: não compila.** O erro é *call to this must be first statement in constructor*: o `this(...)` tem que ser a primeira instrução.

---

## Passo 7: Encapsulamento (`private`, getters e setters)

**A ideia:** até aqui, qualquer um podia fazer `conta.saldo = -500;`. O objeto não tinha defesa. **Encapsular** é **trancar** os atributos com `private` e deixar uma **janela de atendimento**: métodos que conferem o pedido antes de mexer. Analogia: o caixa do banco. Você não entra no cofre; você pede ao caixa, e ele confere se pode.

```java
1   class Conta {
2       private double saldo;                     // trancado
3
4       public double getSaldo() {                // getter: só deixa LER
5           return saldo;
6       }
7
8       public void depositar(double v) {         // a janela que confere
9           if (v <= 0) {
10              System.out.println("recusado");
11              return;                           // sai do método sem mexer
12          }
13          saldo += v;
14      }
15  }
16
17  Conta c = new Conta();
18  c.depositar(100);
19  c.depositar(-30);
20  System.out.println(c.getSaldo());
21  c.saldo = 500;                                // NÃO COMPILA
```

| Linha | O que acontece | `saldo` |
| :--- | :--- | :--- |
| 18 | 100 passa no teste da linha 9, vai para a linha 13 | 100.0 |
| 19 | -30 cai no `if`: imprime `recusado` e o `return` sai do método | 100.0 |
| 20 | lê pelo getter | imprime `100.0` |
| 21 | `saldo` é `private`: fora da classe **não existe acesso** | *saldo has private access* |

Os nomes seguem um padrão que o professor cobra:
* **getter:** `getAtributo()`, devolve o valor. (Para `boolean`, é comum `isAtivo()`.)
* **setter:** `setAtributo(valor)`, `void`, **confere** e só então guarda.

**Regras:** atributos `private`; quem está fora só lê e muda pelos métodos `public`. Não é preciso criar get e set para tudo: aqui não existe `setSaldo`, porque saldo só muda por depósito ou saque.

> [!NOTE]
> Na prova, o setter costuma **lançar um erro** em vez de imprimir "recusado": `throw new IllegalArgumentException("Saldo inválido");`. Isso é matéria de exceções (Módulo 4 e Passo 7 do Módulo 8). A ideia é a mesma: o setter confere antes de guardar.

### Sua vez
Escreva o atributo `idade` (privado) e o seu getter e setter. O setter deve recusar idade negativa.

> [!TIP]
> **Resposta:**
> ```java
> private int idade;
>
> public int getIdade() {
>     return idade;
> }
>
> public void setIdade(int idade) {
>     if (idade < 0) {
>         System.out.println("Idade inválida");
>         return;
>     }
>     this.idade = idade;
> }
> ```
> Repare no `this.idade` (Passo 5): o parâmetro e o atributo têm o mesmo nome.

---

## Passo 8: Os quatro níveis de acesso

**A ideia:** `private` e `public` são os extremos. Existem dois níveis no meio. Analogia: uma casa. `private` é o seu quarto; "sem nada" é a casa, para quem mora no mesmo **pacote** (a mesma pasta de classes); `protected` é a casa **mais os filhos que moram fora** (herança, Passo 10); `public` é a rua.

| Modificador | Quem enxerga |
| :--- | :--- |
| `private` | só a própria classe |
| *(nada escrito)* | classes do **mesmo pacote** |
| `protected` | mesmo pacote **e** classes filhas, mesmo de outro pacote |
| `public` | qualquer classe |

**Regra:** do mais fechado para o mais aberto: `private` → nada → `protected` → `public`. O padrão de prova é **atributo `private`, método `public`**.

### Sua vez
Uma classe filha, em **outro pacote**, consegue usar um atributo `protected` do pai? E um atributo sem modificador?

> [!TIP]
> **Resposta: o `protected` sim; o sem modificador não.** "Sem nada" só vale dentro do mesmo pacote. O `protected` acrescenta justamente as filhas de fora do pacote.

---

## Passo 9: `static` (uma caixa só, da classe inteira)

**A ideia:** um atributo normal existe **um por objeto** (cada cachorro tem o seu nome). Um atributo `static` existe **um só para a classe inteira**, compartilhado por todos os objetos. Analogia: numa sala de aula, cada aluno tem o **seu caderno** (atributo normal), mas existe **um quadro só** (static), que todos veem e qualquer um pode alterar.

```java
1   class Contador {
2       static int total = 0;     // um quadro só
3       int meu = 0;              // um caderno por objeto
4
5       Contador() {
6           total++;
7           meu++;
8       }
9   }
10
11  Contador a = new Contador();
12  Contador b = new Contador();
13  Contador c = new Contador();
14  System.out.println(a.meu + " " + c.meu + " " + Contador.total);
```

| Linha | `total` (um só) | `meu` do a | `meu` do b | `meu` do c |
| :--- | :--- | :--- | :--- | :--- |
| 11 | 1 | 1 | | |
| 12 | 2 | 1 | 1 | |
| 13 | 3 | 1 | 1 | 1 |
| 14 | imprime `1 1 3` | | | |

Repare em `Contador.total`: um `static` se acessa **pelo nome da classe**, sem precisar de objeto.

**A outra metade da regra:** um **método** `static` também pertence à classe, não a um objeto. Por isso **não enxerga atributos normais**: se ele não foi chamado por nenhum objeto, de qual caderno leria? Um método `static` que tente usar `meu` **não compila**. É por isso que, no Módulo 1, todo método chamado pelo `main` (que é `static`) precisava ser `static` também.

**Regras:** `static` = um por classe, compartilhado. Método `static` não usa atributo normal nem `this`.

### Sua vez
O que imprime `System.out.println(a.total);`?

> [!TIP]
> **Resposta: `3`.** Dá para acessar um `static` por um objeto (compila, apesar de não ser o jeito recomendado), mas continua sendo **o mesmo quadro** da classe. Não existe "total do `a`".

---

## Passo 10: Herança (`extends`)

**A ideia:** várias classes têm coisas em comum. Em vez de copiar, você cria uma classe **mãe** com o que é comum, e as **filhas** herdam tudo e acrescentam o que é delas. Leia `extends` como "**é um**": um `Gato` **é um** `Animal`.

```java
1   class Animal {
2       String nome;
3       void comer() {
4           System.out.println(nome + " comendo");
5       }
6   }
7
8   class Gato extends Animal {
9       void miar() {
10          System.out.println(nome + " faz miau");
11      }
12  }
13
14  Gato g = new Gato();
15  g.nome = "Mia";
16  g.comer();
17  g.miar();
```

| Linha | O que acontece | Saída |
| :--- | :--- | :--- |
| 14 | o gato tem **tudo do Animal** (`nome`, `comer`) mais o que é dele (`miar`) | |
| 15 | `nome` veio de herança | |
| 16 | `comer` veio de herança | `Mia comendo` |
| 17 | `miar` é do Gato | `Mia faz miau` |

O contrário não vale: um `Animal` qualquer **não sabe miar**. `new Animal().miar()` **não compila**.

**Atenção ao `private`:** se `nome` fosse `private` no `Animal`, o gato **teria** o nome, mas **não poderia tocar nele diretamente**: a linha 10 não compilaria. A filha teria que usar `getNome()`. Por isso, na herança, é comum ver `protected` (Passo 8) ou getters.

**Regras:** a filha herda atributos e métodos da mãe. A mãe não ganha nada da filha. Uma classe só pode ter **um** `extends` (`class Z extends X, Y` não compila).

### Sua vez
`class Cachorro extends Animal { }`, sem nada dentro. Compila? `new Cachorro().comer()` funciona?

> [!TIP]
> **Resposta: compila e funciona.** Uma filha vazia ainda herda tudo. Imprime `null comendo`, porque o nome não foi preenchido.

---

## Passo 11: Construtores na herança (`super(...)`)

**A ideia:** quando você cria uma filha, **a parte da mãe nasce primeiro**. Todo construtor da filha começa chamando um construtor da mãe com `super(...)`. Se você não escreve, o Java põe sozinho um **`super()` invisível** (sem argumentos). Analogia: para construir o segundo andar, o primeiro precisa existir.

```java
1   class Pai {
2       Pai() { System.out.println("Pai"); }
3   }
4   class Filho extends Pai {
5       Filho() {
6           // aqui o Java põe, invisível: super();
7           System.out.println("Filho");
8       }
9   }
10  new Filho();
```

| Passo | Onde | Saída |
| :--- | :--- | :--- |
| 1 | linha 10: entra no construtor do `Filho` | |
| 2 | linha 6: o `super()` invisível **pula** para o construtor do `Pai` | `Pai` |
| 3 | volta para a linha 7 | `Filho` |

**A pegadinha:** se a mãe **só** tiver construtor **com** parâmetros, por exemplo `Pai(String nome)`, o `super()` invisível (sem nada) não acha um construtor que combine, e a filha **não compila**. A filha precisa chamar explicitamente:

```java
Filho() {
    super("Carlos");          // primeira linha, sempre
    System.out.println("Filho");
}
```

**Regras:** a mãe é construída antes da filha. `super(...)` tem que ser a **primeira linha** do construtor da filha. Sem ele, o Java põe `super()`; se a mãe não tiver construtor vazio, não compila.

### Sua vez
Três gerações, cada construtor imprimindo o próprio nome: `class Avo`, `class Pai extends Avo`, `class Neto extends Pai`. O que imprime `new Neto();`?

> [!TIP]
> **Resposta: `Avo`, `Pai`, `Neto`.** O Neto chama o Pai (`super()` invisível), que chama o Avô antes de qualquer coisa. Imprime de cima para baixo na árvore.

---

## Passo 12: Sobrescrita (`@Override`)

**A ideia:** a filha herda os métodos da mãe, mas pode **trocar** o funcionamento de um deles, escrevendo um método com **a mesma assinatura** (mesmo nome, mesmos parâmetros). Isso é **sobrescrever**. Se quiser **aproveitar** a versão da mãe, a filha chama `super.metodo()`. Analogia: a receita de família. A filha pode usar igual, trocar inteira, ou fazer a da mãe e acrescentar um ingrediente.

```java
1   class Funcionario {
2       double salario() { return 3000; }
3   }
4   class Gerente extends Funcionario {
5       @Override
6       double salario() {
7           return super.salario() + 2000;
8       }
9   }
10  System.out.println(new Gerente().salario());
```

| Passo | O que acontece |
| :--- | :--- |
| linha 10 | o objeto é um `Gerente`: roda a versão **do Gerente** (linha 6) |
| linha 7 | `super.salario()` chama a versão **da mãe**, que devolve 3000 |
| linha 7 | 3000 + 2000 = 5000 |
| saída | `5000.0` |

O `@Override` é **opcional**, mas é um seguro: ele pede ao compilador "**confira se isto realmente sobrescreve algo**". Se você errar o nome, o erro aparece na hora, em vez de virar um método novo sem querer.

**Regras:** sobrescrever = mesma assinatura na filha. `super.metodo()` chama a versão da mãe. `@Override` não muda o funcionamento; só manda o compilador conferir.

### Sua vez
Na linha 6, por engano, você escreve `double salaro()` (faltou um "i"), mantendo o `@Override`. O que acontece? E sem o `@Override`?

> [!TIP]
> **Resposta: com `@Override`, não compila** (*method does not override or implement a method from a supertype*). **Sem ele, compila**, mas `salaro` vira um método novo, e `new Gerente().salario()` passa a devolver 3000.0, da mãe. É um bug silencioso: o `@Override` existe para pegá-lo.

---

## Passo 13: Polimorfismo (variável da mãe, objeto da filha)

**A ideia:** uma caixa do tipo da **mãe** pode guardar um objeto da **filha**, porque a filha **é uma** mãe (um Gerente é um Funcionário). Daí vem a regra mais importante do módulo:

* **O tipo da caixa decide o que COMPILA** (quais métodos você pode chamar).
* **O objeto real decide o que RODA** (qual versão do método executa).

Analogia: um controle remoto **genérico** de TV. Ele só tem os botões que toda TV tem (o tipo da caixa). Mas, ao apertar "ligar", quem liga é a **TV de verdade**, do jeito dela (o objeto real).

```java
1   Funcionario f = new Gerente();
2   System.out.println(f.salario());
3   f.bonus();                          // NÃO COMPILA (bonus só existe no Gerente)
4   ((Gerente) f).bonus();
```

| Linha | Pergunta do compilador (tipo da caixa) | O que roda (objeto real) |
| :--- | :--- | :--- |
| 1 | "um Gerente cabe numa caixa de Funcionario?" Sim, Gerente **é um** Funcionario | |
| 2 | "Funcionario tem `salario()`?" Sim, compila | o objeto é Gerente: roda a versão do Gerente, `5000.0` |
| 3 | "Funcionario tem `bonus()`?" **Não**: *cannot find symbol* | |
| 4 | o **cast** `(Gerente)` diz: "confie em mim, é um Gerente". Agora a caixa é vista como Gerente | roda `bonus()` |

O contrário **não** vale: `Gerente g = new Funcionario();` **não compila**, porque nem todo funcionário é gerente.

Para conferir antes de fazer o cast: `f instanceof Gerente` devolve `true` se o objeto real for um Gerente (ou filho dele).

**Regra:** o tipo da variável decide o que compila; o objeto real decide o que roda. Esta frase resolve a maioria das questões de polimorfismo.

### Sua vez
`Animal a = new Gato();` (classes do Passo 10). Compila `a.comer();`? E `a.miar();`?

> [!TIP]
> **Resposta: `a.comer()` compila; `a.miar()` não.** A caixa é do tipo `Animal`, e `Animal` não tem `miar`, mesmo que o objeto real seja um gato. Para miar: `((Gato) a).miar();`.

---

## Passo 14: Por que o polimorfismo é útil (um laço para todos)

**A ideia:** como a caixa da mãe aceita qualquer filha, você põe objetos **diferentes** num mesmo vetor e trata todos igual. Cada um responde do seu jeito, **sem nenhum `if`**.

```java
1   Funcionario[] equipe = { new Funcionario(), new Gerente(), new Funcionario() };
2   double total = 0;
3   for (Funcionario f : equipe) {
4       total += f.salario();
5   }
6   System.out.println(total);
```

| Volta | Objeto real | Versão que roda | `total` |
| :--- | :--- | :--- | :--- |
| 1ª | Funcionario | a da mãe: 3000 | 3000.0 |
| 2ª | Gerente | a do Gerente: 5000 | 8000.0 |
| 3ª | Funcionario | a da mãe: 3000 | 11000.0 |

Saída: `11000.0`. Se amanhã surgir um cargo novo, **este laço não muda**: basta a classe nova sobrescrever `salario()`.

**Regra:** vetor (ou lista) do tipo da mãe + método sobrescrito = cada objeto faz a sua versão.

### Sua vez
Crie `class Estagiario extends Funcionario` com `salario()` sobrescrito devolvendo 1000. Com `equipe = { new Funcionario(), new Gerente(), new Estagiario() }`, quanto dá o total?

> [!TIP]
> **Resposta: `9000.0`.** 3000 (Funcionario) + 5000 (Gerente) + 1000 (Estagiario).

---

## Passo 15: A mãe chamando um método que a filha trocou

**A ideia:** este é o passo que mais cai em "o que imprime". Um método **da mãe**, herdado pela filha, chama **outro** método. Se a filha sobrescreveu esse outro, **roda a versão da filha**, porque quem decide é o **objeto real** (Passo 13). A exceção é o `private`: método `private` **não é herdado**, então não pode ser sobrescrito, e a mãe chama sempre o dela.

```java
1   class Pai {
2       void apresentar() { System.out.println("Sou " + nome()); }
3       String nome() { return "Pai"; }
4   }
5   class Filho extends Pai {
6       @Override
7       String nome() { return "Filho"; }
8   }
9   new Filho().apresentar();
```

| Passo | Onde | O que acontece |
| :--- | :--- | :--- |
| 1 | linha 9 | `Filho` não tem `apresentar`: roda o herdado do Pai (linha 2) |
| 2 | linha 2 | chama `nome()`. O objeto real é um **Filho**, que sobrescreveu `nome` |
| 3 | linha 7 | devolve "Filho" |
| saída | | `Sou Filho` |

**Regra:** a chamada de um método sobrescrito vai para a versão **do objeto real**, mesmo partindo de código da mãe. Exceções: métodos `private`, `static` e `final` ficam **fora** do polimorfismo (o Módulo 7, Passo 5, aprofunda).

### Sua vez
Mesmo código, mas `nome()` é `private` **no Pai e no Filho** (e sem o `@Override`). O que imprime?

> [!TIP]
> **Resposta: `Sou Pai`.** O `nome()` do Pai é `private`: o Filho nem o enxerga, então o `nome()` do Filho é um método **novo**, sem relação com o do Pai. Dentro do `apresentar` do Pai, a chamada fica amarrada ao `nome()` do próprio Pai. (Com o `@Override` no Filho, nem compilaria: não há nada para sobrescrever.)

---

## Passo 16: Sobrescrita ou sobrecarga? (a tabela que resolve o V ou F)

**A ideia:** os nomes são parecidos e o professor adora misturar.

| | Sobrescrita (*override*) | Sobrecarga (*overload*) |
| :--- | :--- | :--- |
| Onde | entre **mãe e filha** | na **mesma classe** (ou herdada) |
| Parâmetros | **iguais** aos da mãe | **diferentes** (quantidade, tipo ou ordem) |
| Quem decide qual roda | o **objeto real**, com o programa rodando | o **compilador**, pelos tipos dos argumentos |
| Exemplo | `salario()` da mãe e `salario()` do Gerente | `Produto(String)` e `Produto(String, double)` |
| `@Override` | pode e deve usar | não se aplica |

**Regra:** mesmos parâmetros em classes mãe e filha = sobrescrita. Parâmetros diferentes = sobrecarga.

### Sua vez
Classifique: (a) dois construtores na mesma classe; (b) `toString()` escrito na sua classe; (c) `somar(int, int)` e `somar(double, double)` na mesma classe.

> [!TIP]
> **Resposta:** (a) **sobrecarga**: parâmetros diferentes, mesma classe. (b) **sobrescrita**: o `toString()` vem da classe `Object`, a mãe de todas (Passo 19). (c) **sobrecarga**.

---

## Passo 17: Classe abstrata (a mãe que não vira objeto)

**A ideia:** às vezes a mãe é só uma **ideia geral**. Ninguém desenha uma "forma"; desenha-se um quadrado ou um círculo. Uma classe **`abstract`**:
* **não pode** virar objeto (`new` não compila);
* pode ter **métodos abstratos**: só a assinatura, sem corpo, terminando em `;`. É uma **ordem** para as filhas: "toda filha **é obrigada** a escrever este método".

Analogia: um formulário com um campo obrigatório em branco. A mãe entrega o formulário; cada filha precisa preencher o campo do seu jeito.

```java
1   abstract class Forma {
2       abstract double area();                   // sem corpo: obrigação das filhas
3       void mostrar() {
4           System.out.println("Área: " + area());
5       }
6   }
7   class Quadrado extends Forma {
8       double lado;
9       Quadrado(double l) { lado = l; }
10      @Override
11      double area() { return lado * lado; }
12  }
13
14  Forma f = new Quadrado(3);
15  f.mostrar();
```

| Linha | O que acontece |
| :--- | :--- |
| 14 | caixa do tipo `Forma` (pode!), objeto `Quadrado` (concreto) |
| 15 | `mostrar` é herdado da mãe (linha 3) |
| 4 | chama `area()`: o objeto real é um Quadrado, roda a linha 11, 3 × 3 |
| saída | `Área: 9.0` |

**Regras:**
* `new Forma()` **não compila** (*Forma is abstract; cannot be instantiated*).
* Uma filha que **não** implementa `area()` **não compila**, a não ser que ela também seja `abstract`.
* Classe abstrata **pode** ter atributos, construtor e métodos normais (como `mostrar`).

### Sua vez
Quais compilam? (1) `Forma f;` (2) `Forma f = new Forma();` (3) `Forma[] v = new Forma[3];`

> [!TIP]
> **Resposta: (1) e (3) compilam; a (2) não.** Criar uma **caixa** do tipo abstrato é permitido. Proibido é criar um **objeto** dele. O vetor da (3) é uma fileira de caixas vazias (`null`): nenhuma `Forma` é criada.

---

## Passo 18: Interface (um contrato de "sabe fazer")

**A ideia:** uma **interface** é uma lista de métodos que uma classe **promete** ter, sem dizer como. A herança diz o que a classe **é**; a interface diz o que ela **sabe fazer**. Analogia: a tomada padrão. Não importa se o aparelho é geladeira ou carregador: se tem o plugue certo, encaixa.

```java
1   interface Autenticavel {
2       boolean autenticar(String senha);          // sem corpo
3   }
4
5   class Usuario implements Autenticavel {
6       private String senha = "123";
7       @Override
8       public boolean autenticar(String s) {
9           return senha.equals(s);
10      }
11  }
12
13  Autenticavel a = new Usuario();
14  System.out.println(a.autenticar("123"));
15  System.out.println(a.autenticar("abc"));
```

Saída: `true` e depois `false`. A linha 13 é polimorfismo, como no Passo 13: caixa do tipo da interface, objeto da classe.

**Regras:**
* A classe usa **`implements`** (para classe mãe é `extends`).
* Uma classe tem **um** `extends`, mas **várias** interfaces: `class Gerente extends Funcionario implements Autenticavel, Exportavel` compila.
* Os métodos da interface são **automaticamente `public`**. Na classe, o método **precisa** ser `public`, senão não compila.
* Interface não vira objeto (`new Autenticavel()` não compila).

### Sua vez
Na linha 8, alguém tira o `public` e deixa `boolean autenticar(String s)`. Compila?

> [!TIP]
> **Resposta: não compila.** Na interface o método é `public` (mesmo sem estar escrito). Na classe ele ficaria com acesso de pacote, que é **mais fechado**, e sobrescrever **não pode fechar** o acesso. O erro é *attempting to assign weaker access privileges*.

---

## Passo 19: `toString()` (como o objeto aparece no `println`)

**A ideia:** toda classe em Java é, no fundo, filha de uma classe chamada **`Object`**, mesmo sem `extends`. Dela vem o método `toString()`, que diz **como o objeto vira texto**. O `println` e o `+` com texto chamam o `toString()` sozinhos. O original é pouco útil; sobrescrevendo, você escolhe o texto.

```java
1   class Ponto {
2       int x, y;
3       Ponto(int x, int y) { this.x = x; this.y = y; }
4
5       @Override
6       public String toString() {
7           return "(" + x + ", " + y + ")";
8       }
9   }
10
11  Ponto p = new Ponto(1, 2);
12  System.out.println(p);
13  System.out.println("P = " + p);
```

| Linha | O que acontece | Saída |
| :--- | :--- | :--- |
| 12 | o `println` chama `p.toString()` sozinho | `(1, 2)` |
| 13 | o `+` com texto também chama | `P = (1, 2)` |
| sem as linhas 5 a 8 | usaria o `toString()` de `Object`: nome da classe, `@` e um código | algo como `Ponto@7cc355be` |

**Regra:** sobrescreva `public String toString()`, exatamente assim: `public`, devolvendo `String`, sem parâmetros. É o que o professor pede no fim de toda questão discursiva.

### Sua vez
Por engano você escreve `public String tostring()` (com "s" minúsculo), sem `@Override`. O que imprime `System.out.println(p);`?

> [!TIP]
> **Resposta: algo como `Ponto@27bc2616`.** `tostring` é outro nome (o Java diferencia maiúsculas). Você criou um método novo, e o `println` continua chamando o `toString` original. Com `@Override`, o erro apareceria na hora (Passo 12).

---

## Colinha: o molde da classe completa

Quase toda questão discursiva de POO pede esta estrutura. Troque só as partes em maiúsculas.

```java
public class NOME extends MAE {                   // herança, se pedir

    private TIPO atributo1;                       // atributos sempre private
    private TIPO atributo2;

    public NOME(TIPO atributo1) {                 // construtor curto
        this(atributo1, VALOR_PADRAO);            // chama o completo, na 1ª linha
    }

    public NOME(TIPO atributo1, TIPO atributo2) { // construtor completo
        setAtributo1(atributo1);                  // reaproveita a validação
        setAtributo2(atributo2);
    }

    public TIPO getAtributo1() { return atributo1; }

    public void setAtributo1(TIPO atributo1) {
        // confere aqui (if); na prova: throw new IllegalArgumentException(...)
        this.atributo1 = atributo1;
    }

    // ... get e set do atributo2 ...

    @Override
    public String toString() {
        return "NOME [atributo1=" + atributo1 + ", atributo2=" + atributo2 + "]";
    }
}
```

## Resumo: as regras do módulo

| # | Regra |
| :--- | :--- |
| 1 | Cada `new` cria um objeto com os seus próprios atributos; o padrão é 0, `false` ou `null` |
| 2 | A caixa de objeto guarda o endereço; `b = a` faz dois controles da mesma TV; `==` compara endereço |
| 3 | O método mexe nos atributos do objeto que está antes do ponto |
| 4 | Construtor: nome da classe, sem retorno. Escreveu um, o vazio invisível some |
| 5 | `this.x` é o atributo; `x` sozinho é a caixa mais próxima |
| 6 | `this(...)` chama outro construtor da classe e tem que ser a 1ª linha |
| 7 | Atributo `private`; acesso por get e set, e o set confere |
| 8 | `private` → nada (pacote) → `protected` (+ filhas) → `public` |
| 9 | `static`: um por classe. Método `static` não vê atributo normal |
| 10 | `extends`: a filha herda tudo; só um `extends` por classe |
| 11 | A mãe nasce antes; `super(...)` na 1ª linha; sem construtor vazio na mãe, a filha precisa chamar `super(...)` |
| 12 | Sobrescrever = mesma assinatura; `@Override` manda o compilador conferir |
| 13 | O tipo da variável decide o que compila; o objeto real decide o que roda |
| 14 | Vetor da mãe + método sobrescrito = cada objeto faz a sua versão |
| 15 | `private`, `static` e `final` ficam fora do polimorfismo |
| 16 | Mesmos parâmetros em mãe e filha = sobrescrita; parâmetros diferentes = sobrecarga |
| 17 | `abstract`: não vira objeto; método abstrato obriga as filhas |
| 18 | `implements` várias interfaces; o método implementado tem que ser `public` |
| 19 | `public String toString()` define o texto do objeto no `println` |
