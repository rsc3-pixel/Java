# Módulo 1: Fundamentos do Java, um passo de cada vez

Este módulo ensina a base do Java **um pedaço de cada vez**, sempre do mesmo jeito:

1. **Uma ideia só**, explicada em poucas linhas, com uma analogia.
2. **Um código pequeno com as linhas numeradas.**
3. **O "dedo":** uma tabela que mostra, linha por linha, por onde o Java passa e quanto vale cada variável.
4. **A regra numa frase**, para levar para a prova.
5. **Sua vez:** uma variação para resolver **no papel**. A resposta fica fechada logo abaixo, no botão "Ver resposta". **Tente antes de abrir.**

> [!IMPORTANT]
> Não pule passos. Cada um usa o anterior. Errou um "sua vez"? Releia o passo antes de seguir.

**O truque do dedo:** imagine que o Java lê o código com o dedo, de cima para baixo, uma linha por vez. Toda questão de "o que imprime?" se resolve andando com o dedo e anotando o valor das variáveis numa tabela. Faça isso no papel.

**Sobre a verbosidade:** o Java escreve muito para dizer pouco. A boa notícia é que quase tudo que parece "palavrão" é **molde fixo**, que se repete igual em todo programa. Por isso, sempre que aparecer uma linha comprida, ela vai ser **desmontada pedaço por pedaço**, e no fim há uma colinha com os moldes.

---

## Passo 1: Do código ao programa (`javac` e `java`)

**A ideia:** o computador não entende Java. O caminho tem duas etapas:

1. **`javac` (o compilador)** lê o seu `Aula.java`, confere a gramática e gera o `Aula.class`, escrito em **bytecode**.
2. **`java` (a JVM)** lê o `.class` e executa.

Analogia: você escreve uma receita em português (`.java`). O `javac` é o **revisor e tradutor**: se a receita tem erro de gramática, ele recusa e nem traduz. Se está certa, ele traduz para um idioma universal (bytecode). A JVM é o **cozinheiro**, que existe em todo país (Windows, Linux, Mac) e entende esse idioma universal.

```
Aula.java  --javac-->  Aula.class  --java-->  programa rodando
(você)     (revisor)   (bytecode)   (JVM)
```

Isso gera os **dois tipos de erro** que caem em prova:

| Tipo de erro | Quem acha | Quando | Exemplo |
| :--- | :--- | :--- | :--- |
| **Erro de compilação** | `javac` | antes de rodar; nada roda | esqueceu `;`, tipo errado (`int x = "oi";`) |
| **Erro de execução** (exceção) | JVM | com o programa rodando | divisão inteira por zero, posição de vetor que não existe |

**Regra:** "não compila" = o revisor recusou, **nenhuma linha roda**. "Dá erro em execução" = rodou até a linha do problema e parou ali.

### Sua vez
Um programa tem 10 linhas que imprimem. A linha 7 tem `int x = "dez";`. Quantas linhas imprimem?

> [!TIP]
> **Resposta: nenhuma.** `int x = "dez";` é erro de **compilação** (texto numa caixa de número). O `javac` recusa o arquivo e o programa nem existe para rodar. Se o problema fosse de execução (por exemplo `10 / 0` na linha 7), as linhas 1 a 6 rodariam.

---

## Passo 2: A estrutura mínima (desmontando o `main`)

**A ideia:** em Java **todo código mora dentro de uma classe**, e o programa começa sempre pelo método `main`. Essa estrutura é molde: você copia igual toda vez.

```java
1   public class Aula {
2       public static void main(String[] args) {
3           System.out.println("Olá!");
4       }
5   }
```

Desmontando a linha 1:

| Pedaço | O que significa | Obrigatório? |
| :--- | :--- | :--- |
| `public` | qualquer um pode usar a classe | sim, para a classe principal |
| `class` | "vou definir uma classe" | sim |
| `Aula` | o nome. **Tem que ser igual ao nome do arquivo** (`Aula.java`) | sim |
| `{ ... }` | o corpo da classe | sim |

Desmontando a linha 2, que é a mais assustadora:

| Pedaço | O que significa | Analogia |
| :--- | :--- | :--- |
| `public` | a JVM, que está "de fora", consegue chamar | porta destrancada |
| `static` | dá para chamar sem criar objeto (no Módulo 2 isso fica claro) | botão que funciona sem ligar a máquina |
| `void` | o método não devolve nada | um recado, não uma pergunta |
| `main` | o nome que a JVM procura para começar | a porta de entrada |
| `String[] args` | um vetor de textos vindo da linha de comando (quase nunca usado) | correspondência na caixa |

Desmontando a linha 3:

| Pedaço | O que significa |
| :--- | :--- |
| `System` | uma classe pronta do Java que representa o sistema |
| `.out` | a "saída" do sistema, ou seja, a tela |
| `.println(...)` | imprime e **pula linha** (`ln` = *line*) |
| `;` | fim da instrução. Toda instrução termina com `;` |

**Regra:** classe com o mesmo nome do arquivo, `public static void main(String[] args)` copiado igualzinho, toda instrução com `;`.

### Sua vez
O arquivo se chama `Teste.java` e começa com `public class Prova {`. Compila?

> [!TIP]
> **Resposta: não compila.** Classe `public` precisa ter o mesmo nome do arquivo. Ou renomeia o arquivo para `Prova.java`, ou a classe para `Teste`.

---

## Passo 3: Variáveis (caixas com etiqueta)

**A ideia:** uma variável é uma **caixa com etiqueta e com formato**. A etiqueta é o nome. O formato é o tipo: numa caixa de `int` só cabe número inteiro. E o `=` **não é "igual"**: é "**copie o valor da direita para dentro da caixa da esquerda**".

```java
1   int x = 5;
2   int y = x;
3   x = 10;
4   System.out.println(x + " " + y);
```

| Linha | O que acontece | `x` | `y` |
| :--- | :--- | :--- | :--- |
| 1 | cria a caixa `x` e põe 5 | 5 | |
| 2 | cria `y` e **copia** o valor de `x` (5) | 5 | 5 |
| 3 | troca o conteúdo de `x`. `y` **não muda**: ele recebeu uma cópia | **10** | 5 |
| 4 | imprime | | |

Saída: `10 5`

Desmontando a linha 1: `int` (o formato da caixa) `x` (a etiqueta) `=` (copie para dentro) `5` (o valor) `;` (fim).

Os tipos que você vai usar:

| Tipo | Guarda | Exemplo | Detalhe |
| :--- | :--- | :--- | :--- |
| `int` | inteiro | `int idade = 25;` | o padrão para números inteiros |
| `long` | inteiro grande | `long cpf = 12345678901L;` | o `L` no fim avisa que é `long` |
| `double` | número com vírgula | `double preco = 9.90;` | usa **ponto**, não vírgula |
| `boolean` | `true` ou `false` | `boolean ativo = true;` | só esses dois valores |
| `char` | **um** caractere | `char letra = 'A';` | **aspas simples** |
| `String` | texto | `String nome = "Ana";` | **aspas duplas**, S maiúsculo (é classe) |

**Regra:** `=` copia o valor. Mudar uma caixa depois não muda as caixas que receberam cópia antes.

### Sua vez
O que imprime?
```java
1   int p = 3;
2   int q = 7;
3   int t = p;
4   p = q;
5   q = t;
6   System.out.println(p + " " + q);
```

> [!TIP]
> **Resposta: `7 3`.** É a **troca** de valores. Linha 3: `t` = 3 (guarda o `p` antigo). Linha 4: `p` = 7. Linha 5: `q` = `t` = 3. Sem a caixa `t`, o 3 se perderia na linha 4.

---

## Passo 4: Divisão inteira, resto e conversão (a pegadinha nº 1)

**A ideia:** **inteiro dividido por inteiro dá inteiro.** O Java joga fora a parte quebrada, sem arredondar. Se pelo menos um dos lados for `double`, a conta é feita com vírgula. O `%` dá **o resto** da divisão.

```java
1   System.out.println(7 / 2);
2   System.out.println(7 % 2);
3   System.out.println(7 / 2.0);
4   System.out.println((double) 7 / 2);
5   System.out.println((double) (7 / 2));
6   System.out.println((int) 3.9);
```

| Linha | Conta | Por quê | Saída |
| :--- | :--- | :--- | :--- |
| 1 | `int / int` | a parte ,5 é jogada fora | `3` |
| 2 | resto de 7 por 2 | 7 = 2×3 **+ 1** | `1` |
| 3 | `int / double` | um lado é double, então a conta é com vírgula | `3.5` |
| 4 | `(double) 7` primeiro, depois `/ 2` | o 7 vira 7.0 **antes** de dividir | `3.5` |
| 5 | `(7 / 2)` primeiro, depois `(double)` | divide **antes** (dá 3), depois vira 3.0. Tarde demais | `3.0` |
| 6 | `(int) 3.9` | o *cast* para `int` **corta**, não arredonda | `3` |

O `(double)` e o `(int)` na frente de um valor se chamam **cast** (conversão). Pense num funil: `(int)` força o valor a passar pelo funil de inteiro, e a parte quebrada fica para trás.

**Regras:**
* `int / int` = `int`, sempre cortando.
* Converter de "menor" para "maior" é automático (`double d = 5;` vale). De "maior" para "menor" exige cast (`int i = 3.9;` **não compila**; `int i = (int) 3.9;` compila e dá 3).
* `%` é ótimo para "é par?" (`n % 2 == 0`) e "é divisível por 5?" (`n % 5 == 0`).

### Sua vez
```java
1   int n1 = 7, n2 = 8;
2   double media = (n1 + n2) / 2;
3   System.out.println(media);
```
O que imprime? E como consertar para dar a média certa?

> [!TIP]
> **Resposta: `7.0`.** `(7 + 8) / 2` é `15 / 2`, `int / int`, que dá **7**. Só **depois** o 7 é guardado na caixa `double`, virando 7.0. A caixa ser `double` não salva a conta. Conserto: `(n1 + n2) / 2.0`, que dá `7.5`.

---

## Passo 5: `++`, `--`, `+=` (atalhos de conta)

**A ideia:** `x++` é atalho de `x = x + 1`. A pegadinha é **quando** a soma acontece se o `++` estiver dentro de outra conta:

* `x++` (depois): **usa** o valor atual, **depois** soma.
* `++x` (antes): **soma** primeiro, depois usa.

```java
1   int c = 5;
2   int d = c++;
3   int e = 5;
4   int f = ++e;
```

| Linha | O que acontece | `c` | `d` | `e` | `f` |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | | 5 | | | |
| 2 | `d` recebe o valor **atual** (5), **depois** `c` vira 6 | 6 | **5** | | |
| 3 | | 6 | 5 | 5 | |
| 4 | `e` vira 6 **primeiro**, depois `f` recebe 6 | 6 | 5 | 6 | **6** |

Os outros atalhos: `x += 3` é `x = x + 3`; `x *= 2` é `x = x * 2`. Vale para `-=`, `/=` e `%=`.

**Regra:** sozinho na linha (`i++;`), tanto faz. Dentro de uma conta, `x++` entrega o valor velho e `++x` entrega o novo.

### Sua vez
```java
1   int h = 10;
2   int k = h++ + h;
3   System.out.println(h + " " + k);
```

> [!TIP]
> **Resposta: `11 21`.** O dedo lê a conta da esquerda para a direita. `h++` entrega **10** e faz `h` virar 11. Depois vem `+ h`, que agora vale **11**. Então `k = 10 + 11 = 21`, e `h` terminou em 11.

---

## Passo 6: O `+` com texto (concatenação)

**A ideia:** o `+` tem **duas profissões**: com números, soma; se um dos lados for `String`, **cola** os textos. O dedo lê **da esquerda para a direita**, e a partir do momento em que aparece uma `String`, todo `+` seguinte vira colagem.

```java
1   System.out.println(1 + 2 + "3");
2   System.out.println("1" + 2 + 3);
3   System.out.println("1" + (2 + 3));
4   System.out.println("Total: " + 10 + 5);
5   System.out.println('A' + 1);
```

| Linha | Passo a passo | Saída |
| :--- | :--- | :--- |
| 1 | `1 + 2` = 3 (números) → `3 + "3"` = `"33"` (colou) | `33` |
| 2 | `"1" + 2` = `"12"` (já é texto) → `"12" + 3` = `"123"` | `123` |
| 3 | o parêntese roda primeiro: `2 + 3` = 5 → `"1" + 5` | `15` |
| 4 | `"Total: " + 10` = `"Total: 10"` → `+ 5` cola | `Total: 105` |
| 5 | `char` + `int` é **conta**: `'A'` vale 65 na tabela de caracteres | `66` |

**Regra:** da esquerda para a direita; antes do primeiro texto, soma; depois dele, cola. Quer somar no meio de um texto? Ponha a conta entre parênteses.

### Sua vez
O que imprime `System.out.println(10 + 5 + " total");`?

> [!TIP]
> **Resposta: `15 total`.** O primeiro `+` é entre dois números (soma 15). Só no segundo `+` aparece texto, e aí cola.

---

## Passo 7: Ler do teclado com `Scanner` (e a armadilha do `nextLine`)

**A ideia:** o `Scanner` lê o que o usuário digita. Analogia: o teclado é uma **esteira**. Cada coisa digitada vai para a esteira, **incluindo o Enter**. Cada método pega um pedaço da esteira:

* `nextInt()` pega **só o número** e **deixa o Enter** na esteira.
* `nextLine()` pega **tudo até o Enter**, e consome o Enter.

```java
1   import java.util.Scanner;
2
3   public class Cadastro {
4       public static void main(String[] args) {
5           Scanner leitor = new Scanner(System.in);
6           System.out.print("Idade: ");
7           int idade = leitor.nextInt();
8           System.out.print("Nome: ");
9           String nome = leitor.nextLine();
10          System.out.println(nome + " tem " + idade);
11      }
12  }
```

Desmontando a linha 5, a mais verbosa:

| Pedaço | O que significa |
| :--- | :--- |
| `Scanner` | o **tipo** da caixa (uma caixa que guarda um leitor) |
| `leitor` | o nome da caixa (você escolhe) |
| `=` | guarde aqui... |
| `new Scanner(...)` | ...um leitor **novo**, criado agora |
| `System.in` | ligado à **entrada** do sistema, o teclado (`out` é a tela, `in` é o teclado) |

E a linha 1, `import java.util.Scanner;`, avisa onde o Java acha a classe `Scanner` (no "armário" `java.util`). Sem ela, **não compila**.

O dedo com o usuário digitando `20` e Enter, depois `Ana` e Enter:

| Linha | Esteira antes | O que é pego | Variável |
| :--- | :--- | :--- | :--- |
| 7 | `20⏎` | `nextInt` pega só o `20` | `idade` = 20 |
| 9 | `⏎` (sobrou!) | `nextLine` vê o Enter e acha que a linha acabou: pega `""` | `nome` = `""` (vazio!) |
| 10 | `Ana⏎` nunca é lido | | imprime `" tem 20"` |

**Conserto:** depois de um `nextInt()` (ou `nextDouble()`), antes de um `nextLine()`, ponha um `leitor.nextLine();` **sozinho**, só para jogar fora o Enter que sobrou.

**Regra:** `print` não pula linha, `println` pula. `nextInt` deixa o Enter para trás; um `nextLine()` extra limpa a esteira.

### Sua vez
Usando o conserto, reescreva as linhas 7 a 9.

> [!TIP]
> **Resposta:**
> ```java
> int idade = leitor.nextInt();
> leitor.nextLine();                // joga fora o Enter
> System.out.print("Nome: ");
> String nome = leitor.nextLine();
> ```

---

## Passo 8: Comparação e lógica (`&&`, `||`, `!`)

**A ideia:** comparações (`>`, `<`, `>=`, `<=`, `==`, `!=`) sempre dão `true` ou `false`. Para juntar comparações:

| Operador | Lê-se | É `true` quando |
| :--- | :--- | :--- |
| `&&` | E | **as duas** são verdadeiras |
| `\|\|` | OU | **pelo menos uma** é verdadeira |
| `!` | NÃO | inverte: `!true` é `false` |

Detalhe que cai em prova: o **curto-circuito**. Analogia: o porteiro com uma lista de duas exigências. No `&&`, se a primeira já falhou, ele nem confere a segunda. No `||`, se a primeira já passou, ele nem confere a segunda.

```java
1   int z = 0;
2   if (z != 0 && 10 / z > 1) {
3       System.out.println("entrou");
4   } else {
5       System.out.println("não entrou");
6   }
```

| Linha | O que acontece |
| :--- | :--- |
| 2 | `z != 0` é **false**. No `&&`, a resposta já é `false`: **`10 / z` nem é calculado** (que daria erro) |
| 5 | imprime `não entrou` |

**Regra:** `&&` para no primeiro `false`; `||` para no primeiro `true`. Por isso a "proteção" (como `z != 0`) vem **à esquerda**.

### Sua vez
```java
1   int cont = 0;
2   boolean r = (cont < 5) || (++cont > 0);
3   System.out.println(r + " " + cont);
```

> [!TIP]
> **Resposta: `true 0`.** `cont < 5` já é `true`. No `||`, isso basta: o lado direito **não roda**, então o `++cont` nunca acontece e `cont` continua 0.

---

## Passo 9: Comparando textos (`==` contra `equals`)

**A ideia:** `String` não é uma caixa com o texto dentro. É uma caixa com o **endereço** de onde o texto mora. O `==` compara **endereços**; o `.equals()` compara **o conteúdo**. Analogia: duas pessoas com o mesmo livro. `==` pergunta "é o **mesmo exemplar**?". `equals` pergunta "é o **mesmo texto**?".

```java
1   String s1 = "admin";
2   String s2 = "admin";
3   String s3 = new String("admin");
4   System.out.println(s1 == s2);
5   System.out.println(s1 == s3);
6   System.out.println(s1.equals(s3));
```

| Linha | O que acontece | Saída |
| :--- | :--- | :--- |
| 1 e 2 | textos escritos direto no código (literais) são **reaproveitados**: `s1` e `s2` apontam para o mesmo exemplar | |
| 3 | `new` cria **um exemplar novo**, em outro endereço | |
| 4 | mesmo exemplar | `true` |
| 5 | exemplares diferentes | `false` |
| 6 | mesmo conteúdo | `true` |

A linha 4 é a que engana: dá `true` e faz parecer que `==` funciona. Mas um texto **lido do teclado** com `Scanner` é um exemplar novo, e aí `==` dá `false` mesmo com o conteúdo igual. É exatamente onde o bug aparece num sistema real.

**Regra:** texto se compara **sempre** com `.equals()`. Se a variável puder ser `null`, ponha o literal na frente: `"admin".equals(login)` não quebra; `login.equals("admin")` com `login` nulo dá `NullPointerException` (erro em execução: `null` quer dizer "caixa sem endereço nenhum", e não dá para pedir nada a quem não existe). Para ignorar maiúsculas: `equalsIgnoreCase`.

### Sua vez
`String lido = leitor.nextLine();` e o usuário digitou `admin`. Quanto vale `lido == "admin"`? E `lido.equals("admin")`?

> [!TIP]
> **Resposta: `false` e `true`.** O texto lido é um exemplar novo, criado na hora da leitura. Endereços diferentes, conteúdo igual.

---

## Passo 10: `if`, `else if`, `else` (só o primeiro verdadeiro entra)

**A ideia:** o dedo testa as condições **de cima para baixo** e entra **só na primeira verdadeira**. As outras são puladas, mesmo que também sejam verdadeiras. Analogia: uma fila de portas; você entra na primeira que abrir e vai embora.

```java
1   int nota = 75;
2   if (nota >= 50) {
3       System.out.println("C");
4   } else if (nota >= 70) {
5       System.out.println("B");
6   } else {
7       System.out.println("R");
8   }
```

| Linha | Teste | Resultado |
| :--- | :--- | :--- |
| 2 | `75 >= 50`? **sim** | entra, imprime `C` |
| 4 | **nem é testada**: uma porta já abriu | pulada |
| 6 | pulada | |

Imprime `C`, mesmo 75 sendo `>= 70`. O certo é **testar do mais exigente para o menos exigente** (`>= 70` antes de `>= 50`).

E a pegadinha das chaves: sem `{ }`, o `if` manda **só na próxima instrução**. O recuo (a indentação) não significa nada para o Java.

**Regra:** só a primeira condição verdadeira roda. Sem chaves, o `if` só controla uma linha. Na condição só cabe `boolean`: `if (1)` ou `if (nome)` **não compilam**.

### Sua vez
```java
1   int idade = 15;
2   if (idade >= 18)
3       System.out.println("maior");
4       System.out.println("pode votar?");
```

> [!TIP]
> **Resposta: imprime só `pode votar?`.** Sem chaves, o `if` controla apenas a linha 3, que é pulada. A linha 4 está recuada, mas para o Java ela está **fora** do `if` e roda sempre.

---

## Passo 11: `switch` (e o efeito cascata sem `break`)

**A ideia:** o `switch` pula direto para o `case` igual ao valor. Mas, ao entrar, ele **continua descendo** pelos `case` seguintes até achar um `break` (ou o fim). Analogia: um tobogã com várias entradas; você entra pela sua e escorrega até a próxima barreira (`break`).

```java
1   int op = 2;
2   switch (op) {
3       case 1: System.out.println("um");
4       case 2: System.out.println("dois");
5       case 3: System.out.println("tres");
6               break;
7       case 4: System.out.println("quatro");
8       default: System.out.println("outro");
9   }
```

| Linha | O que acontece |
| :--- | :--- |
| 2 | `op` vale 2: pula direto para o `case 2` |
| 4 | imprime `dois` |
| 5 | sem `break` antes: **cai** no `case 3`, imprime `tres` |
| 6 | `break`: sai do `switch` |

Saída: `dois` e `tres`. O `default` é o "nenhum dos anteriores".

**Regra:** o `switch` entra no `case` certo e desce até o primeiro `break`. Funciona com `int`, `char` e `String`; **não** funciona com `double` nem `boolean`. (O Java mais novo tem uma forma com seta, `case 1 -> ...`, que não cai para o próximo; a forma clássica, com `break`, é a que mais aparece em prova.)

### Sua vez
Mesmo código, com `op = 4`. O que imprime?

> [!TIP]
> **Resposta: `quatro` e `outro`.** Entra no `case 4`, não tem `break`, e cai no `default`.

---

## Passo 12: `while` e `do-while`

**A ideia:** o `while` é um `if` que se repete: testa, roda o bloco, volta e testa de novo, até a condição dar `false`. O `do-while` **roda primeiro e testa depois**, então roda **pelo menos uma vez**.

```java
1   int i = 1;
2   int soma = 0;
3   while (i <= 4) {
4       soma += i;
5       i++;
6   }
7   System.out.println(soma + " " + i);
```

| Volta | Teste `i <= 4` | `soma` depois | `i` depois |
| :--- | :--- | :--- | :--- |
| início | | 0 | 1 |
| 1ª | 1 <= 4 sim | 1 | 2 |
| 2ª | 2 <= 4 sim | 3 | 3 |
| 3ª | 3 <= 4 sim | 6 | 4 |
| 4ª | 4 <= 4 sim | 10 | 5 |
| fim | 5 <= 4 **não**: sai | 10 | 5 |

Saída: `10 5`. Repare: o `i` termina em **5**, não em 4. Ele precisa passar do limite para o teste falhar.

**Regra:** `while` testa antes (pode rodar zero vezes); `do-while` testa depois (roda pelo menos uma). Esqueceu de mudar a variável do teste (o `i++`)? Laço infinito.

### Sua vez
```java
1   int dw = 10;
2   do {
3       System.out.println("roda " + dw);
4       dw++;
5   } while (dw < 5);
```

> [!TIP]
> **Resposta: imprime `roda 10` uma vez.** O `do` executa antes de testar. Depois testa `11 < 5`, que é falso, e sai. Com `while (dw < 5) { ... }` no lugar, não imprimiria nada.

---

## Passo 13: `for` (o `while` organizado)

**A ideia:** o `for` junta as três partes de um laço numa linha só: `for (começo; condição; passo)`. Desmontando:

| Pedaço | Quando roda | Exemplo |
| :--- | :--- | :--- |
| começo | **uma vez**, antes de tudo | `int i = 1` |
| condição | **antes** de cada volta; se `false`, sai | `i <= 5` |
| passo | **no fim** de cada volta | `i += 2` |

```java
1   int s = 0;
2   for (int i = 1; i <= 5; i += 2) {
3       s += i;
4   }
5   System.out.println(s);
```

| Volta | `i` | Teste `i <= 5` | `s` depois |
| :--- | :--- | :--- | :--- |
| 1ª | 1 | sim | 1 |
| 2ª | 3 | sim | 4 |
| 3ª | 5 | sim | 9 |
| fim | 7 | **não**: sai | 9 |

Saída: `9`.

**Regra:** `for (int i = 0; i < N; i++)` roda **exatamente N vezes** (de 0 a N-1). Trocar `<` por `<=` roda **N+1** vezes. Esse "um a mais" é o erro mais comum em laço.

### Sua vez
Quantas vezes roda `for (int i = 0; i <= 10; i++)`? E o que imprime `for (int i = 3; i > 0; i--) System.out.print(i + " ");`?

> [!TIP]
> **Resposta: 11 vezes** (de 0 a 10, contando os dois). O segundo imprime `3 2 1 `: começa em 3, desce de um em um, e para quando `i` vira 0 (`0 > 0` é falso).

---

## Passo 14: Vetores (arrays)

**A ideia:** um vetor é uma **fileira de caixas do mesmo tipo**, numeradas **a partir do 0**. Analogia: um prédio cujo primeiro andar é o térreo (0). Um vetor de 3 posições tem os andares 0, 1 e 2; **o andar 3 não existe**.

```java
1   int[] v = {4, 8, 15};
2   System.out.println(v.length);
3   System.out.println(v[0]);
4   System.out.println(v[v.length - 1]);
5   int total = 0;
6   for (int num : v) {
7       total += num;
8   }
9   System.out.println(total);
10  System.out.println(v[3]);
```

| Linha | O que acontece | Saída |
| :--- | :--- | :--- |
| 1 | cria a fileira: `v[0]`=4, `v[1]`=8, `v[2]`=15 | |
| 2 | `length` é o **tamanho** (sem parênteses) | `3` |
| 3 | primeira posição | `4` |
| 4 | última posição é sempre `length - 1` | `15` |
| 6 a 8 | o **for-each** (`for (int num : v)`, "para cada `num` em `v`") passa por todas | |
| 9 | 4 + 8 + 15 | `27` |
| 10 | a posição 3 não existe: **erro em execução** `ArrayIndexOutOfBoundsException` | (o programa para) |

Desmontando a linha 1: `int[]` (tipo "vetor de int") `v` (nome) `=` `{4, 8, 15}` (os valores). Outra forma é `int[] v = new int[3];`, que cria 3 caixas **já preenchidas com o valor padrão**: 0 para números, `false` para `boolean` e `null` para `String`.

**Regra:** posições vão de **0 a length - 1**. O tamanho é fixo depois de criado. Use o for-each para **ler** todos; use o `for` com índice quando precisar da posição ou de **alterar**.

### Sua vez
`String[] nomes = new String[2];` O que imprime `System.out.println(nomes[0]);`?

> [!TIP]
> **Resposta: `null`.** O vetor de `String` criado com `new` começa com todas as caixas vazias (`null`). Não dá erro ao **imprimir**, mas dá `NullPointerException` se você chamar um método, como `nomes[0].length()`.

---

## Passo 15: `break` e `continue`

**A ideia:** dentro de um laço, `break` **sai do laço** de vez; `continue` **pula o resto desta volta** e vai para a próxima. Analogia: numa fila de músicas, `continue` é "pular esta faixa" e `break` é "desligar o som".

```java
1   for (int i = 1; i <= 6; i++) {
2       if (i == 3) continue;
3       if (i == 5) break;
4       System.out.print(i + " ");
5   }
```

| `i` | Linha 2 | Linha 3 | Imprime? |
| :--- | :--- | :--- | :--- |
| 1 | não | não | `1` |
| 2 | não | não | `2` |
| 3 | **continue**: pula para a próxima volta | | não |
| 4 | não | não | `4` |
| 5 | não | **break**: sai do laço | não |
| 6 | o laço já acabou | | |

Saída: `1 2 4 `

**Regra:** `continue` pula **o resto da volta** (no `for`, o passo `i++` ainda acontece). `break` encerra o laço inteiro.

### Sua vez
```java
1   for (int i = 1; i <= 10; i++) {
2       if (i % 2 == 0) continue;
3       System.out.print(i + " ");
4       if (i >= 5) break;
5   }
```

> [!TIP]
> **Resposta: `1 3 5 `.** Os pares são pulados pelo `continue`. Os ímpares imprimem. Quando `i` = 5, imprime **e depois** a linha 4 faz o `break`.

---

## Passo 16: Escopo (onde a variável existe)

**A ideia:** uma variável só existe **dentro das chaves onde nasceu** e nas chaves de dentro delas. Fechou a chave, a caixa é jogada fora. Analogia: o que você declara dentro de um cômodo fica naquele cômodo.

```java
1   int a = 1;
2   if (a > 0) {
3       int b = 2;
4       System.out.println(a + b);   // ok: a e b existem aqui
5   }
6   System.out.println(b);           // NÃO COMPILA
7   for (int i = 0; i < 3; i++) { }
8   System.out.println(i);           // NÃO COMPILA
```

| Linha | Por quê |
| :--- | :--- |
| 4 | `a` nasceu fora (vale aqui dentro) e `b` nasceu neste bloco |
| 6 | `b` morreu na linha 5: *cannot find symbol* |
| 8 | o `i` declarado no `for` só existe dentro do `for` |

**Regra:** a variável vive do ponto onde foi declarada até a `}` que fecha o seu bloco. Precisa do valor depois? Declare **antes** do bloco.

### Sua vez
Como mudar o código para a linha 6 compilar e imprimir 2?

> [!TIP]
> **Resposta:** declarar `int b = 0;` **antes** do `if` (linha 1,5) e, dentro do `if`, só atribuir `b = 2;` (sem `int`). Com `int b` de novo dentro do bloco, **não compila**: seria declarar a mesma variável duas vezes.

---

## Passo 17: Métodos (pedir para alguém fazer)

**A ideia:** um método é um **pedaço de código com nome**, que você chama quando quer. Analogia: pedir um café no balcão. Você entrega o pedido (os **parâmetros**), o atendente faz o trabalho, e devolve o café (o **retorno**). Quando o `return` acontece, o método acaba ali.

Desmontando a assinatura:

```
public   static   int      quadrado  (int n)
acesso   sem obj  devolve  nome       recebe
```

```java
1   static int quadrado(int n) {
2       System.out.println("calculando");
3       return n * n;
4   }
5
6   public static void main(String[] args) {
7       int m = quadrado(3) + quadrado(2);
8       System.out.println(m);
9   }
```

| Passo | Onde o dedo está | O que acontece |
| :--- | :--- | :--- |
| 1 | linha 7 | precisa de `quadrado(3)`: **o dedo pula** para a linha 1 com `n` = 3 |
| 2 | linhas 2 e 3 | imprime `calculando`, devolve 9. **O dedo volta** para a linha 7 |
| 3 | linha 7 | precisa de `quadrado(2)`: pula de novo, `n` = 2 |
| 4 | linhas 2 e 3 | imprime `calculando`, devolve 4, volta |
| 5 | linha 7 | `m` = 9 + 4 = 13 |
| 6 | linha 8 | imprime `13` |

**Regras:**
* Tipo de retorno `void` = não devolve nada (não pode ter `return valor;`). Qualquer outro tipo = **todo caminho** precisa terminar em `return` de um valor desse tipo, senão não compila.
* Por enquanto todo método leva `static`, porque é chamado de dentro do `main`, que é `static`. No Módulo 2 você vai ver métodos sem `static`, que pertencem a um objeto.

### Sua vez
Escreva um método `ehPar` que recebe um `int` e devolve `true` se ele for par.

> [!TIP]
> **Resposta:**
> ```java
> static boolean ehPar(int n) {
>     return n % 2 == 0;
> }
> ```
> `n % 2 == 0` já é um `boolean`: dá para devolver direto, sem `if`.

---

## Passo 18: Passagem por valor (o método recebe uma cópia)

**A ideia:** quando você chama um método, o Java **copia o valor** do argumento para o parâmetro. O método trabalha na **cópia**. Analogia: você manda uma **fotocópia** do documento; o atendente pode rabiscar a cópia à vontade, o seu original não muda.

```java
1   static void zera(int n) {
2       n = 0;
3   }
4
5   public static void main(String[] args) {
6       int x = 7;
7       zera(x);
8       System.out.println(x);
9   }
```

| Linha | O que acontece | `x` (no main) | `n` (no método) |
| :--- | :--- | :--- | :--- |
| 6 | | 7 | |
| 7 | o valor 7 é **copiado** para `n` | 7 | 7 |
| 2 | zera a **cópia** | 7 | 0 |
| 3 | o método acaba e `n` some | 7 | |
| 8 | imprime | **7** | |

**E os vetores?** Uma variável de vetor guarda o **endereço** da fileira (como a `String` do Passo 9). O que é copiado é o endereço. Então, se o método fizer `v[0] = 0;`, ele mexe **na mesma fileira** do `main`, e a mudança aparece lá fora. Isso volta com força no Módulo 2, com objetos.

**Regra:** o Java **sempre** passa uma cópia do valor. Para `int`, `double` etc., a cópia é do número: o original não muda. Para vetores e objetos, a cópia é do endereço: mexer no conteúdo muda o original. Para mudar um `int` lá fora, o método precisa **devolver** o novo valor (`x = dobra(x);`).

### Sua vez
```java
static int dobra(int n) { n = n * 2; return n; }
...
int val = 5;
int res = dobra(val);
System.out.println(val + " " + res);
```

> [!TIP]
> **Resposta: `5 10`.** O método dobrou a **cópia** e devolveu 10 para `res`. O `val` original continua 5.

---

## Passo 19: Sobrecarga (mesmo nome, parâmetros diferentes)

**A ideia:** pode haver vários métodos com o **mesmo nome**, desde que os **parâmetros sejam diferentes** (em quantidade, tipo ou ordem). Quem escolhe qual chamar é o **compilador**, olhando o tipo do que você passou. Analogia: um balcão "Atendimento" com várias filas; você vai para a fila que combina com o seu documento.

```java
1   static void mostra(int x)    { System.out.println("int " + x); }
2   static void mostra(double x) { System.out.println("double " + x); }
3
4   mostra(5);
5   mostra(5.0);
6   mostra(5 / 2);
7   mostra(5 / 2.0);
```

| Linha | Tipo do argumento | Qual roda | Saída |
| :--- | :--- | :--- | :--- |
| 4 | `int` | o de `int` | `int 5` |
| 5 | `double` | o de `double` | `double 5.0` |
| 6 | `5 / 2` é `int / int`, dá o `int` 2 (Passo 4!) | o de `int` | `int 2` |
| 7 | `int / double` dá `double` | o de `double` | `double 2.5` |

Se **só existisse** o `mostra(double x)`, a chamada `mostra(5)` ainda funcionaria: o `int` sobe para `double` sozinho (Passo 4) e imprime `double 5.0`.

**Regra:** o que diferencia é a lista de parâmetros. **Mudar só o tipo de retorno não é sobrecarga**: `int calc(int a)` e `double calc(int a)` juntos **não compilam**. O compilador escolhe pelo tipo exato; se não houver, aceita converter para um tipo "maior".

### Sua vez
Com os dois métodos acima, o que imprime `mostra('A');`?

> [!TIP]
> **Resposta: `int 65`.** Não existe `mostra(char)`. O compilador converte o `char` para o tipo maior mais próximo, que é `int`, e `'A'` vale 65.

---

## Colinha: os moldes que se repetem

Quase toda a verbosidade do Java está nestes moldes. Decore a forma e só troque as partes em *itálico*.

```java
import java.util.Scanner;                          // no topo, se usar Scanner

public class NomeDoArquivo {                       // igual ao nome do arquivo

    static TIPO nomeDoMetodo(TIPO param) {         // método que devolve algo
        return VALOR;
    }

    public static void main(String[] args) {       // sempre igual
        Scanner leitor = new Scanner(System.in);   // sempre igual
        int n = leitor.nextInt();
        leitor.nextLine();                         // limpa o Enter
        String texto = leitor.nextLine();

        for (int i = 0; i < n; i++) { }            // N vezes
        for (TIPO item : vetor) { }                // percorre tudo
        while (CONDICAO) { }
        if (CONDICAO) { } else if (CONDICAO) { } else { }
    }
}
```

## Resumo: as regras do módulo

| # | Regra |
| :--- | :--- |
| 1 | Não compila = nenhuma linha roda |
| 2 | Classe `public` com o nome do arquivo; `public static void main(String[] args)` |
| 3 | `=` copia o valor |
| 4 | `int / int` corta; `(double)` antes da conta; `(int)` corta |
| 5 | `x++` usa e depois soma; `++x` soma e depois usa |
| 6 | `+` soma até aparecer texto; depois cola |
| 7 | `nextInt` deixa o Enter; um `nextLine()` extra limpa |
| 8 | `&&` para no primeiro `false`; `\|\|` no primeiro `true` |
| 9 | Texto se compara com `.equals()` |
| 10 | Só o primeiro `if` verdadeiro entra; sem chaves, só uma linha |
| 11 | `switch` desce até o `break` |
| 12 | `while` pode rodar zero vezes; `do-while` roda pelo menos uma |
| 13 | `i < N` roda N vezes; `<=` roda N+1 |
| 14 | Vetor de 0 a `length - 1` |
| 15 | `continue` pula a volta; `break` sai |
| 16 | A variável morre na `}` do seu bloco |
| 17 | `void` não devolve; o resto precisa de `return` em todo caminho |
| 18 | Sempre passa cópia do valor |
| 19 | Sobrecarga é pelos parâmetros, nunca só pelo retorno |
