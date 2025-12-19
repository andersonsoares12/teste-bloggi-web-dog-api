# 🧪 Automação de Testes - Blog do Agi WEB & Dog API

Este projeto contém a automação de testes para:
1.  **Web**: Funcionalidade de pesquisa do **Blog do Agi**.
2.  **API**: Validação de endpoints da **Dog API**.

O projeto utiliza **Java**, **Playwright** e **Gradle**, garantindo testes rápidos, estáveis e com relatórios detalhados via **Allure Report**.

## 🚀 Tecnologias Utilizadas

*   **Java 21**: Linguagem base (definida no `build.gradle.kts`).
*   **Playwright**: Framework para automação Web e API.
*   **JUnit 5**: Runner e asserções para os testes.
*   **Gradle**: Gerenciamento de dependências e build.
*   **Jackson**: Processamento de JSON para testes de API.

---

## 🛠️ Configuração e Instalação

### 1. Pré-requisitos

*   **Java 21 JDK**: Necessário para compilar e rodar o projeto.
    *   Download Java 21 (Oracle) ou use gerenciadores como SDKMAN!.
*   **Git**: Para clonar o repositório.

### 2. Clonar o Projeto

```bash
git clone https://github.com/andersonsoares12/teste-bloggi-web-dog-api.git
cd teste-bloggi-web-dog-api
```
3. Instalar Dependências e Navegadores
 - O Playwright necessita dos binários dos navegadores. Execute o comando abaixo para instalar tudo automaticamente via 
  Gradle:

```bash

./gradlew :app:run --args="install"
```
####🧪 Executando os Testes
Para rodar os testes automatizados, utilize o comando:

```bash
./gradlew clean :app:test --no-configuration-cache
```
# Utilizando o Codegen (Gravador de Scripts)
Caso queira abrir o inspetor do Playwright para validar seletores ou gravar novos fluxos:

```bash
./gradlew :app:run --args="codegen blogdoagi.com.br"
```
# 📝 Cenários Testados
 - Busca com Sucesso: Valida se o blog retorna artigos relevantes ao pesquisar termos válidos.

 - Busca sem Resultados: Valida se a mensagem "Nenhum resultado encontrado" é exibida para termos inexistentes.

 - Busca Vazia: Garante que o sistema lida corretamente com pesquisas sem texto. 

# 📌 Boas Práticas Aplicadas
Page Object Model (POM): Estrutura organizada para fácil manutenção.

Auto-waits: Utilização do motor do Playwright para evitar Thread.sleep.

Assertions Fluentes: Uso do AssertJ para validações claras.

Continuous Integration: Configurado para rodar via GitHub Actions (opcional).
