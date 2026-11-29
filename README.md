# Urna Cidadã

Um simulador de urna eletrônica desenvolvido em Java, com interface gráfica e armazenamento de votos em banco de dados.

O projeto reproduz uma votação para dois cargos, Presidente e Deputado Federal, permitindo que o eleitor escolha um candidato, vote em branco ou anule seu voto. Os registros são armazenados localmente com SQLite ou na nuvem com Firebase Cloud Firestore.

## Funcionalidades

- **Votação sequencial:** o eleitor vota primeiro para Presidente e depois para Deputado Federal.
- **Voto nominal:** permite selecionar um candidato pelo número.
- **Voto em branco:** registra uma escolha sem indicar candidato.
- **Voto nulo:** permite registrar um voto inválido.
- **Confirmação de voto:** apresenta os dados da escolha antes de concluir o registro.
- **Persistência dos votos:** armazena os votos em banco de dados local ou na nuvem.
- **Consulta de votos:** permite visualizar os registros armazenados.

## Demonstração

A interface da urna foi desenvolvida com Java Swing, buscando reproduzir o funcionamento de uma urna eletrônica.

### Tela inicial

![Tela inicial da Urna Cidadã](assets/urna-inicial.png)

### Votação para Presidente

Após digitar o número do candidato, a urna apresenta seus dados para conferência antes da confirmação.

![Confirmação de voto](assets/confirmacao-voto.png)

### Votação para Deputado Federal

A votação segue para o segundo cargo, com espaço para digitar os quatro números do candidato.

![Votação para Deputado Federal](assets/votacao-deputado.png)

![Identificação do candidato a Deputado Federal](assets/candidato-deputado.png)

### Finalização da votação

Depois de concluir os dois votos, a urna apresenta a mensagem de encerramento.

![Votação encerrada](assets/votacao-encerrada.png)

### Armazenamento e consulta dos votos

Os votos também podem ser consultados pelo terminal e visualizados diretamente no Cloud Firestore.

![Consulta de votos pelo terminal](assets/consulta-votos.png)

![Registros armazenados no Firebase Firestore](assets/firestore-votos.png)

## Tecnologias utilizadas

- **Java 17:** linguagem utilizada na aplicação.
- **Java Swing:** construção da interface gráfica.
- **Maven:** gerenciamento do projeto e das dependências.
- **SQLite:** armazenamento local dos votos.
- **Firebase Admin SDK:** integração com os serviços do Firebase.
- **Cloud Firestore:** armazenamento dos votos na nuvem.
- **JDBC:** comunicação com o banco de dados SQLite.

## Estrutura do projeto

```text
UrnaCidada/
├── assets/
│   ├── urna-inicial.png
│   ├── confirmacao-voto.png
│   ├── votacao-deputado.png
│   ├── candidato-deputado.png
│   ├── votacao-encerrada.png
│   ├── consulta-votos.png
│   └── firestore-votos.png
├── src/
│   ├── Main.java
│   ├── IniciarUrnaLocal.java
│   ├── UrnaFrame.java
│   ├── ConsultarVotos.java
│   ├── BancoDados.java
│   ├── BancoLocal.java
│   ├── BancoFirebase.java
│   ├── Candidato.java
│   ├── Partido.java
│   ├── Cargo.java
│   ├── Voto.java
│   └── TipoVoto.java
├── dados/
│   └── urna.db
├── pom.xml
└── README.md
```

### Como funciona

A aplicação utiliza a interface `BancoDados` para definir as operações de armazenamento e consulta dos votos. Dessa forma, tanto o SQLite quanto o Firestore podem ser utilizados sem precisar alterar a lógica principal da votação.

As principais classes são:

- **UrnaFrame:** responsável pela interface gráfica e pelo fluxo da votação.
- **BancoDados:** define as operações que os bancos de dados precisam implementar.
- **BancoLocal:** realiza o armazenamento dos votos no SQLite.
- **BancoFirebase:** realiza o armazenamento dos votos no Cloud Firestore.
- **Candidato e Partido:** representam os candidatos e seus respectivos partidos.
- **Cargo:** define os cargos disponíveis na votação.
- **Voto e TipoVoto:** representam os registros e os tipos de voto.
- **ConsultarVotos:** permite consultar os votos registrados.

## Candidatos disponíveis

A urna possui quatro partidos fictícios, cada um com um candidato à Presidência e dois candidatos a Deputado Federal.

### Presidente

| Número | Candidato | Partido |
|---|---|---|
| 13 | Lara Monteiro | PMA |
| 27 | Rafael Dantas | PCI |
| 38 | Marina Valença | PCE |
| 49 | André Vasconcelos | PCT |

### Deputado Federal

| Número | Candidato | Partido |
|---|---|---|
| 1301 | Bruno Azevedo | PMA |
| 1302 | Camila Nunes | PMA |
| 2701 | Helena Prado | PCI |
| 2702 | Caio Tavares | PCI |
| 3801 | Diego Farias | PCE |
| 3802 | Beatriz Lemos | PCE |
| 4901 | Júlia Barreto | PCT |
| 4902 | Mateus Rocha | PCT |

## Como executar

### Requisitos

Antes de executar o projeto, é necessário ter instalado:

- JDK 17 ou superior.
- IntelliJ IDEA ou outra IDE compatível com projetos Maven.
- Maven, caso não seja utilizado o Maven integrado à IDE.

### Executando com Firebase

1. Clone o repositório:

   ```bash
   git clone https://github.com/Lacio15/UrnaCidada.git
   ```

2. Abra o projeto na IDE e aguarde o Maven carregar as dependências.

3. Configure as credenciais do Firebase por meio da variável de ambiente `GOOGLE_APPLICATION_CREDENTIALS`, apontando para o arquivo JSON da conta de serviço.

4. Execute a classe `Main.java`.

### Executando com SQLite

Para utilizar o banco de dados local, execute a classe `IniciarUrnaLocal.java`.

O banco de dados será criado automaticamente na pasta `dados`, caso ainda não exista.

> **Importante:** o arquivo de credenciais do Firebase não deve ser enviado ao GitHub. Mantenha-o fora do repositório.

## Banco de dados

O projeto oferece duas opções de armazenamento:

| Banco de dados | Utilização |
|---|---|
| SQLite | Armazenamento local no computador |
| Cloud Firestore | Armazenamento na nuvem |

Ambas as implementações seguem a interface `BancoDados`, mantendo as operações de gravação e consulta organizadas e independentes da interface gráfica.

## Autores

- Lácio dos Santos Machado
- Igor Ribeiro
- Heverton Fortunato
- Queiza Sâmylle
- Maria Eduarda Alexandria