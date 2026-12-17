# Módulo 6: Spring Boot, um passo de cada vez

Até aqui, todo programa rodava no terminal e acabava quando chegava ao fim do `main`. Agora o objetivo é outro: **um programa que fica no ar, guarda dados num banco e responde a pedidos pela internet**. É assim que funciona o "back-end" de um site ou de um aplicativo. A ferramenta mais usada para isso em Java é o **Spring Boot**.

O formato é o mesmo: **uma ideia**, **código**, **o dedo**, **a regra** e **sua vez** (tente antes de abrir).

> [!NOTE]
> Este módulo vem com um **projeto pronto e funcionando** na pasta [projeto-spring/](./projeto-spring/), com o passo a passo para rodar no [README](./projeto-spring/README.md). Os códigos e as respostas deste texto são **os do projeto**, conferidos com ele rodando. Para a prova de POO, o que mais importa é **reconhecer as peças** (Passos 5 a 11 e 14).

---

## Passo 1: O que muda (pedido e resposta)

**A ideia:** um back-end é um **restaurante**. O cliente (o navegador, o aplicativo) faz um **pedido** pela internet; o servidor prepara e devolve uma **resposta**. O servidor fica **ligado o tempo todo**, esperando pedidos.

Um pedido tem um **verbo** (o que fazer) e um **endereço** (a URL):

```
GET http://localhost:8080/api/produtos/1
```

| Pedaço | O que significa |
| :--- | :--- |
| `GET` | o verbo: "**me mostre**" (Passo 12 traz os outros) |
| `localhost` | "este computador" |
| `8080` | a **porta**: a "porta de entrada" onde o servidor está escutando |
| `/api/produtos/1` | o **caminho**: "o produto de número 1" |

E a resposta tem um **código de situação** e um **corpo**, normalmente em **JSON**, um formato de texto com pares `"nome" : valor`:

```
[200]
{
  "id" : 1,
  "nome" : "Mouse Gamer",
  "preco" : 150.0,
  "categoria" : "Periferico",
  "quantidadeEstoque" : 25
}
```

O `200` quer dizer "deu certo". O corpo é **um objeto `Produto`** transformado em texto: cada atributo virou um par.

**Regra:** pedido = verbo + URL. Resposta = código de situação + corpo em JSON.

### Sua vez
No pedido `GET http://localhost:8080/api/produtos/99`, qual parte muda em relação ao exemplo? O que você imagina que volta, se não existir produto 99?

> [!TIP]
> **Resposta:** só o número no fim do caminho. Volta um **erro 404** ("não encontrado"). O projeto devolve exatamente isto (Passo 13 mostra como):
> ```
> [404]
> { "erro" : "Produto não encontrado com o id: 99", "status" : 404, ... }
> ```

---

## Passo 2: Maven (o gerenciador do projeto)

**A ideia:** até aqui você compilava um arquivo com `javac`. Um projeto Spring tem dezenas de classes e usa **bibliotecas de outras pessoas** (o próprio Spring, o banco, o JSON). O **Maven** é o **almoxarife**: você entrega a **lista de compras** (o arquivo `pom.xml`), e ele busca as bibliotecas na internet, compila tudo e monta o programa.

A lista de compras, desmontada:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
```

| Pedaço | O que significa |
| :--- | :--- |
| `<dependency>` | "preciso desta biblioteca" |
| `groupId` | **quem fez** (o site ao contrário, como no pacote do Módulo 7, Passo 1) |
| `artifactId` | **qual biblioteca** |
| `version` (quando aparece) | qual versão |

Todo projeto Maven tem as **mesmas pastas**, então qualquer pessoa se acha nele:

```
projeto-spring/
├── pom.xml                       <- a lista de compras
└── src/
    ├── main/java/...             <- o código
    ├── main/resources/           <- configurações (application.properties)
    └── test/java/...             <- os testes
```

E os comandos principais (o projeto traz o `mvnw.cmd`, que já baixa o Maven sozinho):

| Comando | O que faz |
| :--- | :--- |
| `.\mvnw.cmd compile` | compila |
| `.\mvnw.cmd test` | roda os testes |
| `.\mvnw.cmd package` | gera o programa pronto (`.jar`) |
| `.\mvnw.cmd spring-boot:run` | **liga o servidor** |

**Regra:** `pom.xml` lista as dependências pelas três coordenadas; o Maven baixa, compila e roda.

### Sua vez
Por que o `groupId` do Spring é `org.springframework.boot`?

> [!TIP]
> **Resposta:** é a mesma regra do pacote: o site do projeto (`springframework.org`) ao contrário, mais o subprojeto (`boot`). Garante um nome que não se repete no mundo.

---

## Passo 3: Falar com o banco "na mão" (JDBC)

**A ideia:** antes do Spring, falar com o banco de dados era trabalho manual: abrir a conexão, escrever o SQL, ler o resultado linha por linha. Você quase nunca vai escrever isso, mas é o que roda **por baixo** do Spring, e uma regra daqui é obrigatória: **nunca montar SQL colando texto**.

```java
1   try (Connection conn = DriverManager.getConnection(url, usuario, senha);
2        PreparedStatement stmt = conn.prepareStatement(
3            "SELECT nome, preco FROM produtos WHERE preco > ?")) {
4       stmt.setDouble(1, 100.0);
5       try (ResultSet rs = stmt.executeQuery()) {
6           while (rs.next()) {
7               System.out.println(rs.getString("nome") + " " + rs.getDouble("preco"));
8           }
9       }
10  }
```

| Linha | Peça | Analogia |
| :--- | :--- | :--- |
| 1 | `Connection`: a conexão aberta | a ligação telefônica com o banco |
| 2 e 3 | `PreparedStatement`: o SQL com um **buraco** `?` | um formulário com um campo em branco |
| 4 | preenche o 1º `?` com 100.0 | preencher o campo |
| 5 | `ResultSet`: o resultado | a pilha de fichas que voltou |
| 6 | `rs.next()` passa para a próxima linha; `false` quando acabam | virar a ficha |
| 7 | lê as colunas da linha atual | |

É o mesmo molde da leitura de arquivo (Módulo 4, Passo 14): `while (rs.next())` lê até acabar. E é `try` com recursos (Módulo 4, Passo 11): tudo é fechado sozinho.

**Por que o `?` e nunca colar o texto?** Veja o que acontece se o login digitado for colado no SQL:

```java
String login = "' OR '1'='1";
String sql = "SELECT * FROM usuarios WHERE login = '" + login + "'";
```

O `sql` vira:

```
SELECT * FROM usuarios WHERE login = '' OR '1'='1'
```

`'1'='1'` é sempre verdade: a consulta devolve **todos os usuários**. Isso se chama **SQL Injection**, e é uma das falhas de segurança mais exploradas. Com o `?`, o valor vai **separado** do comando e nunca vira SQL.

**Regras:** `Connection` → `PreparedStatement` com `?` → `ResultSet` com `while (rs.next())`. Nunca cole entrada do usuário no texto do SQL.

### Sua vez
Para um `INSERT`, que não devolve linhas, usa-se `executeUpdate()` em vez de `executeQuery()`. O que você acha que ele devolve?

> [!TIP]
> **Resposta:** um `int` com **quantas linhas foram afetadas**. Num `INSERT` de um produto, devolve 1.

---

## Passo 4: Injeção de dependência (receber pronto em vez de criar)

**A ideia:** esta é a ideia central do Spring. Uma classe que precisa de outra **não faz `new`**: ela **pede no construtor**, e alguém de fora entrega. Analogia: o cozinheiro não planta os tomates. Ele diz "preciso de tomates", e o fornecedor entrega. Se trocar de fornecedor, o cozinheiro nem fica sabendo.

Primeiro, em Java puro, sem Spring:

```java
1   interface Repositorio {
2       List<String> todos();
3   }
4   class RepositorioDoBanco implements Repositorio {
5       public List<String> todos() { return List.of("Mouse", "Teclado", "Monitor"); }
6   }
7   class RepositorioFalso implements Repositorio {
8       public List<String> todos() { return List.of("Teste"); }
9   }
10
11  class Servico {
12      private final Repositorio repo;
13      Servico(Repositorio repo) {          // PEDE no construtor
14          this.repo = repo;
15      }
16      int quantos() { return repo.todos().size(); }
17  }
18
19  System.out.println(new Servico(new RepositorioDoBanco()).quantos());
20  System.out.println(new Servico(new RepositorioFalso()).quantos());
```

| Linha | Quem é entregue | Saída |
| :--- | :--- | :--- |
| 19 | o do banco | `3` |
| 20 | o falso (útil para **testar** sem banco) | `1` |

O `Servico` **não mudou nada** entre as duas linhas. Ele depende da **interface** `Repositorio` (polimorfismo, Módulo 2, Passo 13), não de uma classe específica.

No Spring, **quem entrega é o próprio Spring**: ele cria os objetos (chamados **beans**) e, ao ver um construtor pedindo algo, procura o bean certo e passa. Você nunca escreve `new ProdutoService(...)`. Isso se chama **inversão de controle**: não é o seu código que chama o framework; é o framework que monta e chama o seu código.

**Regra:** dependências entram **pelo construtor**, como interfaces. No Spring, ninguém faz `new` nas classes do sistema: o Spring cria e entrega.

### Sua vez
Por que guardar a dependência num atributo `private final`?

> [!TIP]
> **Resposta:** `final` (Módulo 7, Passo 7) garante que ela recebe valor **uma vez só**, no construtor, e nunca é trocada por engano depois. É o padrão do projeto.

---

## Passo 5: A classe principal e a configuração

**A ideia:** um projeto Spring Boot começa por uma classe com `main` como qualquer outra. A diferença é uma anotação e uma linha que **liga tudo**: o servidor, o banco e todas as suas classes.

```java
1   @SpringBootApplication
2   public class CursoApiApplication {
3       public static void main(String[] args) {
4           SpringApplication.run(CursoApiApplication.class, args);
5       }
6   }
```

| Linha | O que faz |
| :--- | :--- |
| 1 | "isto é uma aplicação Spring Boot": o Spring **procura sozinho** as classes anotadas nos pacotes abaixo deste |
| 4 | liga o servidor na porta 8080 e fica esperando pedidos |

As configurações ficam no arquivo `src/main/resources/application.properties`, no formato `chave=valor`:

```properties
server.port=8080
spring.datasource.url=jdbc:h2:mem:cursodb
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
```

| Chave | O que configura |
| :--- | :--- |
| `server.port` | a porta |
| `spring.datasource.url` | **qual banco**. Aqui, o H2 na memória: os dados somem quando o programa para |
| `spring.jpa.hibernate.ddl-auto` | o que fazer com as tabelas: `create-drop` cria ao ligar e apaga ao desligar; `update` ajusta sem apagar |
| `spring.jpa.show-sql` | mostra no console o SQL que o Spring gera (ótimo para estudar) |

**Regra:** `@SpringBootApplication` + `SpringApplication.run(...)` ligam tudo; o `application.properties` diz porta, banco e comportamento.

### Sua vez
No exemplo do professor, o banco é H2 **em arquivo** (`jdbc:h2:file:...`) com `ddl-auto=update`. Qual a diferença prática para o projeto do curso?

> [!TIP]
> **Resposta:** com H2 em arquivo e `update`, **os dados sobrevivem** quando o programa é desligado. No projeto do curso (memória + `create-drop`), tudo some e é recriado a cada vez que liga.

---

## Passo 6: As camadas (quem faz o quê)

**A ideia:** o código de um back-end é dividido em **camadas**, cada uma com **um** trabalho. Analogia completa do restaurante:

```
   Pedido (HTTP)
        ↓
  [ Controller ]   o garçom: recebe o pedido e entrega a resposta
        ↓
  [  Service   ]   o cozinheiro: as REGRAS do negócio
        ↓
  [ Repository ]   a despensa: guarda e busca no banco
        ↓
  [   Entity   ]   o ingrediente: o objeto que vira uma linha da tabela
        ↓
     Banco de dados
```

O dedo seguindo o pedido `GET /api/produtos/1` no projeto:

| Passo | Camada | O que acontece |
| :--- | :--- | :--- |
| 1 | Controller | `buscarPorId(1)` recebe o pedido e chama o Service |
| 2 | Service | `buscarPorId(1)` pede ao Repository |
| 3 | Repository | `findById(1)` faz o `SELECT` no banco |
| 4 | Entity | a linha do banco vira um objeto `Produto` |
| 5 | Service | achou: devolve o produto (se não achasse, lançaria uma exceção, Passo 10) |
| 6 | Controller | devolve o objeto; o Spring transforma em JSON com código 200 |

**Regra de ouro:** cada camada só conversa com a **de baixo**. O garçom não entra na despensa. Assim, a regra de negócio (Service) não sabe nada de HTTP, e pode ser reaproveitada num aplicativo, num site ou numa tarefa automática.

### Sua vez
Em qual camada fica a regra "não pode existir dois produtos com o mesmo nome"?

> [!TIP]
> **Resposta: no Service.** É uma regra do negócio. O Controller só recebe e entrega; o Repository só guarda e busca. No projeto, ela está no método `criar` do `ProdutoService`.

---

## Passo 7: A Entity (a classe que vira tabela)

**A ideia:** você escreve uma classe Java comum, encapsulada (Módulo 2, Passo 7), e cola **anotações** dizendo como ela vira uma **tabela**. Quem lê as anotações e gera o SQL é o **JPA** (na prática, uma biblioteca chamada Hibernate). Analogia: a classe é a planta; as anotações são as legendas que o pedreiro (o JPA) usa para construir a tabela.

```java
1   @Entity
2   @Table(name = "produtos")
3   public class Produto {
4       @Id
5       @GeneratedValue(strategy = GenerationType.IDENTITY)
6       private Long id;
7
8       @NotBlank(message = "O nome é obrigatório")
9       @Column(nullable = false, length = 100)
10      private String nome;
11
12      @Column(name = "quantidade_estoque")
13      private Integer quantidadeEstoque = 0;
14
15      public Produto() { }                 // obrigatório para o JPA
16      // ... outros atributos, construtor completo, getters e setters
17  }
```

| Anotação | O que diz |
| :--- | :--- |
| `@Entity` | "esta classe é uma tabela" |
| `@Table(name = "produtos")` | o nome da tabela (sem ela, seria `produto`) |
| `@Id` | este atributo é a **chave primária** (o número que identifica cada linha) |
| `@GeneratedValue(IDENTITY)` | o **banco** gera o número sozinho (1, 2, 3...) |
| `@Column(nullable = false, length = 100)` | a coluna não aceita vazio e tem até 100 letras |
| `@Column(name = "quantidade_estoque")` | o nome da coluna no banco é diferente do atributo |
| `@NotBlank` | regra de **validação**: o nome não pode vir vazio (Passo 11) |

Repare que o `id` é `Long` e não `long`: começa como `null` ("ainda não foi salvo"), o que um `long` não consegue (ele começaria com 0).

**Regras:** `@Entity` + `@Id` são o mínimo. A classe precisa de um **construtor vazio**, porque o JPA cria os objetos sozinho, sem saber que parâmetros passar.

### Sua vez
Se você escreve um construtor com parâmetros e apaga o `public Produto() { }`, o que acontece com o construtor vazio? (Módulo 2, Passo 4.)

> [!TIP]
> **Resposta:** ele **deixa de existir**: escrever qualquer construtor faz o vazio invisível sumir. A aplicação ainda sobe, mas na primeira leitura do banco o JPA não consegue criar o objeto: dá *No default constructor for entity* e a requisição devolve 500. Por isso o projeto escreve o vazio explicitamente.

---

## Passo 8: O Repository (o banco sem SQL)

**A ideia:** você escreve **só uma interface**, herdando de `JpaRepository`, e o Spring cria **sozinho** a classe que faz o trabalho, com os métodos mais comuns prontos.

```java
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
```

`<Produto, Long>` = "guarda `Produto`, e o `@Id` é `Long`" (Módulo 7, Passo 12). Métodos que vêm de graça:

| Método | Faz | Devolve |
| :--- | :--- | :--- |
| `save(p)` | **insere** se o `id` for `null`; **atualiza** se o `id` já existir | o produto salvo (já com `id`) |
| `findById(id)` | busca pelo `id` | `Optional<Produto>` (Módulo 5, Passo 13) |
| `findAll()` | todos | `List<Produto>` |
| `deleteById(id)` | apaga | nada |
| `existsById(id)` | existe? | `boolean` |
| `count()` | quantos | `long` |

O `save` decide pelo `id`:

| Situação | O que o `save` faz |
| :--- | :--- |
| `new Produto(...)`, `id` = `null` | `INSERT`: o banco gera o `id` (o Pendrive do Passo 11 ganhou o `id` 9) |
| produto buscado do banco, com `id` = 1, e alterado | `UPDATE` da linha 1 |

**Regras:** interface + `extends JpaRepository<Entidade, TipoDoId>`, e o Spring implementa. `save` insere ou atualiza conforme o `id`. `findById` devolve `Optional`.

### Sua vez
Por que o `findById` devolve `Optional<Produto>` e não `Produto`?

> [!TIP]
> **Resposta:** porque o produto pode **não existir**. O `Optional` obriga quem chama a decidir o que fazer com a caixa vazia, em vez de receber um `null` e quebrar depois.

---

## Passo 9: Consultas pelo nome do método

**A ideia:** além dos prontos, você pode **declarar** um método com um nome que segue um padrão, e o Spring **lê o nome** e monta o SQL. Analogia: pedir no balcão com uma frase padronizada; o atendente entende sem precisar de explicação.

```java
List<Produto> findByCategoria(String categoria);
List<Produto> findByPrecoGreaterThan(Double preco);
List<Produto> findByNomeContainingIgnoreCase(String trecho);
List<Produto> findTop3ByOrderByPrecoDesc();
```

Desmontando o primeiro: `find` (buscar) + `By` (onde) + `Categoria` (o atributo `categoria`). O SQL que o Spring gerou para ele, copiado do console do projeto:

```sql
select p1_0.id, p1_0.categoria, p1_0.nome, p1_0.preco, p1_0.quantidade_estoque
from produtos p1_0
where p1_0.categoria=?
```

| Pedaço do nome | Vira no SQL |
| :--- | :--- |
| `findBy` | `select ... where` |
| `Categoria` | `categoria = ?` |
| `PrecoGreaterThan` | `preco > ?` |
| `NomeContaining` | `nome like %?%` |
| `IgnoreCase` | ignora maiúsculas |
| `And` / `Or` | `and` / `or` |
| `OrderByPrecoDesc` | `order by preco desc` |
| `Top3` | só os 3 primeiros |

Com `GET /api/produtos/buscar?categoria=Video`, o projeto devolve os dois produtos dessa categoria: `Monitor 24 polegadas` e `Webcam Full HD`.

Se o nome usar um atributo que **não existe** (como `findByValor` numa classe sem `valor`), o programa **nem liga**: o erro aparece logo, não depois.

**Regra:** `findBy` + atributo + condição; o Spring traduz o nome em SQL.

### Sua vez
Como seria o nome do método que busca produtos de uma categoria com preço **menor** que um valor?

> [!TIP]
> **Resposta: `findByCategoriaAndPrecoLessThan(String categoria, Double preco)`.** Os parâmetros vêm na mesma ordem em que os atributos aparecem no nome.

---

## Passo 10: O Service (a regra de negócio)

**A ideia:** o Service é **Java puro com regras**. Ele recebe o Repository pelo construtor (Passo 4) e decide o que pode e o que não pode. Quando uma regra é quebrada, ele **lança uma exceção** (Módulo 4, Passo 8). Ele **não sabe nada** de HTTP nem de JSON.

```java
1   @Service
2   public class ProdutoService {
3       private final ProdutoRepository repository;
4
5       public ProdutoService(ProdutoRepository repository) {
6           this.repository = repository;
7       }
8
9       public Produto buscarPorId(Long id) {
10          return repository.findById(id)
11                  .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
12      }
13
14      public Produto darBaixaNoEstoque(Long id, int quantidade) {
15          Produto produto = buscarPorId(id);
16          if (produto.getQuantidadeEstoque() < quantidade) {
17              throw new IllegalArgumentException("Estoque insuficiente ...");
18          }
19          produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() - quantidade);
20          return repository.save(produto);
21      }
22  }
```

| Linha | O que acontece |
| :--- | :--- |
| 1 | `@Service`: "Spring, crie e gerencie esta classe" |
| 5 | o Spring entrega o Repository (ninguém faz `new`) |
| 10 e 11 | `findById` devolve um `Optional`; `orElseThrow` tira o produto ou **lança** a exceção se a caixa estiver vazia |
| 16 e 17 | a regra: não dá baixa em mais do que existe |
| 19 e 20 | altera e salva: como o `id` existe, o `save` faz `UPDATE` (Passo 8) |

O dedo com o projeto rodando, o Mouse Gamer (`id` 1) com 25 unidades:

| Pedido | Estoque antes | Resultado |
| :--- | :--- | :--- |
| baixa de 5 | 25 | `200`, estoque vira **20** |
| baixa de 500 | 20 | `400`, `"Estoque insuficiente de 'Mouse Gamer'. Disponível: 20, solicitado: 500"` |

**Regra:** a regra de negócio mora no Service, que lança exceções quando algo não pode. Ele não conhece HTTP: quem transforma a exceção em código de erro é o Passo 13.

### Sua vez
`ProdutoNaoEncontradoException` herda de `RuntimeException`. Por que, então, o método `buscarPorId` não precisa de `throws`?

> [!TIP]
> **Resposta:** porque ela é **não checada** (Módulo 4, Passo 6). O compilador não obriga a declarar nem a tratar.

---

## Passo 11: O Controller (a porta de entrada)

**A ideia:** o Controller liga **cada URL a um método**. Ele recebe o pedido, chama o Service e devolve o resultado, que o Spring transforma em JSON.

```java
1   @RestController
2   @RequestMapping("/api/produtos")
3   public class ProdutoController {
4       private final ProdutoService service;
5       public ProdutoController(ProdutoService service) { this.service = service; }
6
7       @GetMapping("/{id}")
8       public Produto buscarPorId(@PathVariable Long id) {
9           return service.buscarPorId(id);
10      }
11
12      @GetMapping("/buscar")
13      public List<Produto> buscarPorCategoria(@RequestParam String categoria) {
14          return service.buscarPorCategoria(categoria);
15      }
16
17      @PostMapping
18      @ResponseStatus(HttpStatus.CREATED)
19      public Produto criar(@Valid @RequestBody Produto produto) {
20          return service.criar(produto);
21      }
22  }
```

| Anotação | O que diz |
| :--- | :--- |
| `@RestController` | "esta classe atende pedidos e devolve **dados** (JSON)" |
| `@RequestMapping("/api/produtos")` | o começo de **todas** as URLs desta classe |
| `@GetMapping("/{id}")` | o verbo GET + o resto do caminho; `{id}` é um pedaço que muda |
| `@PostMapping` | o verbo POST (criar) |
| `@ResponseStatus(CREATED)` | em caso de sucesso, devolve 201 em vez de 200 |

As três formas de **receber dados** do pedido:

| Anotação | Vem de onde | Exemplo | O parâmetro recebe |
| :--- | :--- | :--- | :--- |
| `@PathVariable` | de **dentro** do caminho | `/api/produtos/1` | `id` = 1 |
| `@RequestParam` | do que vem **depois do `?`** | `/api/produtos/buscar?categoria=Video` | `categoria` = "Video" |
| `@RequestBody` | do **corpo** do pedido, em JSON | um POST com `{"nome":"Pendrive","preco":40.0}` | um objeto `Produto` montado com esses valores |

O `@Valid` (linha 19) manda o Spring **conferir as anotações de validação** da Entity (`@NotBlank`, `@Positive`...) antes de chamar o método.

O dedo com pedidos reais ao projeto:

| Pedido | Método chamado | Resposta |
| :--- | :--- | :--- |
| `POST` com `{"nome":"Pendrive","preco":40.0,...}` | `criar` | `201`, o Pendrive com `"id" : 9` |
| `POST` com `{"nome":"X","preco":-5}` | **nem chega** ao `criar`: o `@Valid` barra | `400`, `"campos" : { "preco" : "O preço deve ser maior que zero" }` |
| `POST` com `{"nome":"pendrive","preco":40.0}` | `criar`: o Service vê o nome repetido | `400`, `"Já existe um produto com o nome: pendrive"` |

**Regras:** `@RestController` + `@RequestMapping` na classe; `@GetMapping`, `@PostMapping`... nos métodos. Caminho → `@PathVariable`; depois do `?` → `@RequestParam`; corpo JSON → `@RequestBody`.

### Sua vez
Qual anotação recebe o `5` em `DELETE /api/produtos/5`? E o `3` em `PATCH /api/produtos/1/baixa?quantidade=3`?

> [!TIP]
> **Resposta:** o `5` está **no caminho**: `@PathVariable`. O `3` vem **depois do `?`**: `@RequestParam` (e o `1`, no caminho, é outro `@PathVariable`).

---

## Passo 12: Verbos e códigos de situação

**A ideia:** o **verbo** diz o que o pedido quer fazer; o **código** da resposta diz como foi. Os códigos são agrupados pela **centena**.

| Verbo | Quer... | Sucesso |
| :--- | :--- | :--- |
| `GET` | consultar | 200 OK |
| `POST` | criar | 201 Created |
| `PUT` | atualizar **inteiro** | 200 OK |
| `PATCH` | atualizar **um pedaço** | 200 OK |
| `DELETE` | apagar | 204 No Content (sucesso, sem corpo) |

| Faixa | Significa | Exemplos |
| :--- | :--- | :--- |
| 2xx | deu certo | 200, 201, 204 |
| 4xx | **o pedido** está errado (culpa de quem pediu) | 400 dados inválidos, 401 não autenticado, 403 sem permissão, 404 não existe |
| 5xx | **o servidor** falhou | 500 erro interno |

O dedo com o projeto:

| Pedido | Código |
| :--- | :--- |
| `DELETE /api/produtos/2` | `204` |
| `DELETE /api/produtos/2` **de novo** | `404` (já foi apagado) |

**Regra:** verbo = intenção; 2xx certo, 4xx culpa do pedido, 5xx culpa do servidor.

### Sua vez
Um pedido com preço negativo é 4xx ou 5xx? E um `NullPointerException` esquecido no código do Service?

> [!TIP]
> **Resposta:** preço negativo é **400**: o pedido está errado. O `NullPointerException` é **500**: o erro é do servidor (um bug), não de quem pediu.

---

## Passo 13: Transformar exceção em resposta de erro

**A ideia:** o Service lança exceções (Passo 10), mas o cliente precisa de um **código** e de uma mensagem. Uma classe com `@RestControllerAdvice` fica **de plantão**: quando uma exceção sobe do Controller (Módulo 4, Passo 7), ela a pega e monta a resposta certa. Analogia: o gerente do restaurante, que atende toda reclamação que chega ao salão.

```java
1   @RestControllerAdvice
2   public class TratadorDeErros {
3       @ExceptionHandler(ProdutoNaoEncontradoException.class)
4       public ResponseEntity<Map<String, Object>> tratarNaoEncontrado(ProdutoNaoEncontradoException e) {
5           return montarResposta(HttpStatus.NOT_FOUND, e.getMessage());
6       }
7       @ExceptionHandler(IllegalArgumentException.class)
8       public ResponseEntity<Map<String, Object>> tratarDadosInvalidos(IllegalArgumentException e) {
9           return montarResposta(HttpStatus.BAD_REQUEST, e.getMessage());
10      }
11  }
```

O dedo do `GET /api/produtos/99`:

| Passo | Onde | O que acontece |
| :--- | :--- | :--- |
| 1 | Service, `orElseThrow` | não achou: lança `ProdutoNaoEncontradoException` |
| 2 | Controller | não tem `catch`: a exceção **sobe** |
| 3 | `TratadorDeErros`, linha 3 | é deste tipo: este método atende |
| 4 | linha 5 | monta a resposta com 404 e a mensagem |
| resposta | | `404`, `{ "erro" : "Produto não encontrado com o id: 99", "status" : 404 }` |

Cada `@ExceptionHandler` é como um `catch` (Módulo 4, Passo 4) que vale para **todos** os Controllers.

**Regra:** o Service lança, sem saber de HTTP; o `@RestControllerAdvice` traduz cada tipo de exceção para o código certo.

### Sua vez
No projeto, um preço negativo enviado com `@Valid` devolve 400 com a lista de `"campos"`. Uma baixa de estoque maior que o disponível também devolve 400. Qual `@ExceptionHandler` atende cada um?

> [!TIP]
> **Resposta:** o preço negativo é barrado pelo `@Valid`, que lança `MethodArgumentNotValidException`; o projeto tem um handler só para ela, que monta os `"campos"`. A baixa de estoque lança `IllegalArgumentException` no Service, atendida pelo handler da linha 7.

---

## Passo 14: O exemplo do professor (`@Controller` com páginas)

**A ideia:** o projeto do curso é uma **API**: devolve dados (JSON) para outro programa mostrar. O cadastro de clientes do professor devolve **páginas HTML prontas**, montadas com uma ferramenta chamada **Thymeleaf**. A diferença está numa anotação e no que o método devolve.

| | API (projeto do curso) | Páginas (exemplo do professor) |
| :--- | :--- | :--- |
| Anotação da classe | `@RestController` | `@Controller` |
| O método devolve | o **objeto** (vira JSON) | um **texto com o nome da página** |
| Exemplo | `return service.buscarPorId(id);` | `return "clientes";` → mostra `templates/clientes.html` |
| Depois de salvar | devolve o objeto criado | `return "redirect:/";` (manda o navegador para outra página) |

E a validação no exemplo do professor:

```java
1   @PostMapping("/salvar")
2   public String salvar(@Valid Cliente cliente, BindingResult resultado) {
3       if (resultado.hasErrors()) {
4           return "formulario";             // volta para o formulário, mostrando os erros
5       }
6       service.salvar(cliente);
7       return "redirect:/";
8   }
```

| Linha | O que acontece |
| :--- | :--- |
| 2 | o `@Valid` confere o `Cliente`; o `BindingResult` **guarda os erros** em vez de lançar exceção |
| 3 e 4 | se houve erro, mostra o formulário de novo |
| 6 e 7 | se não, salva e vai para a página inicial |

**Regra:** `@RestController` devolve dados; `@Controller` devolve o nome de uma página. `BindingResult` logo depois do `@Valid` recebe os erros de validação.

### Sua vez
Num `@Controller`, o método termina com `return "clientes";`. O que o navegador recebe?

> [!TIP]
> **Resposta:** a **página** `clientes.html` (da pasta `templates`), montada pelo Thymeleaf. Não é o texto "clientes": num `@Controller`, o texto devolvido é **o nome da página**.

---

## Passo 15: As anotações que você precisa reconhecer

| Anotação | Onde | Para quê |
| :--- | :--- | :--- |
| `@SpringBootApplication` | classe principal | liga tudo |
| `@RestController` | classe | atende pedidos e devolve JSON |
| `@Controller` | classe | atende pedidos e devolve páginas |
| `@RequestMapping` | classe | o começo das URLs |
| `@GetMapping`, `@PostMapping`, `@PutMapping`, `@PatchMapping`, `@DeleteMapping` | método | verbo + caminho |
| `@PathVariable` | parâmetro | valor de dentro do caminho |
| `@RequestParam` | parâmetro | valor depois do `?` |
| `@RequestBody` | parâmetro | o JSON do corpo |
| `@Valid` | parâmetro | confere as validações |
| `@Service` | classe | regra de negócio |
| `@Repository` | interface | acesso ao banco |
| `@Component` | classe | um bean qualquer |
| `@Entity`, `@Table`, `@Id`, `@GeneratedValue`, `@Column` | classe e atributos | a tabela |
| `@NotBlank`, `@NotNull`, `@Positive`, `@Size`, `@Email` | atributos | regras de validação |
| `@RestControllerAdvice` + `@ExceptionHandler` | classe e métodos | exceção → resposta de erro |
| `@Transactional` | método | tudo ou nada: se der erro no meio, desfaz o que já foi gravado |

### O que o professor cobra sobre elas

Na prova, a pergunta não é só "para que serve". Ela cobra a **relação** entre as anotações e o que é **obrigatório**. Tudo abaixo foi conferido no projeto deste módulo.

Analogia: `@Component` é o crachá de "funcionário". `@Controller`, `@Service` e `@Repository` são o mesmo crachá com o **setor** escrito. Todo mundo com crachá de setor também é funcionário.

| Afirmação | V ou F | Por quê |
| :--- | :--- | :--- |
| `@Controller`, `@Service` e `@Repository` são especializações de `@Component` | **V** | Cada uma é marcada com `@Component` por dentro. O Spring cria e injeta todas do mesmo jeito; o que muda é o papel (a camada) |
| `@Table` é obrigatória | F | Sem ela, a tabela leva o nome da classe (`Produto` vira `create table produto`). Ela só serve para escolher **outro** nome |
| `@Entity` pode faltar se a classe tiver `@Id` | F | Sem `@Entity`, a aplicação **não sobe**: *Not a managed type* |
| `@Id` pode faltar | F | Sem `@Id`, a aplicação **não sobe**: a entidade *has no identifier* |
| O ID em `JpaRepository<Produto, ID>` pode ser `long` | F | Não compila: generics só aceitam classes. Use `Long` |
| O Spring Boot precisa de um Tomcat instalado à parte | F | O Tomcat vem **embutido**: o log mostra *Tomcat initialized with port ...* |

**Regra:** numa entidade, `@Entity` e `@Id` são obrigatórias; `@Table` e `@Column` são opcionais (só trocam nomes). E `@Controller`, `@Service` e `@Repository` são todas `@Component`.

### Sua vez
Um atributo `int idade` com `@NotNull` faz sentido?

> [!TIP]
> **Resposta: não.** Um `int` **nunca** é `null` (começa com 0, Módulo 2, Passo 1), então a anotação nunca vai reclamar. Para "obrigatório" funcionar, o tipo precisa ser `Integer`, que pode ser `null`.

---

## Passo 16: Rodando o projeto você mesmo

**A ideia:** ler não fixa; mexer fixa. O projeto está pronto para rodar.

| Passo | Comando ou ação |
| :--- | :--- |
| 1 | abrir o terminal na pasta `modulo6/projeto-spring` |
| 2 | `.\mvnw.cmd spring-boot:run` e esperar a linha `[CARGA INICIAL] 8 produtos cadastrados.` |
| 3 | abrir no navegador `http://localhost:8080/api/produtos/1` (um GET) |
| 4 | ver o banco em `http://localhost:8080/h2-console` (URL `jdbc:h2:mem:cursodb`, usuário `sa`, sem senha) |
| 5 | para POST, PUT, PATCH e DELETE: usar o `curl` do [README](./projeto-spring/README.md) ou um programa como o Postman |
| 6 | `Ctrl + C` no terminal desliga o servidor (e, com `create-drop`, apaga os dados) |

**Regra:** rode, faça os pedidos do texto e compare com as respostas mostradas. Depois mude uma regra no Service e veja a resposta mudar.

### Sua vez
Abra `http://localhost:8080/api/produtos/mais-caros` no navegador. Antes de abrir, preveja: qual Repository method está por trás, e quantos produtos devem vir?

> [!TIP]
> **Resposta:** `findTop3ByOrderByPrecoDesc()`: **3** produtos, do mais caro para o mais barato. Com a carga inicial: Notebook i7 (4500), Cadeira Ergonômica (1200) e Monitor 24 polegadas (899,90).

---

## Resumo: as regras do módulo

| # | Regra |
| :--- | :--- |
| 1 | Pedido = verbo + URL; resposta = código + corpo JSON |
| 2 | `pom.xml` lista as dependências; `mvnw.cmd spring-boot:run` liga o servidor |
| 3 | JDBC: `PreparedStatement` com `?`; nunca cole entrada do usuário no SQL |
| 4 | Dependências entram pelo construtor, como interfaces; o Spring cria e entrega |
| 5 | `@SpringBootApplication` liga tudo; `application.properties` configura |
| 6 | Controller → Service → Repository → Entity; cada um só fala com o de baixo |
| 7 | `@Entity` + `@Id`; construtor vazio obrigatório; `id` como `Long` |
| 8 | `JpaRepository<Entidade, TipoDoId>`; `save` insere (id `null`) ou atualiza |
| 9 | `findBy` + atributo + condição vira SQL sozinho |
| 10 | Regra de negócio no Service, que lança exceções |
| 11 | `@PathVariable` (caminho), `@RequestParam` (depois do `?`), `@RequestBody` (JSON) |
| 12 | 2xx certo, 4xx culpa do pedido, 5xx culpa do servidor |
| 13 | `@RestControllerAdvice` traduz exceção em código de erro |
| 14 | `@RestController` devolve dados; `@Controller` devolve o nome de uma página |
| 15 | `@NotNull` em tipo primitivo não faz nada: use o embrulho (`Integer`) |
| 16 | Rode o projeto e compare com as respostas do texto |
