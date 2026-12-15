# Módulo 5: Java moderno, um passo de cada vez

Os módulos anteriores escrevem tudo com `for`, `if` e classes. Desde o Java 8, a linguagem tem um jeito mais curto de dizer **o que** você quer, em vez de **como** fazer: as **lambdas** e os **streams**. Este módulo começa pelos **generics** (criar as suas classes com `<T>`), passa por lambdas, streams e `Optional`, e termina com datas.

O formato é o mesmo: **uma ideia**, **código numerado**, **o dedo**, **a regra** e **sua vez** (tente no papel antes de abrir).

> [!NOTE]
> Para a prova de POO, a parte que mais importa aqui são os **Passos 1 e 2** (generics). Do Passo 3 em diante é Java moderno: aparece em projetos reais e em entrevistas.

---

## Passo 1: Criando uma classe genérica (`<T>`)

**A ideia:** no Módulo 3 você **usou** `List<String>`. Agora você **cria** uma classe assim. O `<T>` é um **espaço em branco para um tipo**: quem usa a classe preenche. Analogia: um pote com uma etiqueta em branco. Ao comprar, você escreve "AÇÚCAR" ou "CAFÉ", e a partir daí o pote só aceita aquilo.

```java
1   class Caixa<T> {
2       private T conteudo;
3
4       public void guardar(T item) {
5           conteudo = item;
6       }
7       public T retirar() {
8           return conteudo;
9       }
10  }
11
12  Caixa<String> ct = new Caixa<>();
13  ct.guardar("Java");
14  String txt = ct.retirar();
15  Caixa<Integer> cn = new Caixa<>();
16  cn.guardar(42);
17  System.out.println(cn.retirar() + 1);
```

| Linha | O `T` vira... | O que acontece |
| :--- | :--- | :--- |
| 12 | `String` | é como se a classe inteira tivesse `String` no lugar de `T` |
| 14 | | `retirar()` devolve `String`: não precisa de cast |
| 15 | `Integer` | outra caixa, agora de números |
| 17 | | 42 + 1: imprime `43` |

Se alguém tentar `cn.guardar("erro")`, **não compila**: aquela caixa é de `Integer`.

Os nomes das letras são costume, não regra: `T` (tipo), `E` (elemento), `K` (chave, *key*), `V` (valor). Pode haver mais de um: `class Par<K, V>`, usado como `new Par<String, Integer>("idade", 30)`.

**Regra:** `class Nome<T>` cria um molde com um tipo em branco; quem usa preenche com `<Tipo>`, e o compilador confere tudo com esse tipo.

### Sua vez
Escreva a classe `Par<K, V>` com os atributos `chave` e `valor`, um construtor que recebe os dois, e os getters.

> [!TIP]
> **Resposta:**
> ```java
> class Par<K, V> {
>     private K chave;
>     private V valor;
>
>     Par(K chave, V valor) {
>         this.chave = chave;
>         this.valor = valor;
>     }
>     K getChave() { return chave; }
>     V getValor() { return valor; }
> }
> ```
> `new Par<>("idade", 30)` cria um par com `K` = `String` e `V` = `Integer`.

---

## Passo 2: Método genérico e o `<T extends ...>`

**A ideia:** um **método** também pode ter o seu `<T>`, escrito **antes do tipo de retorno**. E, às vezes, o método precisa que o tipo **saiba fazer algo**. Por exemplo, para somar, o `T` precisa ser um número. `<T extends Number>` diz: "o `T` pode ser qualquer tipo, **desde que seja um `Number`**" (`Integer`, `Double`...).

```java
1   static <T extends Number> double somar(List<T> numeros) {
2       double total = 0;
3       for (T n : numeros) {
4           total += n.doubleValue();
5       }
6       return total;
7   }
8
9   System.out.println(somar(List.of(1, 2, 3)));
10  System.out.println(somar(List.of(1.5, 2.5)));
```

Desmontando a linha 1:

| Pedaço | O que significa |
| :--- | :--- |
| `static` | método da classe (Módulo 2, Passo 9) |
| `<T extends Number>` | "este método tem um tipo em branco `T`, que precisa ser um número" |
| `double` | o que o método devolve |
| `somar(List<T> numeros)` | recebe uma lista de `T` |

| Linha | Por quê |
| :--- | :--- |
| 4 | `doubleValue()` existe em todo `Number`. Só dá para chamar porque o `extends Number` garantiu |
| 9 | `T` = `Integer`: 1 + 2 + 3 = `6.0` |
| 10 | `T` = `Double`: `4.0` |

Sem o `extends Number`, a linha 4 **não compila**: para o compilador, um `T` qualquer poderia ser um texto, que não tem `doubleValue()`.

**Regras:** o `<T>` de um método vem antes do retorno. `<T extends X>` limita o `T` a `X` e às filhas de `X`, e libera os métodos de `X`.

### Sua vez
`somar(List.of("a", "b"))` compila?

> [!TIP]
> **Resposta: não.** `String` não é um `Number`, então não cabe no `T extends Number`.

---

## Passo 3: Interface funcional (o jeito antigo e verboso)

**A ideia:** uma **interface funcional** é uma interface com **um único método abstrato**. Antes do Java 8, para usar uma delas era preciso escrever uma **classe sem nome** inteira, só para dizer uma conta.

```java
1   interface Calculadora {
2       double calcular(double a, double b);
3   }
4
5   Calculadora soma = new Calculadora() {
6       @Override
7       public double calcular(double a, double b) {
8           return a + b;
9       }
10  };
11  System.out.println(soma.calcular(10, 5));
```

| Linhas | O que é |
| :--- | :--- |
| 1 a 3 | a interface, com **um** método: é funcional |
| 5 | cria, ali mesmo, um objeto de uma classe **sem nome** que implementa `Calculadora` (a "classe anônima") |
| 7 a 9 | o método obrigatório |
| 11 | imprime `15.0` |

Seis linhas (5 a 10) para dizer `a + b`. O resto é **cerimônia**. É isso que o Passo 4 elimina.

A anotação `@FunctionalInterface` em cima da interface é opcional: ela manda o compilador **conferir** que há um método só. Com dois métodos, não compila.

**Regra:** interface funcional = exatamente **um** método abstrato. É ela que permite usar lambdas.

### Sua vez
`Runnable` (a interface das threads, Módulo 8) tem um único método, `void run()`. Ela é funcional?

> [!TIP]
> **Resposta: sim.** Um único método abstrato. Por isso uma thread pode ser criada com uma lambda: `new Thread(() -> System.out.println("oi"))`.

---

## Passo 4: Lambda (a função curta)

**A ideia:** uma **lambda** é a classe anônima do Passo 3 **sem a cerimônia**: fica só o que importa, os parâmetros e o que fazer com eles. O compilador descobre o resto (o nome do método, os tipos e o `return`) pela interface.

```java
1   Calculadora soma = (a, b) -> a + b;
2   Calculadora mult = (a, b) -> a * b;
3   Calculadora segura = (a, b) -> {
4       if (b == 0) return 0;
5       return a / b;
6   };
7   System.out.println(soma.calcular(10, 5));
8   System.out.println(segura.calcular(10, 0));
```

Desmontando a linha 1:

| Pedaço | O que significa |
| :--- | :--- |
| `(a, b)` | os parâmetros (os tipos vêm da interface: `double`) |
| `->` | "vira" ou "produz" |
| `a + b` | o resultado. Com uma expressão só, o `return` é automático |

| Linha | O que acontece | Saída |
| :--- | :--- | :--- |
| 7 | chama o método da interface; roda `a + b` com 10 e 5 | `15.0` |
| 8 | corpo com chaves: `b` é 0, cai no `if` | `0.0` |

As formas:

| Parâmetros | Exemplo |
| :--- | :--- |
| nenhum | `() -> System.out.println("oi")` |
| um (parênteses opcionais) | `nome -> nome.length()` |
| vários | `(a, b) -> a + b` |
| várias linhas | `(a, b) -> { ...; return x; }`: aí o `return` e as chaves são obrigatórios |

**Regra:** lambda = `(parâmetros) -> resultado`. Ela só existe no lugar de uma interface funcional, e quem diz os tipos é a interface.

### Sua vez
Quanto dá `mult.calcular(10, 5)`? E `segura.calcular(10, 4)`?

> [!TIP]
> **Resposta: `50.0` e `2.5`.** `mult` multiplica. `segura` divide quando `b` não é zero: 10 / 4 com `double` dá 2.5.

---

## Passo 5: As interfaces prontas (`Predicate`, `Function`, `Consumer`, `Supplier`)

**A ideia:** quase nunca é preciso criar a sua interface funcional: o Java já traz as mais comuns, no pacote `java.util.function`. Decore pela **pergunta** que cada uma responde:

| Interface | Recebe | Devolve | Método | A pergunta |
| :--- | :--- | :--- | :--- | :--- |
| `Predicate<T>` | um T | `boolean` | `test` | "**passa** no teste?" |
| `Function<T, R>` | um T | um R | `apply` | "**vira** o quê?" |
| `Consumer<T>` | um T | nada | `accept` | "**faça** algo com isto" |
| `Supplier<T>` | nada | um T | `get` | "**me dê** um valor" |

```java
1   Predicate<String> ehLongo = s -> s.length() > 5;
2   Function<String, Integer> tamanho = s -> s.length();
3   Consumer<String> exibir = s -> System.out.println(">> " + s);
4   Supplier<String> saudacao = () -> "olá";
5
6   System.out.println(ehLongo.test("Java"));
7   System.out.println(tamanho.apply("Renato"));
8   exibir.accept("teste");
9   System.out.println(saudacao.get());
```

| Linha | O que roda | Saída |
| :--- | :--- | :--- |
| 6 | "Java" tem 4 letras; 4 > 5? | `false` |
| 7 | "Renato" vira o número 6 | `6` |
| 8 | só imprime | `>> teste` |
| 9 | não recebe nada, devolve "olá" | `olá` |

**Regra:** `Predicate` testa, `Function` transforma, `Consumer` consome, `Supplier` fornece. Essas quatro aparecem em todos os streams (Passo 8 em diante).

### Sua vez
`Predicate<Integer> par = n -> n % 2 == 0;` Quanto dá `par.test(7)`? E `par.negate().test(7)`?

> [!TIP]
> **Resposta: `false` e `true`.** 7 é ímpar. O `negate()` cria o teste **contrário** ("é ímpar?").

---

## Passo 6: Referência de método (`::`)

**A ideia:** quando a lambda **só chama um método que já existe**, dá para apontar para ele direto, com `::`. Analogia: em vez de explicar o caminho ("vire à esquerda, siga reto..."), você dá o endereço.

| Lambda | Referência equivalente | Tipo |
| :--- | :--- | :--- |
| `nome -> System.out.println(nome)` | `System.out::println` | método de um objeto |
| `s -> Integer.parseInt(s)` | `Integer::parseInt` | método `static` |
| `s -> s.length()` | `String::length` | método de quem é passado |
| `() -> new ArrayList<>()` | `ArrayList::new` | construtor |

```java
1   List<String> lista = List.of("Ana", "Bia");
2   lista.forEach(System.out::println);
3   Function<String, Integer> conv = Integer::parseInt;
4   System.out.println(conv.apply("41") + 1);
```

| Linha | O que acontece | Saída |
| :--- | :--- | :--- |
| 2 | `forEach` entrega cada nome ao `println` | `Ana`, `Bia` |
| 4 | "41" vira o número 41; + 1 | `42` |

**Regra:** `Classe::metodo` é atalho de uma lambda que só repassa os parâmetros para aquele método.

### Sua vez
Qual a referência de método equivalente a `p -> p.getNome()`, sendo `p` um `Produto`?

> [!TIP]
> **Resposta: `Produto::getNome`.** É a forma usada nos `Comparator` e nos streams: `Comparator.comparing(Produto::getNome)`.

---

## Passo 7: A lambda não pode mudar variáveis de fora

**A ideia:** uma lambda pode **ler** as variáveis do método onde foi escrita, mas **não pode alterá-las**, e elas também **não podem mudar depois**. A regra se chama "efetivamente final": a variável precisa se comportar como se fosse `final` (Módulo 7, Passo 7). O motivo: a lambda pode rodar muito depois, até em outra thread, e precisa de um valor que não mude por baixo dela.

```java
1   int base = 10;
2   Function<Integer, Integer> f = x -> x + base;    // ok: só lê
3
4   int total = 0;
5   Runnable r = () -> total++;                       // NÃO COMPILA: altera
```

| Linha | Compila? | Por quê |
| :--- | :--- | :--- |
| 2 | sim | `base` só é lida e nunca muda |
| 5 | **não** | a lambda tenta alterar `total` |

E se, depois da linha 2, viesse `base = 20;`? **Não compilaria também**: `base` deixaria de ser "efetivamente final", e a lambda da linha 2 passaria a ser ilegal.

**Regra:** dentro da lambda, variáveis locais de fora só podem ser **lidas**, e nunca podem mudar, nem antes nem depois.

### Sua vez
Como somar os números de uma lista numa variável `total`, se a lambda não pode fazer `total += n`?

> [!TIP]
> **Resposta:** em vez de mudar uma variável de fora, peça o resultado ao próprio stream: `lista.stream().reduce(0, (a, b) -> a + b)` (Passo 11) ou `mapToInt(...).sum()`. Ou use um `for` comum, que pode alterar variáveis à vontade.

---

## Passo 8: Stream (uma esteira de processamento)

**A ideia:** um **stream** é uma **esteira de fábrica**. Os elementos da lista entram por uma ponta e passam por **estações**: uma filtra, outra transforma, e no fim alguém recolhe o resultado. Você descreve as estações; o Java faz o laço.

```java
1   List<Integer> nums = List.of(3, 8, 5, 12, 7);
2   List<Integer> r = nums.stream()
3           .filter(n -> n > 4)
4           .map(n -> n * 10)
5           .toList();
6   System.out.println(r);
```

| Linha | Estação | O que faz |
| :--- | :--- | :--- |
| 2 | `stream()` | põe a lista na esteira |
| 3 | `filter` (recebe um `Predicate`) | só passa quem responde `true` |
| 4 | `map` (recebe uma `Function`) | transforma cada um |
| 5 | `toList()` | recolhe tudo numa lista nova |

O dedo, elemento por elemento:

| Elemento | `filter(n > 4)` | `map(n * 10)` | Vai para o resultado? |
| :--- | :--- | :--- | :--- |
| 3 | não passa | | não |
| 8 | passa | 80 | sim |
| 5 | passa | 50 | sim |
| 12 | passa | 120 | sim |
| 7 | passa | 70 | sim |

Saída: `[80, 50, 120, 70]`. A lista original `nums` **não muda**: o stream produz uma nova.

O mesmo, do jeito antigo:

```java
List<Integer> r = new ArrayList<>();
for (int n : nums) {
    if (n > 4) {
        r.add(n * 10);
    }
}
```

**Regra:** `lista.stream()` → estações (`filter`, `map`...) → um final que recolhe (`toList()`). `filter` decide **quem passa**; `map` decide **no que cada um vira**.

### Sua vez
Com produtos de preços Mouse 150, Cabo 30, Monitor 900, Teclado 320 e Capa 50, o que dá:
```java
produtos.stream()
        .filter(p -> p.getPreco() > 100)
        .map(p -> p.getNome().toUpperCase())
        .sorted()
        .toList();
```

> [!TIP]
> **Resposta: `[MONITOR, MOUSE, TECLADO]`.** Passam os três acima de 100, viram maiúsculas, e o `sorted()` põe em ordem alfabética.

---

## Passo 9: A esteira só liga no fim (e só uma vez)

**A ideia:** as estações do meio (`filter`, `map`, `sorted`...) **não fazem nada sozinhas**. A esteira só liga quando aparece uma operação **final** (`toList`, `forEach`, `count`...). E cada elemento percorre **a esteira inteira** antes de o próximo entrar.

```java
1   List.of(1, 2, 3).stream()
2       .filter(n -> { System.out.println("filter " + n); return n != 2; })
3       .map(n -> { System.out.println("map " + n); return n * 10; })
4       .forEach(n -> System.out.println("forEach " + n));
```

| Ordem | O que imprime | Por quê |
| :--- | :--- | :--- |
| 1 | `filter 1` | o 1 entra |
| 2 | `map 1` | passou: segue para o `map` |
| 3 | `forEach 10` | chega ao fim **antes** de o 2 entrar |
| 4 | `filter 2` | o 2 entra e é barrado |
| 5 | `filter 3` | o 3 entra |
| 6 | `map 3` | |
| 7 | `forEach 30` | |

Sem a linha 4 (sem operação final), **nada** seria impresso.

E mais: um stream é **de uso único**. Depois da operação final, ele está gasto; usar de novo lança `IllegalStateException`. Para percorrer duas vezes, crie outro com `lista.stream()`.

**Regras:** sem operação final, a esteira não roda. Cada elemento vai até o fim antes do próximo. Stream não se reutiliza.

### Sua vez
O que imprime `produtos.stream().filter(p -> { System.out.println("testando"); return true; });`, sozinho?

> [!TIP]
> **Resposta: nada.** Não há operação final, então a esteira nunca liga, e o `filter` não testa ninguém.

---

## Passo 10: As estações do meio (`sorted`, `distinct`, `limit`, `skip`)

**A ideia:** além de `filter` e `map`, outras estações reorganizam a esteira:

| Estação | O que faz |
| :--- | :--- |
| `sorted()` | ordena pela ordem natural (Módulo 3, Passo 14) |
| `sorted(comparador)` | ordena pelo critério dado |
| `distinct()` | tira os repetidos (usa `equals`, como o `Set`) |
| `skip(n)` | pula os `n` primeiros |
| `limit(n)` | deixa passar só os `n` primeiros |

```java
1   System.out.println(List.of(5, 3, 5, 1, 3, 9).stream().distinct().sorted().toList());
2   System.out.println(List.of(1,2,3,4,5,6,7,8,9,10).stream().skip(3).limit(4).toList());
3   System.out.println(produtos.stream()
4           .sorted(Comparator.comparingDouble(Produto::getPreco).reversed())
5           .limit(2)
6           .toList());
```

| Linha | Passo a passo | Saída |
| :--- | :--- | :--- |
| 1 | sem repetidos `5, 3, 1, 9` → ordenado | `[1, 3, 5, 9]` |
| 2 | pula 1, 2, 3 → pega os 4 seguintes | `[4, 5, 6, 7]` |
| 3 a 6 | ordena por preço, do maior para o menor (`reversed`) → os 2 primeiros | `[Monitor, Teclado]` |

`Comparator.comparingDouble(Produto::getPreco)` é a forma curta do `Comparator` do Módulo 3 (Passo 15): "compare pelo preço". O `.reversed()` inverte.

**Regra:** `skip` + `limit` = "pegue um pedaço". `sorted(...).limit(n)` = "os `n` maiores (ou menores)".

### Sua vez
`List.of(4, 4, 2, 8, 2).stream().distinct().limit(2).toList()` dá o quê?

> [!TIP]
> **Resposta: `[4, 2]`.** Sem repetidos, a esteira tem `4, 2, 8`, na ordem em que apareceram. O `limit(2)` deixa passar os dois primeiros. (Sem `sorted`, a ordem é a original.)

---

## Passo 11: Os finais que calculam (`count`, `anyMatch`, `sum`, `reduce`)

**A ideia:** nem todo final recolhe uma lista. Alguns devolvem **um número** ou um **sim/não**:

| Final | Devolve |
| :--- | :--- |
| `count()` | quantos passaram |
| `anyMatch(teste)` | `true` se **pelo menos um** passa |
| `allMatch(teste)` | `true` se **todos** passam |
| `noneMatch(teste)` | `true` se **nenhum** passa |
| `mapToDouble(...).sum()` | a soma (também há `average()`, `max()`, `min()`) |
| `reduce(inicial, (a, b) -> ...)` | junta todos num valor só |

O `reduce` é o mais estranho. Analogia: uma bola de neve. Começa com o valor inicial e, a cada elemento, cresce pela regra dada.

```java
1   int soma = List.of(1, 2, 3, 4).stream().reduce(0, (a, b) -> a + b);
```

| Passo | `a` (a bola até agora) | `b` (o próximo) | `a + b` |
| :--- | :--- | :--- | :--- |
| início | 0 (o inicial) | | |
| 1 | 0 | 1 | 1 |
| 2 | 1 | 2 | 3 |
| 3 | 3 | 3 | 6 |
| 4 | 6 | 4 | **10** |

Com os produtos do Passo 8:

| Código | Resultado |
| :--- | :--- |
| `.filter(p -> p.getPreco() > 100).count()` | `3` |
| `.anyMatch(p -> p.getPreco() > 800)` | `true` (o Monitor) |
| `.allMatch(p -> p.getPreco() > 40)` | `false` (o Cabo custa 30) |
| `.mapToDouble(Produto::getPreco).sum()` | `1450.0` |

**Regra:** `count` conta, os `Match` respondem sim ou não, `mapToDouble(...).sum()` soma, e `reduce` junta tudo a partir de um valor inicial.

### Sua vez
Quanto dá `List.of(2, 3, 4).stream().reduce(1, (a, b) -> a * b)`?

> [!TIP]
> **Resposta: `24`.** Começa em 1: 1 × 2 = 2, 2 × 3 = 6, 6 × 4 = 24. Para multiplicação, o inicial é 1 (com 0, tudo daria 0).

---

## Passo 12: Recolher de outros jeitos (`joining`, `groupingBy`)

**A ideia:** o `collect(...)` é o final que monta o resultado **do jeito que você pedir**, usando a classe `Collectors`:

| Coletor | Monta |
| :--- | :--- |
| `Collectors.joining(", ")` | um texto com tudo junto, separado por `", "` |
| `Collectors.groupingBy(chave)` | um `Map` de grupos: chave → lista |
| `Collectors.groupingBy(chave, Collectors.counting())` | chave → quantos |
| `Collectors.partitioningBy(teste)` | dois grupos: `true` e `false` |

```java
1   String nomes = produtos.stream()
2           .map(Produto::getNome)
3           .collect(Collectors.joining(", "));
4   Map<String, Long> porCat = produtos.stream()
5           .collect(Collectors.groupingBy(Produto::getCategoria, Collectors.counting()));
```

Produtos: Mouse e Teclado (Periférico), Cabo e Capa (Acessório), Monitor (Vídeo).

| Linhas | Resultado |
| :--- | :--- |
| 1 a 3 | `"Mouse, Cabo, Monitor, Teclado, Capa"` |
| 4 e 5 | `{Acessório=2, Periférico=2, Vídeo=1}` |

O `groupingBy` faz em uma linha a contagem com `Map` do Módulo 3 (Passo 12).

**Regra:** `collect(Collectors.xxx)` decide o formato do resultado: texto, grupos, contagem ou partição.

### Sua vez
O que dá `.collect(Collectors.partitioningBy(p -> p.getPreco() > 200))` com esses produtos?

> [!TIP]
> **Resposta: `{false=[Mouse, Cabo, Capa], true=[Monitor, Teclado]}`.** Dois grupos: quem passa no teste (Monitor 900, Teclado 320) e quem não passa.

---

## Passo 13: `Optional` (uma caixa que pode estar vazia)

**A ideia:** quando uma busca pode **não achar nada**, devolver `null` é perigoso: quem chama esquece de conferir e leva um `NullPointerException`. O `Optional` é uma **caixa que avisa**: "pode ter algo aqui dentro, ou não. Confira antes de usar". Analogia: uma encomenda. Antes de usar o produto, você abre a caixa e vê se veio.

```java
1   Optional<Produto> r1 = produtos.stream()
2           .filter(p -> p.getNome().equals("Mouse")).findFirst();
3   Optional<Produto> r2 = produtos.stream()
4           .filter(p -> p.getNome().equals("Webcam")).findFirst();
5   System.out.println(r1.isPresent() + " " + r2.isPresent());
6   System.out.println(r2.map(Produto::getNome).orElse("não achei"));
7   r1.ifPresent(p -> System.out.println("achei " + p.getNome()));
```

| Linha | O que acontece | Saída |
| :--- | :--- | :--- |
| 1 e 2 | `findFirst` devolve o primeiro que passou, **dentro de um `Optional`** | (caixa com o Mouse) |
| 3 e 4 | nenhum passou: **caixa vazia** | |
| 5 | `isPresent()`: tem algo dentro? | `true false` |
| 6 | caixa vazia: o `map` não roda e o `orElse` dá o valor reserva | `não achei` |
| 7 | `ifPresent` só roda se houver algo | `achei Mouse` |

| Método | Faz |
| :--- | :--- |
| `isPresent()` | `true` se tem algo |
| `get()` | tira o valor. **Caixa vazia: `NoSuchElementException`** |
| `orElse(reserva)` | o valor, ou a reserva se estiver vazia |
| `ifPresent(ação)` | faz a ação só se tiver algo |
| `map(função)` | transforma o conteúdo, se houver |

Para criar: `Optional.of(x)` (x não pode ser `null`), `Optional.ofNullable(x)` (aceita `null`) e `Optional.empty()`.

**Regras:** `Optional` é para **retorno** de método que pode não achar. Prefira `orElse` e `ifPresent`; `get()` sem conferir é o mesmo erro do `null` com outro nome.

### Sua vez
O que acontece em `r2.get()`?

> [!TIP]
> **Resposta: erro em execução, `NoSuchElementException`.** A caixa está vazia e o `get()` não confere. Use `r2.orElse(...)` ou confira com `isPresent()` antes.

---

## Passo 14: Datas (`LocalDate`)

**A ideia:** o Java tem classes próprias para datas, no pacote `java.time`: `LocalDate` (só a data), `LocalTime` (só a hora) e `LocalDateTime` (as duas). A característica que mais derruba: elas são **imutáveis**. Somar um dia **não muda** a data; **cria outra**. Analogia: um carimbo. Para ter "amanhã", você faz um carimbo novo; o de hoje continua igual.

```java
1   LocalDate d = LocalDate.of(2026, 12, 21);
2   d.plusDays(1);
3   System.out.println(d);
4   LocalDate amanha = d.plusDays(1);
5   System.out.println(amanha);
6   System.out.println(d.getDayOfWeek());
```

| Linha | O que acontece | Saída |
| :--- | :--- | :--- |
| 1 | cria 21/12/2026 (o mês é o número normal: 12 = dezembro) | |
| 2 | cria o dia 22... **e joga fora**: ninguém guardou | |
| 3 | `d` não mudou | `2026-12-21` |
| 4 | agora o resultado foi guardado | |
| 5 | | `2026-12-22` |
| 6 | | `MONDAY` (segunda-feira) |

Outras operações:

| Código | Resultado (com `d` = 21/12/2026) |
| :--- | :--- |
| `d.plusMonths(2)` | `2027-02-21` |
| `d.minusYears(1)` | `2025-12-21` |
| `ChronoUnit.DAYS.between(LocalDate.of(2026, 12, 14), d)` | `7` (dias entre as duas) |
| `ChronoUnit.YEARS.between(LocalDate.of(2000, 3, 15), d)` | `26` (anos completos) |
| `LocalDate.of(2000, 3, 15).isBefore(d)` | `true` |

Para escrever e ler no formato brasileiro, um **formatador**:

```java
DateTimeFormatter br = DateTimeFormatter.ofPattern("dd/MM/yyyy");
System.out.println(d.format(br));                       // 21/12/2026
LocalDate lida = LocalDate.parse("25/12/2026", br);     // texto → data
```

No padrão, `MM` maiúsculo é **mês** e `mm` minúsculo é **minuto**: trocar um pelo outro é um erro clássico.

**Regras:** datas são imutáveis: guarde o resultado de `plusDays` e afins. `ChronoUnit.X.between(a, b)` mede a distância. `ofPattern("dd/MM/yyyy")` para o formato brasileiro.

### Sua vez
Quanto dá `LocalDate.of(2026, 1, 31).plusMonths(1)`?

> [!TIP]
> **Resposta: `2026-02-28`.** Não existe 31 de fevereiro, então o Java usa o **último dia válido** do mês.

---

## Passo 15: Quando **não** usar stream

**A ideia:** stream não é sempre melhor. Ele brilha para **transformar dados** (filtrar, transformar, agrupar, somar). Use o `for` comum quando:

| Situação | Por quê |
| :--- | :--- |
| o laço só imprime ou faz algo simples | o `for` é mais legível |
| você precisa parar no meio (`break`) | stream não tem `break` |
| você precisa do **índice** (`i`) | stream não dá a posição |
| precisa alterar variáveis de fora | a lambda não deixa (Passo 7) |
| a lista é pequena e o código é crítico | montar a esteira tem um custo |

**Regra:** use stream para transformar coleções; use `for` quando o laço tem controle (parar, índice, estado).

### Sua vez
"Percorrer uma lista e parar no primeiro número negativo, imprimindo a posição dele." Stream ou `for`?

> [!TIP]
> **Resposta: `for`.** O problema pede **parar no meio** e **a posição**, as duas coisas que o stream não dá de forma natural.

---

## Resumo: as regras do módulo

| # | Regra |
| :--- | :--- |
| 1 | `class Nome<T>`: um tipo em branco que quem usa preenche |
| 2 | `<T extends X>` limita o `T` e libera os métodos de `X`; no método, o `<T>` vem antes do retorno |
| 3 | Interface funcional = um único método abstrato |
| 4 | Lambda: `(parâmetros) -> resultado`; com chaves, precisa de `return` |
| 5 | `Predicate` testa, `Function` transforma, `Consumer` consome, `Supplier` fornece |
| 6 | `Classe::metodo` é atalho de uma lambda que só repassa |
| 7 | A lambda só lê variáveis de fora, e elas não podem mudar |
| 8 | `stream()` → `filter` (quem passa) → `map` (no que vira) → `toList()` |
| 9 | Sem operação final, nada roda; cada elemento vai até o fim; uso único |
| 10 | `distinct`, `sorted`, `skip`, `limit` reorganizam a esteira |
| 11 | `count`, `anyMatch`, `allMatch`, `sum`, `reduce(inicial, regra)` |
| 12 | `collect(Collectors.joining / groupingBy / partitioningBy)` |
| 13 | `Optional`: `orElse`, `ifPresent`; `get()` em caixa vazia estoura |
| 14 | Datas são imutáveis; guarde o resultado; `MM` é mês, `mm` é minuto |
| 15 | Stream para transformar; `for` para controlar |
