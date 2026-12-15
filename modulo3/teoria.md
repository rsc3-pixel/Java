# Módulo 3: Coleções, um passo de cada vez

No Módulo 2 você criou objetos. Agora o problema é outro: **como guardar muitos deles**. Um sistema real não tem três produtos: tem milhares, e a quantidade muda o tempo todo. O vetor do Módulo 1 tem **tamanho fixo**. Este módulo apresenta as **coleções**: listas que crescem, conjuntos sem repetição e mapas de chave e valor.

O formato é o mesmo: **uma ideia**, **código numerado**, **o dedo**, **a regra** e **sua vez** (tente no papel antes de abrir).

> [!NOTE]
> Tudo deste módulo, menos o Passo 1, vem do pacote `java.util`. No topo do arquivo: `import java.util.*;` (o `*` traz todas as classes do pacote) ou um `import` para cada classe, como `import java.util.ArrayList;`.

---

## Passo 1: Matriz (um vetor de vetores)

**A ideia:** o vetor (Módulo 1, Passo 14) é uma fileira de caixas. Uma **matriz** é uma **tabela**: linhas e colunas. Em Java, ela é um **vetor em que cada posição é outro vetor** (uma linha). Analogia: um prédio. `m[2][1]` é "andar 2, apartamento 1", e os dois começam em 0.

```java
1   int[][] m = {
2       {1, 2, 3},
3       {4, 5, 6},
4       {7, 8, 9}
5   };
6   int soma = 0;
7   for (int i = 0; i < m.length; i++) {            // i percorre as linhas
8       for (int j = 0; j < m[i].length; j++) {     // j percorre as colunas da linha i
9           if (i == j) {
10              soma += m[i][j];
11          }
12      }
13  }
14  System.out.println(soma);
```

| Pedaço | O que vale |
| :--- | :--- |
| `m.length` | número de **linhas**: 3 |
| `m[0].length` | número de **colunas** da linha 0: 3 |
| `m[1][2]` | linha 1, coluna 2: `6` |

O dedo só anota quando `i == j` (a **diagonal**):

| `i` | `j` | `i == j`? | `soma` |
| :--- | :--- | :--- | :--- |
| 0 | 0 | sim, soma `m[0][0]` = 1 | 1 |
| 0 | 1, 2 | não | 1 |
| 1 | 0 | não | 1 |
| 1 | 1 | sim, soma `m[1][1]` = 5 | 6 |
| 1 | 2 | não | 6 |
| 2 | 0, 1 | não | 6 |
| 2 | 2 | sim, soma `m[2][2]` = 9 | 15 |

Saída: `15`. Para criar vazia: `int[][] t = new int[2][3];` (2 linhas, 3 colunas, tudo 0).

**Regras:** `m[linha][coluna]`, os dois a partir de 0. Percorrer = dois `for`, um dentro do outro: o de fora anda nas linhas, o de dentro nas colunas. E, como todo vetor, a matriz **não cresce**: é por isso que existem as coleções.

### Sua vez
Com a mesma matriz, quanto vale `tot` depois de `for (int i = 0; i < m.length; i++) tot += m[i][1];`?

> [!TIP]
> **Resposta: 15.** A coluna fica fixa em 1 e a linha varia: `m[0][1]` + `m[1][1]` + `m[2][1]` = 2 + 5 + 8. É a soma da **coluna do meio**.

---

## Passo 2: `ArrayList` (a lista que cresce)

**A ideia:** um `ArrayList` é um vetor que **cresce sozinho**: você vai adicionando, e ele arruma espaço. Analogia: um fichário. O vetor é um caderno com páginas fixas; o fichário aceita folhas novas a qualquer hora.

```java
1   List<String> tarefas = new ArrayList<>();
2   tarefas.add("Estudar");
3   tarefas.add("Treinar");
4   System.out.println(tarefas.size());
5   System.out.println(tarefas.get(1));
6   System.out.println(tarefas);
```

Desmontando a linha 1:

| Pedaço | O que significa |
| :--- | :--- |
| `List` | o **tipo** da caixa: "uma lista" (é uma interface, Módulo 2, Passo 18) |
| `<String>` | **o que vai dentro**: só textos (Passo 4) |
| `tarefas` | o nome |
| `new ArrayList<>()` | cria a lista, **vazia**. O `<>` vazio copia o tipo da esquerda |

| Linha | Lista depois | Saída |
| :--- | :--- | :--- |
| 1 | `[]` | |
| 2 | `[Estudar]` | |
| 3 | `[Estudar, Treinar]` | |
| 4 | | `2` |
| 5 | posições começam em 0: a 1 é a segunda | `Treinar` |
| 6 | a lista sabe se imprimir | `[Estudar, Treinar]` |

Compare com o vetor:

| | Vetor | `ArrayList` |
| :--- | :--- | :--- |
| Tamanho | fixo | cresce |
| Ler a posição `i` | `v[i]` | `lista.get(i)` |
| Tamanho atual | `v.length` (sem parênteses) | `lista.size()` (com parênteses: é método) |
| Acrescentar | não dá | `lista.add(x)` |

**Regra:** `add` põe no fim; `get(i)` lê a posição `i`; `size()` dá o tamanho. Posição inexistente lança `IndexOutOfBoundsException`.

### Sua vez
Depois das linhas 1 a 3, o que imprime `System.out.println(tarefas.get(2));`?

> [!TIP]
> **Resposta: erro em execução, `IndexOutOfBoundsException`.** A lista tem 2 elementos, nas posições 0 e 1. A posição 2 não existe.

---

## Passo 3: Inserir no meio, trocar e remover

**A ideia:** a lista se reorganiza sozinha. Inserir no meio **empurra** os de trás para a direita; remover **puxa** os de trás para a esquerda. As posições **mudam** depois de cada operação. Analogia: uma fila de pessoas. Quem fura a fila empurra todo mundo; quem sai abre espaço e todos andam um passo.

```java
1   List<String> f = new ArrayList<>();
2   f.add("A");
3   f.add("B");
4   f.add(1, "C");
5   f.remove("A");
6   f.add("D");
7   f.set(0, "E");
```

| Linha | Operação | Lista depois |
| :--- | :--- | :--- |
| 2 e 3 | acrescenta no fim | `[A, B]` |
| 4 | `add(1, "C")`: põe **na posição 1** e empurra o B | `[A, C, B]` |
| 5 | `remove("A")`: tira o **A**; os outros andam para a esquerda | `[C, B]` |
| 6 | no fim | `[C, B, D]` |
| 7 | `set(0, "E")`: **troca** quem está na posição 0 | `[E, B, D]` |

Outros métodos que caem:

| Método | Devolve |
| :--- | :--- |
| `contains(x)` | `true` se `x` está na lista |
| `indexOf(x)` | a posição de `x`, ou **-1** se não estiver |
| `isEmpty()` | `true` se a lista está vazia |
| `remove(i)` (com número) | remove **a posição** `i` |
| `remove(x)` (com objeto) | remove **o elemento** `x` |

**Regra:** `add(i, x)` empurra; `remove` puxa; `set(i, x)` troca sem mudar o tamanho. Depois de cada operação, **refaça a contagem das posições**.

### Sua vez
Lista `[A, B, C, D]`. Rode `remove(1)`, depois `add(1, "X")`, depois `set(0, "Y")`. Como fica?

> [!TIP]
> **Resposta: `[Y, X, C, D]`.** `remove(1)` tira o B: `[A, C, D]`. `add(1, "X")` põe X na posição 1: `[A, X, C, D]`. `set(0, "Y")` troca o A: `[Y, X, C, D]`.

---

## Passo 4: O `<Tipo>` (generics)

**A ideia:** o `<String>` em `List<String>` é uma **etiqueta de conteúdo**: "nesta lista só entra texto". O compilador confere **toda** entrada. Isso se chama **generics**. Analogia: o pote de açúcar com etiqueta "AÇÚCAR". Ninguém guarda sal ali por engano, e quem pega do pote já sabe o que é.

```java
1   List<String> nomes = new ArrayList<>();
2   nomes.add("Ana");
3   nomes.add(42);                  // NÃO COMPILA
4   String primeiro = nomes.get(0); // não precisa de cast
```

| Linha | Por quê |
| :--- | :--- |
| 3 | 42 não é `String`: *incompatible types* |
| 4 | o compilador sabe que tudo ali é `String`: `get` já devolve `String` |

**Regra:** `Colecao<Tipo>` faz o compilador barrar o tipo errado na hora de compilar, em vez de o programa quebrar depois. Use sempre.

### Sua vez
`List<Produto> lista = new ArrayList<>();` Compila `lista.add(new Produto(...))`? E `lista.add("Caneta")`?

> [!TIP]
> **Resposta: o primeiro compila; o segundo não.** A lista só aceita `Produto`. Um texto não é um Produto.

---

## Passo 5: Números na lista (`Integer` e a pegadinha do `remove`)

**A ideia:** coleções só guardam **objetos**, e `int` não é objeto. Por isso `List<int>` **não compila**. Para cada tipo simples existe uma **classe "embrulho"**, e o Java embrulha e desembrulha sozinho:

| Tipo simples | Embrulho |
| :--- | :--- |
| `int` | `Integer` |
| `double` | `Double` |
| `boolean` | `Boolean` |
| `char` | `Character` |
| `long` | `Long` |

```java
1   List<Integer> idades = new ArrayList<>();
2   idades.add(25);                  // o 25 é embrulhado num Integer sozinho
3   int primeira = idades.get(0);    // e desembrulhado sozinho
```

**A pegadinha mais cobrada:** `remove` tem duas versões (sobrecarga, Módulo 1, Passo 19): `remove(int posição)` e `remove(Object elemento)`. Numa lista de `Integer`, um número solto escolhe **a posição**.

```java
1   List<Integer> n = new ArrayList<>(List.of(10, 20, 30, 2));
2   n.remove(2);
3   System.out.println(n);
```

| Linha | O que o compilador escolhe | Lista depois |
| :--- | :--- | :--- |
| 1 | `List.of(...)` cria a lista já com os valores | `[10, 20, 30, 2]` |
| 2 | `2` é um `int`: escolhe `remove(int posição)` e tira **a posição 2**, que é o 30 | `[10, 20, 2]` |

Para remover **o número 2**, embrulhe: `n.remove(Integer.valueOf(2));` → `[10, 20, 30]`.

Duas outras armadilhas dos embrulhos:
* Embrulho é **objeto**: compare com `.equals()`, não com `==`. Com `Integer a = 1000, b = 1000;`, `a == b` dá **`false`**. (Até 127 dá `true`, porque o Java reaproveita os números pequenos, o que torna o bug ainda mais traiçoeiro.)
* `Integer x = null; int y = x;` compila, mas dá `NullPointerException`: não existe número para desembrulhar.

**Regras:** `List<Integer>`, nunca `List<int>`. `remove(número)` tira a **posição**; `remove(Integer.valueOf(número))` tira o **valor**. Embrulhos se comparam com `equals`.

### Sua vez
Lista `[5, 0, 7]`. Como fica depois de `remove(0)`? E, partindo de novo de `[5, 0, 7]`, depois de `remove(Integer.valueOf(0))`?

> [!TIP]
> **Resposta: `[0, 7]` e `[5, 7]`.** `remove(0)` tira a **posição 0**, que é o 5. `remove(Integer.valueOf(0))` tira o **valor 0**.

---

## Passo 6: Remover enquanto percorre (a armadilha)

**A ideia:** remover elementos **durante** um for-each quebra a contagem interna da lista, e o Java dispara `ConcurrentModificationException`. Analogia: contar as pessoas de uma fila enquanto elas saem dela: você se perde.

```java
1   List<String> nomes = new ArrayList<>(List.of("Ana", "Bruno", "Carla"));
2   for (String n : nomes) {
3       if (n.startsWith("A")) {
4           nomes.remove(n);
5       }
6   }
```

| Volta | `n` | O que acontece |
| :--- | :--- | :--- |
| 1ª | "Ana" | começa com A: remove. A lista vira `[Bruno, Carla]` |
| 2ª | | o for-each percebe que a lista mudou por fora: **`ConcurrentModificationException`** |

> [!WARNING]
> **Não confie em "às vezes funciona".** Se a condição fosse `startsWith("B")` (remover o **penúltimo**), não daria erro: o laço acharia que já chegou ao fim e terminaria antes de olhar a Carla. O código está errado nos dois casos; num deles o erro só fica escondido.

As duas saídas corretas:

```java
// Opção 1: o Iterator, que sabe remover com segurança
Iterator<String> it = nomes.iterator();
while (it.hasNext()) {             // ainda tem alguém?
    String n = it.next();          // pega o próximo
    if (n.startsWith("A")) {
        it.remove();               // remove pelo iterador, não pela lista
    }
}

// Opção 2: removeIf (a seta -> é uma lambda, explicada no Módulo 5)
nomes.removeIf(n -> n.startsWith("A"));
```

As duas deixam `[Bruno, Carla]`.

**Regra:** nunca chame `lista.remove` dentro de um for-each da mesma lista. Use `Iterator` com `it.remove()` ou `removeIf`.

### Sua vez
E com o `for` de índice? Lista `[2, 4, 5, 6]`:
```java
for (int i = 0; i < pares.size(); i++) {
    if (pares.get(i) % 2 == 0) pares.remove(i);
}
```
Como fica a lista?

> [!TIP]
> **Resposta: `[4, 5]`.** Não dá exceção, mas **pula** elementos. Com `i` = 0, remove o 2 e todos andam para a esquerda: o 4 vai para a posição 0. Aí o `i` vira 1 e olha o **5**: o 4 nunca foi conferido. Com `i` = 2, olha o 6 e remove. Sobra `[4, 5]`. É mais um motivo para usar `removeIf`.

---

## Passo 7: A família das coleções (qual escolher)

**A ideia:** `ArrayList` é uma das várias coleções. Elas se dividem em famílias pelo **comportamento**:

```
                Collection
         _________|_________
        |         |         |
      List       Set      Queue
   (ordem e    (sem       (fila)
   repetição)  repetição)

   Map: chave → valor (família à parte)
```

| Família | Repete? | Tem posição? | Analogia |
| :--- | :--- | :--- | :--- |
| `List` | sim | sim (`get(i)`) | uma fila numerada |
| `Set` | **não** | não | um saco de figurinhas sem repetidas |
| `Queue` | sim | não: entra no fim, sai do começo | a fila do banco |
| `Map` | chaves não; valores sim | não: busca pela **chave** | uma agenda: nome → telefone |

O costume é **declarar pela família** e **criar pela classe concreta**:

```java
List<String> nomes = new ArrayList<>();     // a caixa diz "uma lista"; o objeto é um ArrayList
```

Assim, se um dia trocar `ArrayList` por `LinkedList`, só esta linha muda. É o polimorfismo do Módulo 2 (Passo 13).

**Regra:** `List`, `Set`, `Map` são **interfaces** (não dão `new`); `ArrayList`, `HashSet`, `HashMap` são as classes concretas.

### Sua vez
`List<String> l = new List<>();` compila?

> [!TIP]
> **Resposta: não.** `List` é interface, e interface não vira objeto (Módulo 2, Passo 18): *List is abstract; cannot be instantiated*. Use `new ArrayList<>()`.

---

## Passo 8: `LinkedList` (quando as pontas importam)

**A ideia:** `LinkedList` também é uma `List`, mas guardada de outro jeito: cada elemento sabe **quem vem antes e quem vem depois**, como os vagões de um trem engatados. Inserir no começo é só engatar um vagão novo. Já achar o 500º vagão exige andar vagão por vagão.

```java
1   LinkedList<String> fila = new LinkedList<>();
2   fila.addLast("Ana");
3   fila.addLast("Bia");
4   fila.addFirst("Urgente");
5   System.out.println(fila.removeFirst() + " " + fila);
```

| Linha | Fila depois |
| :--- | :--- |
| 2 e 3 | `[Ana, Bia]` |
| 4 | `[Urgente, Ana, Bia]` |
| 5 | tira o primeiro e imprime `Urgente [Ana, Bia]` |

| Operação | `ArrayList` | `LinkedList` |
| :--- | :--- | :--- |
| Ler a posição `i` | **rápido** | lento (anda vagão por vagão) |
| Inserir ou remover no **começo** | lento (empurra todos) | **rápido** |
| Inserir ou remover no **fim** | rápido | rápido |

**Regra:** use `ArrayList` por padrão. `LinkedList` só quando o programa vive inserindo e removendo nas pontas.

### Sua vez
Um sistema lê a posição `i` de uma lista milhares de vezes e quase nunca insere. Qual usar?

> [!TIP]
> **Resposta: `ArrayList`.** Ler por posição é o ponto forte dele e o ponto fraco da `LinkedList`.

---

## Passo 9: `Set` (sem repetidos)

**A ideia:** um `Set` **recusa repetidos** sem dar erro: o `add` simplesmente devolve `false`. Analogia: o álbum de figurinhas. A repetida não entra.

```java
1   Set<String> emails = new HashSet<>();
2   boolean r1 = emails.add("a@x.com");
3   boolean r2 = emails.add("a@x.com");
4   System.out.println(r1 + " " + r2 + " " + emails.size());
```

| Linha | O que acontece | Devolve |
| :--- | :--- | :--- |
| 2 | é novo: entra | `true` |
| 3 | repetido: **não entra**, sem erro | `false` |
| 4 | | imprime `true false 1` |

As três versões diferem **na ordem**:

| Classe | Ordem ao imprimir | Exemplo com Zeca, Ana, Bruno |
| :--- | :--- | :--- |
| `HashSet` | **sem ordem garantida** (a mais rápida) | imprevisível |
| `LinkedHashSet` | a ordem em que entraram | `[Zeca, Ana, Bruno]` |
| `TreeSet` | **ordenada** | `[Ana, Bruno, Zeca]` |

Um `Set` **não tem** `get(i)`: não existe "posição". Para ver os elementos, percorra com for-each.

**Regra:** `Set` = sem repetidos. `HashSet` sem ordem, `LinkedHashSet` na ordem de entrada, `TreeSet` ordenado.

### Sua vez
`Set<Integer> s = new TreeSet<>(List.of(5, 1, 5, 3, 1));` O que imprime `System.out.println(s + " " + s.size());`?

> [!TIP]
> **Resposta: `[1, 3, 5] 3`.** Os repetidos (5 e 1) entram uma vez só, e o `TreeSet` ordena.

---

## Passo 10: `Set` com objetos seus (`equals` e `hashCode`)

**A ideia:** como o `HashSet` sabe que dois elementos são "o mesmo"? Ele pergunta ao `hashCode()` e ao `equals()` de cada objeto. `String` e `Integer` já vêm com os dois prontos. **As suas classes não**: o padrão compara **endereços** (Módulo 2, Passo 2), e dois `new` nunca são iguais.

```java
1   class Produto {
2       String nome; double preco;
3       Produto(String n, double p) { nome = n; preco = p; }
4   }
5
6   Set<Produto> ps = new HashSet<>();
7   ps.add(new Produto("Mouse", 150));
8   ps.add(new Produto("Mouse", 150));
9   System.out.println(ps.size());
```

| Linha | O que o `HashSet` pergunta | Resultado |
| :--- | :--- | :--- |
| 8 | "este objeto é igual a algum que já tenho?" Pelo padrão, compara endereços: são dois `new`, então **não** | entra |
| 9 | | `2` (o "repetido" entrou) |

A solução é ensinar a classe a se comparar, sobrescrevendo **os dois** métodos com o **mesmo critério** (o molde completo está no Módulo 7, Passo 8):

```java
@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Produto)) return false;
    Produto x = (Produto) o;
    return nome.equals(x.nome) && preco == x.preco;
}

@Override
public int hashCode() {
    return Objects.hash(nome, preco);      // os mesmos campos do equals
}
```

Com isso, a linha 9 imprime `1`.

**Regra:** para `HashSet` e `HashMap` reconhecerem objetos seus como iguais, sobrescreva `equals` **e** `hashCode`, usando os mesmos atributos. Só um dos dois não funciona.

### Sua vez
Por que não basta sobrescrever só o `equals`?

> [!TIP]
> **Resposta:** o `HashSet` usa **primeiro** o `hashCode` para escolher a "gaveta" onde procurar. Sem sobrescrever o `hashCode`, dois produtos iguais caem em gavetas diferentes, e o `equals` nem chega a ser chamado. Os dois continuam entrando.

---

## Passo 11: `Map` (chave → valor)

**A ideia:** um `Map` guarda **pares**: uma **chave** única aponta para um **valor**. Você busca pelo **nome da chave**, não pela posição. Analogia: a agenda do celular. O nome é a chave; o telefone é o valor. Salvar o mesmo nome de novo **troca** o telefone, não cria outro contato.

```java
1   Map<String, Double> estoque = new HashMap<>();
2   estoque.put("Mouse", 150.0);
3   estoque.put("Teclado", 320.0);
4   estoque.put("Mouse", 175.0);
5   System.out.println(estoque.get("Mouse"));
6   System.out.println(estoque.get("Monitor"));
7   System.out.println(estoque.getOrDefault("Monitor", 0.0));
8   System.out.println(estoque.size());
```

Desmontando a linha 1: `Map<String, Double>` = "um mapa cuja **chave** é `String` e cujo **valor** é `Double`".

| Linha | O que acontece | Mapa depois | Saída |
| :--- | :--- | :--- | :--- |
| 2 | chave nova | `{Mouse=150.0}` | |
| 3 | chave nova | `{Mouse=150.0, Teclado=320.0}` | |
| 4 | chave **já existe**: **troca** o valor | `{Mouse=175.0, Teclado=320.0}` | |
| 5 | busca pela chave | | `175.0` |
| 6 | chave que não existe: devolve `null` | | `null` |
| 7 | não existe: devolve o **padrão** que você deu | | `0.0` |
| 8 | dois pares | | `2` |

Outros: `containsKey("Mouse")` (a chave existe?), `remove("Teclado")` (tira o par). As versões: `HashMap` (sem ordem), `LinkedHashMap` (ordem de entrada), `TreeMap` (chaves ordenadas).

**Regras:** `put` cria ou **troca**; `get` busca pela chave (ou `null`); `getOrDefault` evita o `null`.

### Sua vez
```java
Map<String, Integer> idades = new HashMap<>();
idades.put("Ana", 20);
idades.put("Ana", idades.get("Ana") + 1);
System.out.println(idades.get("Ana"));
```

> [!TIP]
> **Resposta: `21`.** O `get` lê 20, soma 1, e o `put` na mesma chave **troca** o valor.

---

## Passo 12: Contar com um `Map` (o uso mais comum)

**A ideia:** o `Map` é a ferramenta para **contar** coisas: quantas vezes cada palavra aparece, quantos pedidos cada cliente fez. O truque é a linha `put(chave, getOrDefault(chave, 0) + 1)`: "pegue a contagem atual (ou 0, se for a primeira vez), some 1 e guarde".

```java
1   String[] palavras = {"sol", "mar", "sol", "céu", "sol"};
2   Map<String, Integer> cont = new TreeMap<>();
3   for (String p : palavras) {
4       cont.put(p, cont.getOrDefault(p, 0) + 1);
5   }
6   for (Map.Entry<String, Integer> e : cont.entrySet()) {
7       System.out.println(e.getKey() + " = " + e.getValue());
8   }
```

| Volta | `p` | `getOrDefault` devolve | Mapa depois |
| :--- | :--- | :--- | :--- |
| 1ª | sol | 0 (primeira vez) | `{sol=1}` |
| 2ª | mar | 0 | `{mar=1, sol=1}` |
| 3ª | sol | 1 | `{mar=1, sol=2}` |
| 4ª | céu | 0 | `{céu=1, mar=1, sol=2}` |
| 5ª | sol | 2 | `{céu=1, mar=1, sol=3}` |

O `TreeMap` deixa as chaves em ordem alfabética. Saída: `céu = 1`, `mar = 1`, `sol = 3`.

As linhas 6 e 7 são o jeito de **percorrer** um mapa. Desmontando:

| Pedaço | O que significa |
| :--- | :--- |
| `cont.entrySet()` | o conjunto de **pares** do mapa |
| `Map.Entry<String, Integer> e` | cada par, com chave `String` e valor `Integer` |
| `e.getKey()` e `e.getValue()` | a chave e o valor do par |

Se só precisar das chaves: `for (String k : cont.keySet())`. Só dos valores: `for (Integer v : cont.values())`.

**Regra:** para contar, `put(x, getOrDefault(x, 0) + 1)`. Para percorrer pares, `entrySet()` com `getKey()` e `getValue()`.

### Sua vez
Com `{"a", "b", "a"}` e um `HashMap`, quanto vale `cont.get("a")` no fim? E `cont.get("c")`?

> [!TIP]
> **Resposta: `2` e `null`.** "a" aparece duas vezes. "c" nunca foi posto no mapa, e `get` de uma chave inexistente devolve `null`.

---

## Passo 13: Ordenar com `Collections.sort`

**A ideia:** a classe `Collections` traz ferramentas prontas para listas: ordenar, inverter, achar o maior e o menor.

```java
1   List<String> ns = new ArrayList<>(List.of("Zeca", "Ana", "Bruno"));
2   Collections.sort(ns);
3   System.out.println(ns);
4   Collections.reverse(ns);
5   System.out.println(ns);
6   List<Integer> ni = new ArrayList<>(List.of(5, 1, 9));
7   Collections.sort(ni);
8   System.out.println(ni + " " + Collections.max(ni) + " " + Collections.min(ni));
```

| Linha | O que faz | Saída |
| :--- | :--- | :--- |
| 2 e 3 | ordena em ordem alfabética | `[Ana, Bruno, Zeca]` |
| 4 e 5 | **inverte** a ordem atual (não ordena ao contrário do nada) | `[Zeca, Bruno, Ana]` |
| 7 e 8 | números em ordem crescente | `[1, 5, 9] 9 1` |

**A pegadinha:** na ordem do Java, **maiúsculas vêm antes de minúsculas**. `["banana", "Uva", "abacate"]` ordenada vira `[Uva, abacate, banana]`.

**Regra:** `Collections.sort(lista)` ordena textos e números sozinho. Funciona porque `String` e `Integer` sabem se comparar (Passo 14).

### Sua vez
Por que `Collections.sort` com uma lista de `Produto` (uma classe sua, sem nada especial) não compila?

> [!TIP]
> **Resposta:** o Java não sabe **qual produto vem antes**: pelo nome? pelo preço? A classe precisa dizer, implementando `Comparable` (Passo 14), ou você passa um `Comparator` (Passo 15).

---

## Passo 14: `Comparable` (a ordem natural da sua classe)

**A ideia:** para a sua classe poder ser ordenada, ela implementa a interface `Comparable` e escreve o método **`compareTo`**, que compara **este** objeto com **outro** e devolve um número:

| `compareTo` devolve | Significa |
| :--- | :--- |
| **negativo** | este vem **antes** |
| **zero** | empate |
| **positivo** | este vem **depois** |

Analogia: o juiz de uma fila de alturas. Ele olha dois alunos e diz "este vai antes", "empate" ou "este vai depois". O `sort` chama o juiz quantas vezes precisar.

```java
1   class Aluno implements Comparable<Aluno> {
2       String nome; double nota;
3       Aluno(String n, double t) { nome = n; nota = t; }
4
5       @Override
6       public int compareTo(Aluno outro) {
7           return Double.compare(this.nota, outro.nota);
8       }
9   }
10
11  List<Aluno> al = new ArrayList<>(List.of(
12      new Aluno("Caio", 7.5), new Aluno("Ana", 9.0), new Aluno("Bia", 6.0)));
13  Collections.sort(al);
```

A linha 7 usa `Double.compare(a, b)`, que já devolve negativo, zero ou positivo:

| Comparação | `Double.compare` | Quem vem antes |
| :--- | :--- | :--- |
| Caio (7.5) com Ana (9.0) | negativo | Caio |
| Bia (6.0) com Caio (7.5) | negativo | Bia |

Resultado: `[Bia(6.0), Caio(7.5), Ana(9.0)]`, da menor nota para a maior.

**Regras:** `implements Comparable<SuaClasse>` + `public int compareTo(SuaClasse outro)`. Para números, use `Double.compare` ou `Integer.compare`. Para textos, `this.nome.compareTo(outro.nome)`.

### Sua vez
Como mudar a linha 7 para ordenar da **maior** nota para a menor?

> [!TIP]
> **Resposta:** inverta a ordem dos argumentos: `return Double.compare(outro.nota, this.nota);`. Agora a nota maior dá "negativo" e vem antes.

---

## Passo 15: `Comparator` (outras ordens, sem mexer na classe)

**A ideia:** o `Comparable` define **uma** ordem, a "natural". Para ordenar de **outro** jeito (por nome, em vez de nota), você entrega à lista um **`Comparator`**: um juiz avulso, escrito fora da classe.

```java
1   al.sort(new Comparator<Aluno>() {
2       @Override
3       public int compare(Aluno p, Aluno q) {
4           return p.nome.compareTo(q.nome);
5       }
6   });
```

Desmontando a linha 1: `new Comparator<Aluno>() { ... }` cria, ali mesmo, um objeto de uma classe **sem nome** que implementa a interface `Comparator`. É verboso; o Módulo 5 mostra a forma curta:

```java
al.sort(Comparator.comparing(Aluno::getNome));
```

Depois da linha 6, a lista fica `[Ana(9.0), Bia(6.0), Caio(7.5)]`.

| | `Comparable` | `Comparator` |
| :--- | :--- | :--- |
| Onde fica | **dentro** da classe | **fora**, avulso |
| Método | `compareTo(outro)` (um parâmetro) | `compare(a, b)` (dois parâmetros) |
| Quantas ordens | uma (a natural) | quantas quiser |
| Uso | `Collections.sort(lista)` | `lista.sort(comparador)` |

**Regra:** `Comparable` = a ordem padrão da classe. `Comparator` = qualquer outra ordem, sem mexer na classe.

### Sua vez
Quanto vale `"b".compareTo("a")`? E `"a".compareTo("b")`?

> [!TIP]
> **Resposta: positivo (1) e negativo (-1).** "b" vem **depois** de "a", então `"b".compareTo("a")` é positivo. O contrário é negativo.

---

## Passo 16: Qual coleção usar (tabela de decisão)

| Preciso de... | Use |
| :--- | :--- |
| uma lista com ordem, repetição e acesso por posição | `ArrayList` |
| inserir e remover muito nas pontas | `LinkedList` |
| garantir que não há repetidos | `HashSet` |
| sem repetidos, na ordem em que entraram | `LinkedHashSet` |
| sem repetidos e sempre ordenado | `TreeSet` |
| buscar um valor por uma chave | `HashMap` |
| buscar por chave, com as chaves ordenadas | `TreeMap` |
| tamanho fixo e conhecido | vetor `[]` |

### Sua vez
Qual usar para: (a) a lista de produtos de um carrinho, que pode ter o mesmo produto duas vezes; (b) o conjunto de CPFs já cadastrados; (c) o saldo de cada conta, buscado pelo número da conta?

> [!TIP]
> **Resposta:** (a) `ArrayList` (aceita repetidos e mantém a ordem). (b) `HashSet` (sem repetidos, e a busca com `contains` é rápida). (c) `HashMap<Integer, Double>` (número da conta → saldo).

---

## Resumo: as regras do módulo

| # | Regra |
| :--- | :--- |
| 1 | Matriz: `m[linha][coluna]`; dois `for`, o de fora nas linhas |
| 2 | `ArrayList`: `add`, `get(i)`, `size()`; cresce sozinho |
| 3 | `add(i, x)` empurra, `remove` puxa, `set` troca; recontar as posições |
| 4 | `<Tipo>` faz o compilador barrar o tipo errado |
| 5 | `List<Integer>`; `remove(2)` tira a posição, `remove(Integer.valueOf(2))` tira o valor |
| 6 | Não remova dentro do for-each: use `Iterator` ou `removeIf` |
| 7 | `List`, `Set`, `Map` são interfaces; crie com `ArrayList`, `HashSet`, `HashMap` |
| 8 | `ArrayList` por padrão; `LinkedList` para as pontas |
| 9 | `Set` recusa repetidos (`add` devolve `false`); `TreeSet` ordena |
| 10 | Objetos seus no `HashSet`: sobrescreva `equals` e `hashCode` juntos |
| 11 | `Map`: `put` cria ou troca; `get` devolve o valor ou `null` |
| 12 | Contar: `put(x, getOrDefault(x, 0) + 1)`; percorrer com `entrySet()` |
| 13 | `Collections.sort`, `reverse`, `max`, `min`; maiúsculas antes de minúsculas |
| 14 | `Comparable`: `compareTo` devolve negativo (antes), zero ou positivo (depois) |
| 15 | `Comparator`: outra ordem, de fora da classe |
| 16 | Escolha pela pergunta: repete? tem posição? busca por chave? precisa de ordem? |
