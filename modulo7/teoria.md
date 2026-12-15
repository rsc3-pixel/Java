# Módulo 7: Revisão da 1ª prova de POO, um passo de cada vez

Este módulo junta a matéria da **1ª prova de POO** (prof. Maurício Braga) e treina **o jeito que o professor cobra**: verdadeiro ou falso, "o que será impresso", "qual linha compila" e uma classe discursiva.

> [!IMPORTANT]
> **Antes deste módulo, faça o [Módulo 2](../modulo2/teoria.md).** Ele ensina classe, construtor, encapsulamento, herança e polimorfismo do zero. Aqui a gente **aprofunda** o que o professor cobra e que o Módulo 2 só mostrou de passagem.

> [!NOTE]
> A prova citada nos passos é a **do período passado**, repassada por outros alunos. Ela mostra o **estilo** do professor, não as questões que vão cair. Use para treinar o raciocínio.

O formato é o mesmo dos outros módulos: **uma ideia**, **código numerado**, **o dedo**, **a regra** e **sua vez** (tente no papel antes de abrir a resposta).

---

## Passo 0: O mapa (o que estudar e onde)

| Assunto do professor | Onde aprender | Onde aprofundar |
| :--- | :--- | :--- |
| Classe, objeto, construtor, `this` | Módulo 2, Passos 1 a 6 | |
| Encapsulamento, get/set, modificadores | Módulo 2, Passos 7 e 8 | |
| Pacotes e a regra da URL | | **Passo 1** |
| Herança e construtores na herança | Módulo 2, Passos 10 e 11 | **Passo 2** |
| Sobrecarga e sobrescrita | Módulo 1, Passo 19; Módulo 2, Passos 12 e 16 | **Passo 3** |
| Polimorfismo e o que fica fora dele | Módulo 2, Passos 13 a 15 | **Passo 4** (prioridade máxima) |
| Conversões ("qual atribuição compila") | Módulo 2, Passo 13 | **Passo 5** |
| `static` e `final` | Módulo 2, Passo 9 | **Passos 6 e 7** |
| `toString`, `equals`, `hashCode` | Módulo 2, Passo 19 | **Passo 8** |
| Anotações | | **Passo 9** |
| Interfaces e classes abstratas | Módulo 2, Passos 17 e 18 | **Passos 10 e 11** |
| Spring Boot dos exemplos do professor | Módulo 6 | **Passo 12** |
| A questão discursiva | Módulo 2, colinha | **Passo 13** |

---

## Passo 1: Pacotes e a regra da URL

**A ideia:** um **pacote** é a **pasta** onde a classe mora, com um nome que não se repete no mundo. Para garantir isso, usa-se o **site da empresa ao contrário**, mais o nome do sistema. Analogia: o endereço de correio escrito do maior para o menor: país, cidade, rua, casa.

Como montar, passo a passo, para "sistema MusicBox, site `www.soundwave.com`":

| Passo | O que fazer | Resultado |
| :--- | :--- | :--- |
| 1 | tire o `www` (é o nome do servidor, não da empresa) | `soundwave.com` |
| 2 | inverta a ordem das partes | `com.soundwave` |
| 3 | acrescente o sistema no fim | `com.soundwave.musicbox` |
| 4 | tudo em **minúsculas**, sem espaço, hífen ou acento | `com.soundwave.musicbox` |

Mais exemplos:

| Enunciado | Pacote |
| :--- | :--- |
| SmartBook, `www.bookcenter.com` | `com.bookcenter.smartbook` |
| StreamFlix, `www.streamflix.com.br` | `br.com.streamflix.streamflix` |
| Matrícula, `www.cesar.school` | `school.cesar.matricula` |

No arquivo, o `package` é a **primeira linha**, antes de qualquer `import`:

```java
1   package com.soundwave.musicbox;
2
3   import java.util.ArrayList;
4
5   public class Musica extends Midia { ... }
```

**Regra:** pacote = site ao contrário (sem `www`) + sistema, tudo minúsculo. `package` na linha 1.

### Sua vez
Sistema "Vendas", site `www.loja-azul.com.br`. Qual o pacote?

> [!TIP]
> **Resposta: `br.com.lojaazul.vendas`.** Sem `www`, invertido (`br.com.loja-azul`), e o hífen sai porque não é permitido em nome de pacote. No fim, o sistema em minúsculas.

---

## Passo 2: O `super()` invisível e o `this(...)` (revisão com pegadinha)

**A ideia:** o Módulo 2 (Passo 11) mostrou que todo construtor da filha começa chamando a mãe com `super(...)`, e que o Java põe um `super()` invisível se você não escrever. O que o professor cobra a mais: `this(...)` e `super(...)` **disputam a mesma primeira linha**. Por isso **nunca aparecem juntos** no mesmo construtor.

```java
1   class Pai {
2       Pai(int x) { }
3   }
4   class Filho extends Pai {
5       Filho() {
6           this(1);                  // delega para o construtor de baixo
7       }
8       Filho(int y) {
9           super(y);                 // este é quem chama a mãe
10      }
11  }
```

| Construtor | 1ª linha | Quem chama a mãe |
| :--- | :--- | :--- |
| `Filho()` | `this(1)` | ninguém diretamente: ele delega para `Filho(int)` |
| `Filho(int)` | `super(y)` | este |

Compila. A mãe é construída uma vez só, pelo caminho `Filho()` → `Filho(int)` → `Pai(int)`.

**Regras:**
* Construtor **não é herdado**: cada classe tem os seus.
* A 1ª linha de todo construtor é `this(...)` **ou** `super(...)`. Se não houver nenhum, o Java põe `super()`.
* Mãe sem construtor vazio + filha sem `super(...)` explícito = **não compila**.

### Sua vez
Se a linha 6 fosse `this(1); super(2);`, compilaria?

> [!TIP]
> **Resposta: não.** O `super(2)` deixaria de ser a primeira linha (*call to super must be first statement in constructor*). Um construtor tem uma primeira linha só: ou `this`, ou `super`.

---

## Passo 3: Sobrecarga ou sobrescrita (os detalhes que viram V ou F)

**A ideia:** o Módulo 2 (Passo 16) ensinou a diferença. O professor cobra também os detalhes de **retorno** e **visibilidade**:

| | Sobrecarga (*overload*) | Sobrescrita (*override*) |
| :--- | :--- | :--- |
| Onde | mesma classe (ou herdada) | filha redefinindo a mãe |
| Parâmetros | **obrigatoriamente diferentes** | **idênticos** |
| Retorno | pode mudar, mas **mudar só o retorno não basta** | igual (ou um tipo filho) |
| Visibilidade | livre | **não pode fechar** (`public` na mãe exige `public` na filha) |
| Quem escolhe | o compilador, pelos argumentos | o objeto real, rodando |

E a pegadinha do slide 25: a filha **acha** que sobrescreveu, mas mudou o tipo do parâmetro.

```java
1   class Emp {
2       double getSalario(double aumento) { return 1000 + aumento; }
3   }
4   class Chefe extends Emp {
5       double getSalario(float aumento) { return 5000 + aumento; }   // float, não double!
6   }
7
8   Emp e = new Chefe();
9   System.out.println(e.getSalario(10));
```

| Linha | O que acontece |
| :--- | :--- |
| 5 | `float` é diferente de `double`: **não é sobrescrita**, é um método novo (sobrecarga) |
| 9 | a caixa é `Emp`. O compilador só conhece o `getSalario(double)` da mãe |
| 9 | o Chefe **não sobrescreveu** esse método, então roda o da mãe: 1000 + 10 |
| saída | `1010.0` (e não 5010.0, como o autor queria) |

**Regras:**
* `int calcular()` e `double calcular()` na mesma classe **não compilam**: só o retorno é diferente.
* Sobrescrever **não pode diminuir** o acesso: `public void m()` na mãe e `void m()` na filha não compila. Aumentar pode.
* `@Override` na linha 5 faria o erro aparecer na hora: *method does not override*. Use sempre.

### Sua vez
Marque V ou F:
1. Dois métodos com o mesmo nome, mesmos parâmetros e retornos diferentes são uma sobrecarga válida.
2. Na sobrescrita, a filha pode trocar `void m()` (sem modificador) por `public void m()`.
3. Sem `@Override`, um erro de tipo no parâmetro pode passar sem o compilador avisar.

> [!TIP]
> **Resposta: 1 F, 2 V, 3 V.** (1) Só o retorno diferente não compila. (2) Abrir o acesso é permitido; fechar é proibido. (3) Vira uma sobrecarga silenciosa, como no código acima.

---

## Passo 4: Quem fica FORA do polimorfismo (`private`, `static`, `final`)

**A ideia:** o polimorfismo (Módulo 2, Passos 13 e 15) faz a chamada ir para a versão **do objeto real**. Três tipos de método **não entram nesse jogo**: a chamada é decidida pelo compilador, olhando **o código onde ela está escrita** ou **o tipo da caixa**.

| Método | Por que fica fora |
| :--- | :--- |
| `private` | a filha nem enxerga. Um método com o mesmo nome na filha é **outro método**, sem relação |
| `static` | é da classe, não do objeto. Quem decide é o **tipo da caixa** |
| `final` | proibido sobrescrever: tentar **não compila** |

Analogia do `private`: é uma gaveta trancada da mãe. A filha pode ter uma gaveta com a mesma etiqueta, mas, quando **a mãe** abre a gaveta, abre **a dela**.

**A questão 04 da prova do período passado:**

```java
1   class Alfa {
2       private void showA()     { System.out.print("Classe Alfa -> showA "); }
3       protected void showB()   { System.out.print("Classe Alfa -> showB "); }
4       protected void execute() { showA(); showB(); }
5   }
6   public class Beta extends Alfa {
7       private void showA()     { System.out.print("Classe Beta -> showA "); }
8       protected void showB()   { System.out.print("Classe Beta -> showB "); }
9       public static void main(String[] args) {
10          Beta obj = new Beta();
11          obj.execute();
12      }
13  }
```

| Passo | Onde | O que acontece | Imprime |
| :--- | :--- | :--- | :--- |
| 1 | linha 11 | Beta não tem `execute`: roda o herdado de Alfa (linha 4) | |
| 2 | linha 4, `showA()` | `showA` é **private** em Alfa: a chamada fica amarrada ao `showA` **de Alfa** (linha 2) | `Classe Alfa -> showA ` |
| 3 | linha 4, `showB()` | `showB` é **protected** e Beta sobrescreveu. O objeto real é um Beta: roda a linha 8 | `Classe Beta -> showB ` |

**Saída:** `Classe Alfa -> showA Classe Beta -> showB` (alternativa C).

E o `static`, com o tipo da caixa decidindo:

```java
1   class A { static void s() { System.out.println("A"); } }
2   class B extends A { static void s() { System.out.println("B"); } }
3   A x = new B();
4   x.s();
```

Imprime `A`. A caixa é do tipo `A`, e para `static` é isso que conta, não o objeto real.

**Regra:** `private`, `static` e `final` não são sobrescritos. Para `private`, vale a versão da classe onde a chamada está escrita; para `static`, a do tipo da caixa; `final` nem compila se a filha tentar.

### Sua vez
No código da Alfa e Beta, troque `private` por `protected` no `showA` **das duas classes**. O que imprime?

> [!TIP]
> **Resposta: `Classe Beta -> showA Classe Beta -> showB`.** Agora o `showA` também é sobrescrito de verdade, e as duas chamadas vão para o objeto real, que é um Beta.

---

## Passo 5: Conversões ("qual atribuição compila?")

**A ideia:** uma caixa de tipo **mais geral** aceita um objeto **mais específico**. O contrário, não. Analogia: a caixa "Dispositivo" aceita qualquer celular, porque todo celular **é um** dispositivo. A caixa "Smartphone" não aceita um dispositivo qualquer: ele pode ser um computador.

A hierarquia da prova passada:

```
Object
  └── Dispositivo
        ├── Smartphone
        │     └── SmartphoneAndroid
        └── Computador
              └── Notebook
```

Para cada linha, o dedo faz uma pergunta: **"o objeto da direita É UM tipo da caixa da esquerda?"**

| Linha | O objeto é um...? | Resultado |
| :--- | :--- | :--- |
| `Object o1 = new Computador();` | Computador é um Object? Sim (tudo é) | compila |
| `Dispositivo d3 = new SmartphoneAndroid();` | a neta é uma Dispositivo? Sim | compila |
| `Computador c1 = new Notebook();` | Notebook é um Computador? Sim | compila |
| `Smartphone s1 = new Object();` | um Object qualquer é Smartphone? Não | **não compila** |
| `Computador c2 = new Smartphone();` | são "primos": nenhum herda do outro | **não compila** |
| `Smartphone s3 = (Smartphone) new Dispositivo();` | o **cast** força o compilador a aceitar, mas o objeto real não é um Smartphone | compila, mas **erro em execução**: `ClassCastException` |

O **cast** `(Smartphone)` é uma **promessa** ao compilador: "confie, este objeto é um Smartphone". O compilador aceita; quem confere é a execução, e se a promessa for falsa, o programa para com `ClassCastException`.

**Regras:** geral ← específico compila sozinho. Específico ← geral só com cast, e o cast estoura em execução se o objeto real não for daquele tipo. Primos nunca, nem com cast.

### Sua vez
```java
1   Dispositivo d = new Smartphone();
2   Smartphone s = d;
3   Smartphone t = (Smartphone) d;
```
A linha 2 compila? E a 3?

> [!TIP]
> **Resposta: a 2 não compila; a 3 compila e funciona.** Na linha 2, o compilador só olha o **tipo da caixa** `d`, que é `Dispositivo`, e nem todo dispositivo é smartphone. Na linha 3, o cast resolve, e como o objeto real **é** um Smartphone, a execução não estoura.

---

## Passo 6: `static` no setter (a pegadinha do slide 35)

**A ideia:** o Módulo 2 (Passo 9) mostrou que `static` é **um quadro só para a classe inteira**. A pegadinha: chamar o método **por objetos diferentes** dá a impressão de que cada um tem o seu valor.

```java
1   class ExemploStatic {
2       private static String rotulo;
3       static void setRotulo(String r) { rotulo = r; }
4       static String getRotulo() { return rotulo; }
5   }
6
7   ExemploStatic ex1 = new ExemploStatic();
8   ExemploStatic ex2 = new ExemploStatic();
9   ex1.setRotulo("Abacate");
10  ex2.setRotulo("Laranja");
11  System.out.println(ex1.getRotulo());
12  System.out.println(ex2.getRotulo());
```

| Linha | O quadro `rotulo` (um só) |
| :--- | :--- |
| 9 | "Abacate" |
| 10 | "Laranja" (apagou o Abacate) |
| 11 | imprime `Laranja` |
| 12 | imprime `Laranja` |

Por isso o professor recomenda chamar pelo **nome da classe**: `ExemploStatic.setRotulo("Laranja")`. Fica claro que não é de nenhum objeto.

**Regra:** `static` não pertence a nenhum objeto. Chamar por `ex1` ou `ex2` é a mesma coisa que chamar pela classe.

### Sua vez
Se `rotulo` **não** fosse `static` (e os métodos também não), o que as linhas 11 e 12 imprimiriam?

> [!TIP]
> **Resposta: `Abacate` e `Laranja`.** Sem `static`, cada objeto tem o seu próprio `rotulo` (um caderno por aluno), e um não apaga o do outro.

---

## Passo 7: `final` (não pode mudar)

**A ideia:** `final` quer dizer "**definitivo**". O efeito depende de onde está:

| Onde | Efeito | Analogia |
| :--- | :--- | :--- |
| atributo ou variável | recebe valor **uma vez só** | tatuagem |
| método | a filha **não pode sobrescrever** | receita registrada |
| classe | **ninguém pode herdar** dela | fim da linhagem |

```java
1   class Conta {
2       private final int numero;
3       public static final double TAXA = 0.05;
4
5       public Conta(int numero) {
6           this.numero = numero;        // a única atribuição permitida
7       }
8       public void mudar() {
9           numero = 5;                  // NÃO COMPILA
10      }
11  }
```

| Linha | Por quê |
| :--- | :--- |
| 2 | `final` sem valor: o construtor **é obrigado** a dar um (se não der, não compila) |
| 3 | `static final` = **constante** da classe, com nome em MAIÚSCULAS |
| 6 | primeira e única atribuição: ok |
| 9 | segunda atribuição: *cannot assign a value to final variable* |

**Regras:** atributo `final` recebe valor na declaração ou no construtor, e nunca mais. Método `final` não é sobrescrito. `final class` não tem filhas (`String` é assim).

### Sua vez
`final class Carro { }` e depois `class Fusca extends Carro { }`. Compila?

> [!TIP]
> **Resposta: não.** `Carro` é `final`: ninguém pode herdar dela (*cannot inherit from final Carro*).

---

## Passo 8: `equals` e `hashCode` (comparar objetos pelo conteúdo)

**A ideia:** toda classe herda de `Object` três métodos: `toString()` (Módulo 2, Passo 19), `equals()` e `hashCode()`. O `equals` original faz o **mesmo que `==`**: compara **endereços**. Se você quer que dois pedidos com o mesmo código sejam "iguais", precisa **sobrescrever**.

```java
1   class Pedido {
2       int codigo;
3       Pedido(int c) { codigo = c; }
4
5       @Override
6       public boolean equals(Object o) {           // o parâmetro TEM que ser Object
7           if (this == o) return true;             // é o mesmo objeto: igual
8           if (!(o instanceof Pedido)) return false; // outro tipo ou null: diferente
9           Pedido outro = (Pedido) o;              // cast seguro (a linha 8 garantiu)
10          return this.codigo == outro.codigo;     // o critério: mesmo código
11      }
12
13      @Override
14      public int hashCode() {
15          return Integer.hashCode(codigo);        // o mesmo critério do equals
16      }
17  }
18
19  Pedido p1 = new Pedido(7);
20  Pedido p2 = new Pedido(7);
21  System.out.println(p1 == p2);
22  System.out.println(p1.equals(p2));
```

| Linha | Pergunta | Saída |
| :--- | :--- | :--- |
| 21 | é o mesmo objeto? (dois `new`) | `false` |
| 22 | `equals` sobrescrito: linha 7 não, linha 8 passa, linha 10 compara 7 com 7 | `true` |
| sem as linhas 5 a 16 | o `equals` de `Object` compara endereço | `false` |

**Por que o `hashCode` junto?** Estruturas como `HashSet` (Módulo 3) **primeiro** olham o `hashCode` para achar a "gaveta" do objeto, e só depois usam o `equals`. Objetos iguais precisam ter o mesmo `hashCode`, senão caem em gavetas diferentes e o `HashSet` guarda os dois como se fossem diferentes.

**A pegadinha:** escrever `equals(Pedido o)` em vez de `equals(Object o)`. Isso é **sobrecarga**, não sobrescrita (Passo 3): o `HashSet` continua usando o `equals(Object)` de `Object`. Com `@Override`, não compila e você descobre na hora.

**Regras:** `equals(Object o)` com `Object` no parâmetro; sobrescreveu o `equals`, sobrescreva o `hashCode` com o mesmo critério.

### Sua vez
Com o `equals` e o `hashCode` acima, quantos elementos tem o conjunto?
```java
Set<Pedido> set = new HashSet<>();
set.add(new Pedido(7));
set.add(new Pedido(7));
System.out.println(set.size());
```

> [!TIP]
> **Resposta: `1`.** Os dois pedidos têm o mesmo `hashCode` e o `equals` diz que são iguais: o segundo é visto como repetido e não entra. Sem as sobrescritas, daria `2`.

---

## Passo 9: Anotações (etiquetas que alguém lê)

**A ideia:** uma **anotação** é uma **etiqueta** colada no código, começando com `@`. Ela não é um comentário: **alguém lê e age**, seja o compilador, seja o programa rodando, seja um framework como o Spring.

| Tipo | Formato | Exemplo |
| :--- | :--- | :--- |
| marcadora | só o nome | `@Override`, `@Deprecated`, `@Entity` |
| valor único | um valor entre parênteses | `@SuppressWarnings("unchecked")` |
| completa | vários `nome = valor` | `@Size(min = 3, max = 50, message = "...")` |

**"Anotações só documentam"? Falso** (alternativa G da prova passada). O `@Override` faz o compilador **recusar** código errado; no Spring, o `@Entity` **cria uma tabela**.

Criando a sua (lista 3, exercício 3):

```java
1   import java.lang.annotation.*;
2
3   @Retention(RetentionPolicy.RUNTIME)     // ATÉ QUANDO a etiqueta existe
4   @Target(ElementType.TYPE)               // ONDE pode ser colada
5   @interface EntidadePersistente { }      // repare: @interface
6
7   @EntidadePersistente
8   class Cliente { }
9
10  System.out.println(Cliente.class.isAnnotationPresent(EntidadePersistente.class));
```

Desmontando:

| Pedaço | Pergunta que responde | Opções |
| :--- | :--- | :--- |
| `@Retention` | até quando a etiqueta dura? | `SOURCE` (some ao compilar), `CLASS` (vai para o `.class`, mas o programa não lê; é o padrão), `RUNTIME` (o programa lê rodando) |
| `@Target` | onde posso colar? | `TYPE` (classe), `METHOD`, `FIELD` (atributo)... |
| `@interface` | "estou criando uma anotação" | |
| linha 10 | o programa pergunta: "a classe Cliente tem essa etiqueta?" | imprime `true` |

**Regras:** colar a anotação num lugar fora do `@Target` não compila. Para o programa ler a etiqueta rodando, precisa de `RUNTIME`.

### Sua vez
Se a linha 3 fosse `@Retention(RetentionPolicy.CLASS)`, o que a linha 10 imprimiria?

> [!TIP]
> **Resposta: `false`.** Com `CLASS`, a etiqueta vai para o arquivo compilado, mas a JVM não a carrega para o programa enxergar. Só `RUNTIME` deixa ler durante a execução.

---

## Passo 10: Interfaces, as regras do "múltiplo"

**A ideia:** o Módulo 2 (Passo 18) ensinou o que é interface. O professor cobra as regras de quantidade, em V ou F:

| Afirmação | V ou F |
| :--- | :--- |
| Uma classe pode herdar (`extends`) de várias classes | **F** |
| Uma classe pode implementar várias interfaces | V |
| Uma classe pode herdar de uma e implementar várias | V: `class A extends B implements C, D` |
| Uma interface pode herdar de várias interfaces | V: `interface X extends Y, Z` (interface usa `extends`!) |
| Interface pode ser instanciada com `new` | **F** |
| Interface pode ter atributo que muda | **F**: todo atributo de interface é `public static final` (constante), mesmo sem escrever |

E a regra que vira pegadinha de compilação:

```java
1   interface I {
2       void a();
3       void b();
4   }
5   class C implements I {
6       public void a() { }
7   }
```

Não compila: `C` prometeu cumprir a interface `I` inteira, mas só fez o `a()`. Há duas saídas: implementar `b()` também, ou declarar `abstract class C`, deixando a obrigação para as filhas.

**Regra:** quem implementa uma interface implementa **todos** os métodos dela, ou vira `abstract`.

### Sua vez
`interface Config { int MAX = 10; }` e depois, num método, `Config.MAX = 20;`. Compila?

> [!TIP]
> **Resposta: não.** Atributo de interface é sempre `public static final`, mesmo sem estar escrito. É uma constante: *cannot assign a value to static final variable MAX*.

---

## Passo 11: Classes abstratas, as combinações proibidas

**A ideia:** o Módulo 2 (Passo 17) ensinou a classe abstrata. O que vira pegadinha são as **combinações que não fazem sentido**, e por isso não compilam:

| Código | Compila? | Por quê |
| :--- | :--- | :--- |
| `abstract final void m();` | **não** | `abstract` exige sobrescrever; `final` proíbe |
| `abstract private void m();` | **não** | a filha não enxerga um `private`, então não teria como implementar |
| `abstract void m() { }` | **não** | método abstrato não tem corpo, nem `{ }` vazio: termina em `;` |
| `class A { abstract void m(); }` | **não** | um único método abstrato obriga a **classe** a ser `abstract` |
| `abstract class A { A() { } }` | sim | abstrata **pode ter construtor**: ele roda pelo `super()` das filhas |

Comparando as duas, porque costuma cair:

| | Classe abstrata | Interface |
| :--- | :--- | :--- |
| `new` | não | não |
| Atributos | quaisquer | só constantes |
| Construtor | tem | não tem |
| Métodos | abstratos e normais | abstratos (é o que os slides ensinam) |
| Como usar | `extends` (uma) | `implements` (várias) |
| Quando usar | parentes que **compartilham código** | classes diferentes que **cumprem o mesmo contrato** |

**Regra:** abstrato = "alguém vai completar depois". Tudo que impede esse "completar depois" (`final`, `private`, corpo `{ }`) não compila junto com `abstract`.

### Sua vez
V ou F: "Uma classe abstrata não pode ter construtor, porque não pode ser instanciada."

> [!TIP]
> **Resposta: F.** Ela não vira objeto **sozinha**, mas a parte dela nasce dentro de cada filha. O construtor da abstrata roda pelo `super(...)` do construtor da filha (Módulo 2, Passo 11).

---

## Passo 12: Spring Boot nos exemplos do professor (reconhecer as peças)

**A ideia:** é pouco provável a prova pedir código Spring no papel. É bem possível pedir para **reconhecer** as peças. O Spring é POO aplicada: cada peça é uma classe com uma função, e as **anotações** (Passo 9) dizem ao Spring o que cada uma é. Analogia: um restaurante. O **Controller** é o garçom (recebe o pedido), o **Service** é o cozinheiro (a regra), o **Repository** é a despensa (o banco), e o **Model** é o prato (os dados).

| Camada | No exemplo do professor | Anotação | O conceito de POO |
| :--- | :--- | :--- | :--- |
| Model | `Cliente` | `@Entity`, `@Id`, `@GeneratedValue` | encapsulamento: atributos `private` com get/set |
| Repository | `ClienteRepository` | (herda de `JpaRepository`) | interface que herda de interface |
| Service | `ClienteService` | `@Service` | a regra de negócio |
| Controller | `ClienteController` | `@Controller`, `@GetMapping`, `@PostMapping` | recebe o pedido e chama o Service |

Desmontando a linha mais estranha:

```java
public interface ClienteRepository extends JpaRepository<Cliente, Long> { }
```

| Pedaço | O que significa |
| :--- | :--- |
| `interface ... extends` | interface herdando de interface (Passo 10) |
| `JpaRepository` | interface pronta do Spring, com `save`, `findAll`, `findById`, `deleteById` |
| `<Cliente, Long>` | **generics**: o 1º é a classe guardada; o 2º é o **tipo do `@Id`** |
| `{ }` vazio | você não escreve nada: o Spring cria a classe que implementa tudo |

Outros detalhes que dão boa questão:
* O Controller recebe o Service **pelo construtor**: `public ClienteController(ClienteService service)`. Ninguém escreve `new ClienteService()`: o Spring cria e entrega. Isso se chama **injeção de dependência**.
* `@Controller` com `return "clientes";` mostra a página `clientes.html`. Já `@RestController` devolve dados (JSON).
* `@NotBlank`, `@Size(min = 3, ...)`, `@Email` são anotações de validação, e o `@Valid` no Controller é quem manda conferir.
* `@PathVariable Long id` pega um valor de dentro da URL (`/editar/5`).

**Regra:** reconheça a camada pela anotação; `JpaRepository<Entidade, TipoDoId>`; dependências chegam pelo construtor.

### Sua vez
Se o `@Id` do `Cliente` fosse `private int codigo;`, como ficaria o `extends` do repositório?

> [!TIP]
> **Resposta: `extends JpaRepository<Cliente, Integer>`.** Generics não aceita tipo primitivo (`int`): usa-se a classe equivalente, `Integer` (para `long` é `Long`, para `double` é `Double`). O Módulo 3 explica essas classes "embrulho".

---

## Passo 13: A questão discursiva (o molde e o checklist)

**A ideia:** a questão maior da prova pede **uma classe completa**. É sempre o mesmo molde, a colinha do Módulo 2 com o pacote na frente. Exemplo da prova passada: "classe `Musica`, sistema MusicBox (`www.soundwave.com`), herda de `Midia`, com nome e duração em segundos; um construtor só com o nome (duração **zero**) e outro com os dois; use encapsulamento e `toString`".

Montando com o dedo, pedaço por pedaço:

| Pedaço | O que escrever | De onde vem |
| :--- | :--- | :--- |
| 1 | `package com.soundwave.musicbox;` | Passo 1 |
| 2 | `public class Musica extends Midia {` | "herda de Midia" |
| 3 | `private String nome;` e `private int duracao;` | encapsulamento; duração em segundos é `int` |
| 4 | `public Musica(String nome) { this(nome, 0); }` | "só o nome, duração zero" (Módulo 2, Passo 6) |
| 5 | `public Musica(String nome, int duracao) { setNome(nome); setDuracao(duracao); }` | o completo reaproveita os setters |
| 6 | getters e setters dos dois | "use encapsulamento" |
| 7 | `@Override public String toString() { ... }` com **todos** os atributos | "toString" |

**Checklist antes de entregar:**

- [ ] `package` na primeira linha, pela regra da URL
- [ ] `extends` da classe pedida
- [ ] atributos **`private`**
- [ ] todos os construtores pedidos; o menor chama o maior com `this(...)` na 1ª linha
- [ ] o valor padrão do enunciado (por exemplo, duração **zero**)
- [ ] getters e setters
- [ ] `@Override` em todo método sobrescrito, inclusive o `toString()`
- [ ] `toString()` mostrando **todos** os atributos
- [ ] tipos coerentes: segundos em `int`, preço em `double`

**Regra:** a discursiva é o molde da colinha. Quem tem o molde decorado só precisa ler o enunciado com cuidado.

### Sua vez
Escreva a classe `Musica` inteira **no papel**, seguindo a tabela. Depois compare com a resposta modelo.

> [!TIP]
> **Resposta:** a classe completa está no [Exemplo 2](../modulo7/Exemplo2.java). Confira item por item pelo checklist. Na versão da 2ª prova, o setter valida com `throw new IllegalArgumentException(...)` (Módulo 8, Passo 12).

---

## Resumo: as regras do módulo

| # | Regra |
| :--- | :--- |
| 1 | Pacote = site ao contrário, sem `www`, + sistema, tudo minúsculo; `package` na linha 1 |
| 2 | 1ª linha do construtor: `this(...)` **ou** `super(...)`, nunca os dois |
| 3 | Só o retorno diferente não é sobrecarga; sobrescrita não fecha o acesso; parâmetro de outro tipo vira sobrecarga silenciosa |
| 4 | `private`, `static` e `final` ficam fora do polimorfismo |
| 5 | Geral ← específico compila; o contrário só com cast, que estoura se o objeto real não for daquele tipo |
| 6 | `static` é um só, não importa por qual objeto você chame |
| 7 | `final`: atributo recebe valor uma vez; método não é sobrescrito; classe não tem filhas |
| 8 | `equals(Object o)` + `hashCode` com o mesmo critério |
| 9 | Anotação não é comentário; `RUNTIME` para o programa ler; `@Target` diz onde colar |
| 10 | Implementa a interface inteira ou vira `abstract`; atributo de interface é constante |
| 11 | `abstract` não combina com `final`, `private` nem corpo `{ }`; abstrata tem construtor |
| 12 | `JpaRepository<Entidade, TipoDoId>`; dependência chega pelo construtor |
| 13 | A discursiva é o molde: pacote, extends, private, dois construtores, get/set, `toString` |
