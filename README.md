# Sistema de Eventos Piracaia

Este projeto é um sistema simples para gerenciamento de eventos e usuários, desenvolvido em Java com SQLite.

## Pré-requisitos

- Java (JDK 8 ou superior)
- [Driver JDBC do SQLite](https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/) (recomendado: `sqlite-jdbc-3.36.0.3.jar`)

## Como rodar

1. **Baixe o driver JDBC do SQLite**  
   Coloque o arquivo `sqlite-jdbc-3.36.0.3.jar` na mesma pasta do projeto.

2. **Compile o projeto**  
   No terminal, dentro da pasta do projeto, execute:
   ```
   javac -cp ".:sqlite-jdbc-3.36.0.3.jar" Main.java model/*.java controller/*.java view/*.java
   ```

3. **Execute o sistema**  
   Ainda no terminal, rode:
   ```
   java -cp ".:sqlite-jdbc-3.36.0.3.jar" Main
   ```

4. **Uso**  
   O menu principal será exibido no terminal. Basta seguir as opções para gerenciar eventos, usuários e inscrições.

## Observações

- O banco de dados será criado automaticamente no arquivo `eventos-db.sqlite` na primeira execução.
- Não é necessário instalar o SQLite separadamente, apenas o driver JDBC.
- Caso use outro sistema operacional, troque os dois-pontos (`:`) por ponto-e-vírgula (`;`) no classpath se estiver no Windows.

