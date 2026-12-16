# Lista de Exercícios: Módulo 8 - Exceções, Threads e a 4ª Lista (27 Questões)

Aqui estão **todos os exercícios que o professor passou** depois da primeira prova (slides de Exceções, Exercícios de exceções, slides de Threads e a 4ª Lista), reorganizados por assunto, mais alguns extras no mesmo formato. Os exercícios do professor são a melhor pista do que ele valoriza: o `Cliente` com `IllegalArgumentException` apareceu **três vezes** (slides, lista de exercícios e, como `Produto`, na 4ª lista).

Crie seus arquivos na pasta `modulo8/respostas/` com o nome `ExercicioXX.java`.

> [!IMPORTANT]
> Se a prova for **no papel**, não vai ter IDE para completar `import`, fechar chave ou avisar que faltou `try/catch`. Faça as questões marcadas com ⭐ **à mão primeiro**, e só depois digite para conferir se compila. O compilador vai apontar exatamente os erros que o professor descontaria.

> [!TIP]
> As questões 6 a 9 e 13 já estão guiadas no [Exercicio1.java](../modulo8/Exercicio1.java), e as 15 e 16 no [Exercicio2.java](../modulo8/Exercicio2.java). Se já fez lá, pule.

---

## Grupo A: Conceitos (1 a 5)

Responda por escrito, em três ou quatro linhas cada. Pergunta aberta assim pode cair.

1. O que é uma exceção? Diferencie **erro de programação**, **erro de execução (ambiente)** e **erro de sistema**, com um exemplo de cada, e diga qual deles deve ser tratado com exceção.
2. Diferencie exceções **checadas** e **não checadas**. Qual é a classe que separa as duas na hierarquia? Dê dois exemplos de cada.
3. Explique a diferença entre `throw` e `throws`.
4. Um método pode lançar exceções checadas ou não checadas. Em que situação cada uma é a mais indicada? (É a pergunta do slide 30.)
5. Quais são as duas maneiras de criar uma thread em Java? Qual você escolheria se a sua classe já herdasse de outra, e por quê?

---

## Grupo B: Exceções (6 a 14)

6. ⭐ **Cliente** (slides e lista de exercícios): classe com código, nome e CPF, encapsulada, com construtor, lançando `IllegalArgumentException` se os parâmetros forem inválidos (código `<= 0`, nome ou CPF nulos ou vazios). O construtor deve **reaproveitar** a validação dos setters.
7. ⭐ **Exceções da pilha:** crie `PilhaCheiaException` e `PilhaVaziaException`, as duas **checadas**, cada uma com os dois construtores que o professor ensina.
8. ⭐ **Pilha:** classe com um vetor de `Object` e um construtor que recebe a capacidade (`IllegalArgumentException` se for `<= 0`). Métodos:
    *   `public void acrescenta(Object o) throws PilhaCheiaException`
    *   `public Object retira() throws PilhaVaziaException`
    *   `public boolean estaVazia()`
    *   `public String elementos()`: os elementos separados por vírgula.
9. **Teste da pilha:** um `main` que cria uma pilha de 10, verifica se está vazia, insere 3 objetos, verifica de novo, imprime o conteúdo, remove dois e imprime de novo. Depois, provoque de propósito uma `PilhaVaziaException` e uma `PilhaCheiaException` e trate cada uma num `catch` próprio, imprimindo a mensagem.
10. ⭐ **Divisão segura** (slides 28 e 29): crie `DivisaoPorZeroException` e um método `static int divisaoInteira(int numerador, int denominador) throws DivisaoPorZeroException`. No `main`, leia dois números com `Scanner` e mostre o resultado ou a mensagem de erro.
    *   *Pense:* o `Scanner.nextInt()` lança `InputMismatchException` se o usuário digitar uma letra. Ela é checada ou não? Trate-a num segundo `catch`. Em que ordem os dois `catch` devem ficar?
11. **Conta bancária:** classe `Conta` com titular e saldo. O método `depositar(double valor)` lança `IllegalArgumentException` se o valor for `<= 0`. O método `sacar(double valor)` lança uma exceção **checada** criada por você, `SaldoInsuficienteException`, quando o valor passa do saldo.
    *   *Pense:* por que o depósito negativo é não checada e o saldo insuficiente é checada? (Teoria, Passo 5.)
12. **O que imprime (escreva antes de rodar):** um método `testa(int n)` com `try`, `catch` e `finally`, em que o `try` faz `return 10 / n` e o `finally` imprime "finally". Chame `testa(2)` e `testa(0)` (com o `catch` de `ArithmeticException` devolvendo -1). Escreva a saída esperada no papel, depois rode.
13. ⭐ **Produto** (4ª lista, questão 6): código, nome e preço, encapsulada, com construtor, lançando `IllegalArgumentException` se os parâmetros forem inválidos **tanto no construtor quanto nos setters**.
14. **Sobrescrita com throws:** crie `class Leitor { void ler() throws IOException }` e escreva quatro subclasses: uma que declara `IOException`, uma que não declara nada, uma que declara `FileNotFoundException` e uma que declara `Exception`. Compile e explique, em comentário, por que a última não compila.

---

## Grupo C: Threads (15 a 19)

15. ⭐ **Downloads** (slides 11 a 13): simule o download de três arquivos, cada um numa thread (use `Runnable`). Cada thread imprime o progresso de 0% a 100% em passos de 10%, esperando entre 100 e 500 ms a cada passo (`Random`), e no fim avisa que terminou. O `main` espera todas terminarem e imprime "Todos os downloads foram concluídos!".
16. ⭐ **Corrida dos Dragões** (slides 14 a 16): três dragões (threads, use `extends Thread`) correm 500 metros, avançando 50 por passo e levando de 100 a 800 ms por passo. Ao terminar, cada um imprime que cruzou a linha e entra num pódio compartilhado (protegido com `synchronized`). O `main` espera todos com `join()` e imprime o pódio.
17. **Divisíveis** (slides 9 e 10): uma classe de thread que recebe nome, valor inicial e valor final, e imprime os números divisíveis **por 3 e por 5** no intervalo. Crie três threads com os intervalos 100 a 300, 301 a 500 e 501 a 700.
    *   *Pense:* divisível por 3 **e** por 5 é o mesmo que divisível por qual número? Por quê?
18. **start contra run:** pegue o exercício 17 e troque os `start()` por `run()`. Rode as duas versões várias vezes e explique por escrito a diferença na saída.
19. **Contador compartilhado:** duas threads incrementam o mesmo contador 100 mil vezes cada. Rode sem `synchronized` e com `synchronized`, e explique por que o resultado sem proteção quase nunca dá 200000.

---

## Grupo D: A 4ª Lista, EletricShop (20 a 24)

20. ⭐ **Mercadoria:** classe **abstrata** com código, nome, preço e desconto (encapsulados), construtor, getters e setters, e o método abstrato `public abstract double precoAVista();`.
21. ⭐ **Celular:** herda de `Mercadoria`, sem atributos novos. Preço à vista: `getPreco() - getPreco() * getDesconto() / 100`.
    *   *Pense:* por que a fórmula usa `getPreco()` e não `preco` direto?
22. **Computador:** herda de `Mercadoria`, com o atributo `configuracao` e desconto **fixo** de 10%. Preço à vista: `preco - 0.1 * preco`.
    *   *Pense:* se o desconto é fixo, o construtor do `Computador` deve receber o desconto como parâmetro? O que ele passa para o `super(...)`?
23. ⭐ **Carrinho:** código do cliente, nome e um `ArrayList<Mercadoria>`. Métodos `procurar(int codigo)` (devolve `null` se não achar), `cadastrar(Mercadoria m)` (erro se nula), `remover(Mercadoria m)` (erro se nula ou não encontrada) e `conteudo()` (lista código, nome e preço de cada item, e no fim o total de itens e o valor total).
    *   *Pense:* no total, você soma `getPreco()` ou `precoAVista()`? O enunciado não diz; escolha e justifique. E que tal trocar as "mensagens de erro" por `IllegalArgumentException`, agora que você sabe usar?
24. **TelaCarrinho:** um menu com `Scanner` (inserir, remover, listar, sair). Ao inserir, pergunta se é computador ou celular e pede os dados de acordo. Use `try/catch` para que um preço digitado errado (letra no lugar de número, ou preço negativo, se a sua `Mercadoria` validar o preço) **não derrube o programa**: mostre a mensagem e volte ao menu.

---

## Grupo E: Discursivas no molde da prova passada (25 a 27)

A questão 01 da prova do período passado (a classe `Livro`, resolvida no [Passo a passo, Passo 12](../modulo8/passo_a_passo.md)) valia 2,2 pontos, a maior da prova. Estas três seguem **o mesmo molde**. Faça **à mão**, sem olhar a solução do `Livro`, e só depois digite para conferir.

O molde: pacote pela regra da URL, `extends` da classe base, atributos `private`, dois construtores (o menor chama o maior com `this(...)`), setters que validam com `IllegalArgumentException`, getters e `@Override toString`.

25. ⭐ **Revista:** sistema SmartBook, site `www.bookcenter.com`. A classe `Revista` herda de `class Publicacao { }` e guarda **título** e **número da edição**. Um construtor recebe só o título (edição igual a **1**); outro recebe título e edição. Título nulo ou vazio é inválido; edição menor que 1 é inválida.
26. ⭐ **Aluno:** sistema Matrícula, site `www.cesar.school`. A classe `Aluno` herda de `class Pessoa { }` e guarda **nome**, **matrícula** (`String`) e **nota** (`double`). Um construtor recebe nome e matrícula (nota igual a **ZERO**); outro recebe os três. Nome e matrícula não podem ser nulos nem vazios; a nota vai de 0 a 10.
    *   *Pense:* o domínio aqui não tem `www.` nem `.com`. Como fica o pacote? (Resposta: `school.cesar.matricula`.)
27. **Filme:** sistema StreamFlix, site `www.streamflix.com.br`. A classe `Filme` herda de `class Midia { }` e guarda **título**, **duração em minutos** e **classificação indicativa** (`int`). Um construtor recebe título e duração (classificação **0**, livre); outro recebe os três. Duração precisa ser maior que zero; a classificação só pode ser 0, 10, 12, 14, 16 ou 18.
    *   *Pense:* qual a forma mais limpa de validar uma lista de valores permitidos? Um `if` com seis comparações, ou um `switch`?
