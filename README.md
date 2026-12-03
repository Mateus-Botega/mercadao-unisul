# Mercadão Unisul - Sistema de Lista de Compras de Supermercado

Aplicação desktop (interface gráfica **Swing**) em **Java 21 + Maven** para gerenciar uma lista de compras de supermercado. Projeto acadêmico de Estruturas de Dados (Unisul): os dados ficam **apenas em memória** e a lista de produtos usa `java.util.List` (`ArrayList`), e a **pilha** é implementada manualmente. Não há vetores nem matrizes no código (a única exceção é o `String[] args` obrigatório do `main`).

## Funcionalidades

- Cadastrar, editar e remover produtos
- Listar por ordem de cadastro e em ordem alfabética
- Consultar por código, nome, trecho do nome ou seção
- Registrar compra parcial ou total
- Listar produtos adquiridos e pendentes
- Resumo financeiro (valor estimado × valor gasto)
- **Desfazer a última compra** (usa pilha)
- **Restaurar o último produto removido** (usa pilha)
- **Ver histórico das pilhas** (mostra as duas pilhas do topo até a base)
- Carregar dados de exemplo

**O que é uma pilha:** estrutura LIFO (*Last In, First Out*): o último elemento que entra é o primeiro que sai, como pratos empilhados. Classe `structure/Pilha.java`, feita com nós encadeados (cada nó guarda o valor e o nó de baixo), sem vetor.

| Operação | O que faz | Custo |
|---|---|---|
| `empilhar(x)` | coloca `x` no topo | O(1) |
| `desempilhar()` | remove e devolve o topo (pilha vazia lança `IllegalStateException`; o sistema sempre espia antes) | O(1) |
| `espiar()` | lê o topo sem remover | O(1) |
| `estaVazia()`, `tamanho()` | consulta | O(1) |
| `for (T item : pilha)` | percorre do topo até a base sem desempilhar (`Pilha` implementa `Iterable`) | O(k) |

### Onde a pilha é usada (`ListaComprasService`)

**1. Histórico de compras: "Desfazer última compra"**
- *Por que pilha:* quem erra uma compra quer desfazer a mais recente primeiro, e só depois as anteriores. É exatamente o comportamento LIFO.
- *Como funciona:* toda compra (parcial ou total) empilha um `CompraRegistrada(produto, quantidade, precoPago)`. Ao desfazer, o sistema mostra a compra do topo (`espiar`), pede confirmação, desempilha e reverte no produto a quantidade comprada e o valor gasto. O status do produto é recalculado (por exemplo, Comprado volta a Parcial ou Pendente).
- *Exemplo:* compra A (arroz, 1), compra B (feijão, 2), compra C (arroz, 2). Desfazer remove C, depois B, depois A.

**2. Produtos removidos: "Restaurar produto removido"**
- *Por que pilha:* o produto removido por último é o primeiro que o usuário quer de volta (como a lixeira com "desfazer").
- *Como funciona:* `remover` empilha o `Produto` inteiro. Ao restaurar, o sistema verifica se o nome não foi reutilizado, pede confirmação, desempilha e reinsere o produto com o **mesmo código**, na posição correta da lista (ordem de cadastro preservada). Se o nome já foi reutilizado, o sistema oferece restaurar com outro nome ou descartar o produto da pilha, para que ela não fique travada.

**3. Ver histórico das pilhas**
- *Como funciona:* mostra lado a lado a pilha de compras e a pilha de removidos, do topo até a base, com o topo destacado. Usa o `for-each` da `Pilha`, então nada é desempilhado ao consultar.

**Regras que mantêm tudo consistente:** produto com compra registrada não pode ser removido, e o desfazer respeita a ordem inversa; por isso nenhuma entrada da pilha de compras aponta para produto removido.

**Por que não fila:** fila é FIFO (o primeiro a entrar é o primeiro a sair), o oposto do que "desfazer" precisa.

## Estrutura do projeto

```
MercadaoUnisul/
├── pom.xml                         # Configuração Maven (Java 21, UTF-8)
├── docs/                           # Enunciado, descrição técnica e plano de implementação
└── src/
    ├── main/
    │   ├── java/br/unisul/mercadao/
    │   │   ├── Main.java           # Ponto de entrada (classe principal)
    │   │   ├── controller/         # Controle do menu
    │   │   ├── AppConfig.java      # Monta as camadas (injeção de dependências)
    │   │   ├── model/              # Produto, StatusProduto, ResumoFinanceiro, CompraRegistrada, DadosProduto, HistoricoPilhas
    │   │   ├── service/            # Casos de uso (ListaComprasService), ResumoService e dados de exemplo
    │   │   ├── validation/         # Validação dos dados digitados
    │   │   ├── repository/         # Armazenamento em memória (lista e pilhas)
    │   │   ├── structure/          # Pilha genérica (desfazer compra, restaurar produto e histórico)
    │   │   ├── view/               # Telas Swing
    │   │   ├── util/ i18n/ exception/
    │   └── resources/              # Ícones (icones/) e textos (i18n/mensagens_pt_BR.properties)
    └── test/java/br/unisul/mercadao/
        └── TesteSistema.java       # Testes (classe com main, sem JUnit)
```

---

## 1. Pré-requisitos

| Item | Versão | Observação |
|------|--------|------------|
| **JDK** | **21 ou superior** | Obrigatório: o `pom.xml` usa `maven.compiler.release = 21` (JDK 21, 24 ou mais novo funcionam). Precisa ser JDK (não JRE). |
| **Maven** | 3.9+ | Opcional nas IDEs (ambas trazem Maven embutido), necessário só para rodar pela linha de comando. |
| **IntelliJ IDEA** | 2023.3+ (Community ou Ultimate) | Versões antigas não suportam Java 21. |
| **Eclipse** | 2023-12 ou superior (Eclipse IDE for Java Developers) | Versões antigas não suportam Java 21. Já inclui o m2e (Maven). |

### Instalar o JDK 21 (ou mais novo)

1. Baixe em <https://adoptium.net/> (Temurin 21 LTS) ou <https://www.oracle.com/java/technologies/downloads/>.
2. Instale/extraia (ex.: `C:\Program Files\Java\jdk-21`).
3. Confirme no terminal:
   ```bash
   java -version
   javac -version
   ```
   Ambos devem mostrar versão `21` ou maior.

> Opcional: defina a variável de ambiente `JAVA_HOME` apontando para a pasta do JDK e adicione `%JAVA_HOME%\bin` ao `PATH`.

### Obter o projeto

```bash
git clone <URL-DO-REPOSITORIO>
```
ou baixe o `.zip` e extraia. **Evite caminhos com acentos/espaços** quando possível (ex.: `C:\projetos\MercadaoUnisul`).

---

## 2. Rodando no IntelliJ IDEA

### 2.1 Abrir o projeto

1. Abra o IntelliJ IDEA.
2. Menu **File -> Open...** (ou **Open** na tela inicial).
3. Selecione a **pasta raiz** do projeto (a que contém o `pom.xml`, **não** a pasta `src`).
4. Clique em **OK**. Se perguntar, escolha **Trust Project**.
5. O IntelliJ detecta o `pom.xml` e importa como projeto Maven automaticamente. Aguarde a barra de progresso (canto inferior direito) terminar de baixar/indexar.
   - Se não importar sozinho: clique com o botão direito no `pom.xml` -> **Add as Maven Project**. Ou abra a aba **Maven** (lateral direita) -> botão **Reload All Maven Projects** (ícone de setas circulares).

### 2.2 Configurar o JDK

1. **File -> Project Structure...** (`Ctrl+Alt+Shift+S`).
2. Aba **Project**:
   - **SDK**: selecione o JDK 21 (ou mais novo). Se não aparecer: **Add SDK -> Add JDK from disk...** e escolha a pasta de instalação (ou **Download JDK...** -> versão 21, vendor à sua escolha).
   - **Language level**: **21**.
3. Aba **Modules**: confirme que o módulo `mercadao` usa o mesmo SDK e *Language level* 21.
4. Clique em **Apply -> OK**.
5. Verifique também o JDK usado pelo Maven: **File -> Settings -> Build, Execution, Deployment -> Build Tools -> Maven -> Runner** -> campo **JRE** = *Use Project JDK* (ou o JDK instalado).
6. E o compilador: **Settings -> Build, Execution, Deployment -> Compiler -> Java Compiler** -> *Project bytecode version* = **21**.

### 2.3 Executar a aplicação

**Opção A - pelo botão da classe `Main`:**

1. No painel **Project**, navegue: `src/main/java/br/unisul/mercadao/Main.java`.
2. Abra o arquivo e clique no **ícone verde ▶** ao lado de `public class Main` ou `public static void main`.
3. Escolha **Run 'Main.main()'**.
4. A janela Swing (tela de boas-vindas e menu principal) deve abrir.

**Opção B - atalho:** com `Main.java` aberto, pressione `Ctrl+Shift+F10`.

**Opção C - configuração fixa:**

1. **Run -> Edit Configurations...** -> **+** -> **Application**.
2. **Name**: `Mercadao`.
3. **Build and run**: JDK 21 ou mais novo, *module* `mercadao`, **Main class**: `br.unisul.mercadao.Main`.
4. **Apply -> OK** e execute com `Shift+F10`.

### 2.4 Executar os testes (`TesteSistema`)

Os testes são uma classe com `main` (não usam JUnit):

1. Abra `src/test/java/br/unisul/mercadao/TesteSistema.java`.
2. Clique no **▶** ao lado do `main` -> **Run 'TesteSistema.main()'**.
3. O console (aba **Run**) exibe o resultado das verificações.

### 2.5 Gerar o JAR executável (opcional)

1. Abra a aba **Maven** (lateral direita) -> `mercadao` -> **Lifecycle**.
2. Duplo clique em **clean** e depois em **package**.
3. O JAR é gerado em `target/mercadao-1.0-SNAPSHOT.jar`.
4. Execute no terminal:
   ```bash
   java -jar target/mercadao-1.0-SNAPSHOT.jar
   ```

### 2.6 Problemas comuns no IntelliJ

| Sintoma | Solução |
|---------|---------|
| `Error: java: invalid source release: 21` (ou `invalid target release`) | JDK do projeto/Maven/compilador é mais antigo que 21. Revise os itens 2.2 (passos 2, 5 e 6). |
| `Cannot resolve symbol` / classes em vermelho | Aba Maven -> **Reload All Maven Projects**; depois **File -> Invalidate Caches -> Invalidate and Restart**. |
| Pasta `src/main/java` sem cor azul | Clique direito em `src/main/java` -> **Mark Directory as -> Sources Root**; `src/test/java` -> **Test Sources Root**; `src/main/resources` -> **Resources Root**. |
| Acentos quebrados | **Settings -> Editor -> File Encodings** -> *Project Encoding* = **UTF-8**. |
| Ícones/textos não aparecem | Rode via **Maven -> compile** ou *Build -> Rebuild Project* para copiar `resources` para `target/classes`. |
| Janela não abre / erro de *headless* | Execute em ambiente com interface gráfica (não via SSH/WSL sem display). |

---

## 3. Rodando no Eclipse

> Use o **Eclipse IDE for Java Developers** (2023-12 ou superior) com **JDK 21** (ou mais novo) instalado.

### 3.1 Registrar o JDK no Eclipse

1. **Window -> Preferences -> Java -> Installed JREs**.
2. Clique em **Add... -> Standard VM -> Next**.
3. **JRE home**: **Directory...** e selecione a pasta do JDK (ex.: `C:\Program Files\Java\jdk-21`). **Finish**.
4. Marque a caixa do JDK (para ser o padrão) -> **Apply**.
5. Em **Java -> Compiler**, defina **Compiler compliance level** = **21** -> **Apply and Close**.

> Se o nível 21 não aparecer, atualize o Eclipse para a versão mais recente (**Help -> Check for Updates**).

### 3.2 Importar o projeto Maven

1. **File -> Import...**.
2. Expanda **Maven -> Existing Maven Projects -> Next**.
3. **Root Directory -> Browse...** e selecione a pasta raiz do projeto (a que contém o `pom.xml`).
4. Confirme que `/pom.xml` (`br.unisul:mercadao:1.0-SNAPSHOT`) está marcado -> **Finish**.
5. Aguarde o m2e importar e compilar (barra de progresso no canto inferior direito).

### 3.3 Ajustar o JDK do projeto

1. Clique com o botão direito no projeto -> **Properties**.
2. **Java Build Path -> Libraries**: se aparecer *JRE System Library [JavaSE-xx]* com versão errada, selecione-a -> **Edit... -> Alternate JRE** -> escolha o JDK 21 (ou mais novo) -> **Finish**.
3. **Java Compiler**: desmarque *Use compliance from execution environment* se necessário e defina **21**.
4. **Apply and Close**.
5. Clique direito no projeto -> **Maven -> Update Project...** (`Alt+F5`) -> marque o projeto -> **OK**. Isso reaplica a versão 21 do `pom.xml`.

### 3.4 Executar a aplicação

1. No **Package Explorer**, navegue: `src/main/java -> br.unisul.mercadao -> Main.java`.
2. Clique com o botão direito em `Main.java` -> **Run As -> Java Application**.
3. A janela Swing deve abrir.

Para repetir a execução: botão **Run** (▶) na barra de ferramentas ou `Ctrl+F11`.

### 3.5 Executar os testes (`TesteSistema`)

1. Navegue: `src/test/java -> br.unisul.mercadao -> TesteSistema.java`.
2. Botão direito -> **Run As -> Java Application**.
3. O resultado aparece na aba **Console**.

### 3.6 Gerar o JAR executável (opcional)

1. Botão direito no projeto -> **Run As -> Maven build...**.
2. Em **Goals**, digite `clean package` -> **Run**.
3. JAR gerado em `target/mercadao-1.0-SNAPSHOT.jar`. Se não aparecer, selecione o projeto e pressione `F5` (Refresh).
4. Execute:
   ```bash
   java -jar target/mercadao-1.0-SNAPSHOT.jar
   ```

### 3.7 Problemas comuns no Eclipse

| Sintoma | Solução |
|---------|---------|
| Erro `Unsupported release version 21` / `release version 21 not supported` | Compilador ou JRE do projeto é mais antigo que 21. Refaça 3.1 e 3.3. |
| Projeto com **X vermelho** logo após importar | **Maven -> Update Project...** (`Alt+F5`) com *Force Update of Snapshots* marcado. |
| `Could not find or load main class br.unisul.mercadao.Main` | Rode **Project -> Clean...**; confirme que `src/main/java` é *Source Folder* (Build Path -> Configure Build Path -> Source). |
| Acentos quebrados | **Window -> Preferences -> General -> Workspace -> Text file encoding** = **UTF-8** (ou clique direito no projeto -> Properties -> Resource). |
| Ícones/textos não carregam | Garanta que `src/main/resources` está no Build Path como *Source Folder*; rode **Project -> Clean**. |
| Janela não abre / `HeadlessException` | Execute em ambiente com interface gráfica. |

---

## 4. Rodando pela linha de comando (opcional)

Com JDK 21 (ou mais novo) e Maven instalados, na pasta raiz:

```bash
mvn clean package
java -jar target/mercadao-1.0-SNAPSHOT.jar
```

Executar os testes manualmente:

```bash
java -cp "target/classes;target/test-classes" br.unisul.mercadao.TesteSistema
```
*(As aspas são necessárias no Git Bash e no PowerShell. Em Linux/macOS use `:` no lugar de `;`. Se `target/test-classes` não existir, rode `mvn test-compile` antes.)*

---

## 5. Como usar o sistema

1. Ao iniciar, aparece a **tela de boas-vindas**; avance para o **menu principal**.
2. Para testar rápido, use **Dados de exemplo**: a lista recebe 14 produtos de demonstração.
3. Opções do menu:
   - **Cadastrar** produto (nome, seção, unidade, quantidade e preço estimado; o código é gerado automaticamente)
   - **Listar** por ordem de cadastro ou alfabética
   - **Consultar** por código, nome, trecho ou seção
   - **Editar** / **Remover** produto
   - **Compra parcial** (quantidade comprada e preço pago) e **compra total**
   - **Adquiridos** / **Pendentes**
   - **Resumo** financeiro (estimado × gasto)
   - **Desfazer última compra** e **Restaurar produto removido** (pilhas)
   - **Ver histórico das pilhas**
   - **Dados de exemplo**
   - **Sair**

> Os dados **não são salvos**: ao fechar o programa, a lista é perdida (requisito do enunciado).
