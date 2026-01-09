# Meu Projeto Maven

Este é um projeto Maven simples que demonstra a estrutura básica de um aplicativo Java e inclui testes unitários utilizando JUnit.

## Estrutura do Projeto

```
meu-projeto-maven
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── meuprojeto
│   │   │           └── cod3r
│   │   │               └── App.java
│   │   └── resources
│   └── test
│       ├── java
│       │   └── com
│       │       └── meuprojeto
│       │           └── cod3r
│       │               └── AppTest.java
│       └── resources
├── pom.xml
├── .gitignore
└── README.md
```

## Como Executar o Projeto

1. Certifique-se de ter o Maven instalado em sua máquina.
2. Navegue até o diretório do projeto.
3. Execute o comando `mvn clean install` para compilar o projeto e executar os testes.
4. Para executar a aplicação, use o comando `mvn exec:java -Dexec.mainClass="com.meuprojeto.cod3r.App"`.

## Testes

Os testes unitários estão localizados em `src/test/java/com/meuprojeto/cod3r/AppTest.java`. Você pode executar os testes usando o comando:

```
mvn test
```

## Dependências

Este projeto utiliza o JUnit para testes. A versão utilizada é a 4.13.2, conforme especificado no arquivo `pom.xml`.

## Contribuição

Sinta-se à vontade para contribuir com melhorias ou correções.