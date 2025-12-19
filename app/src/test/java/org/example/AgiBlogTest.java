package org.example;



import java.util.regex.Pattern;
import com.microsoft.playwright.Locator;


import org.junit.jupiter.api.AfterAll;

import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.BeforeAll;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.DisplayName;

import org.junit.jupiter.api.Test;

import com.microsoft.playwright.Browser;

import com.microsoft.playwright.BrowserContext;

import com.microsoft.playwright.BrowserType;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;



public class AgiBlogTest {

    static Playwright playwright;

    static Browser browser;

    BrowserContext context;

    Page page;



    @BeforeAll

    static void setup() {

        playwright = Playwright.create();

        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()

                .setHeadless(false));

    }



    @BeforeEach

    void createContext() {

        context = browser.newContext();

        page = context.newPage();

    }



    @AfterEach

    void closeContext() {

        context.close();

    }



    @AfterAll

    static void tearDown() {

        if (browser != null) browser.close();

        if (playwright != null) playwright.close();

    }

    @Test

    @DisplayName("Deve buscar por INSS e validar resultado")

    void meuTesteDeBusca() {

        // 1. Navegação

        page.navigate("https://blog.agibank.com.br/");

        // 2. Abrir Busca

        page.getByLabel("Search button").click();

        page.waitForTimeout(5000); // Espera para garantir que o campo de busca esteja visível

        page.getByLabel("Search button").click();

        // 3. Preencher Termo e Tirar Print

        page.getByPlaceholder("Search...").fill("inss");

        // 4. Executar Busca

        page.getByLabel("Search button").press("Enter");
        page.waitForTimeout(5000); // Espera para garantir que os resultados da busca sejam carregados

        // 5. Validar e Tirar Print Final
       // Espera o post aparecer na tela

page.locator("#post-18248").waitFor();
assertThat(page.locator("#post-18248"))
 .containsText(Pattern.compile(".*Como consultar.*INSS.*", Pattern.DOTALL));

       

    }



    public byte[] takeScreenshot(String screenshotName) {

        return page.screenshot();

    }

   @Test
    @DisplayName("Deve buscar por asdfghjk e validar mensagem de erro")
    void testeDeBuscaInexistente() {
        // 1. Navegação
        page.navigate("https://blog.agibank.com.br/");

        // 2. Abrir Busca (Cuidado: clicar duas vezes pode fechar o campo em alguns casos)
        page.getByLabel("Search button").click();

        page.waitForTimeout(5000); // Espera para garantir que o campo de busca esteja visível

        page.getByLabel("Search button").click();

        // 3. Preencher Termo Inexistente
        // Usamos o seletor desktop para garantir que o Playwright digite no campo visível
        page.getByPlaceholder("Search...").fill("asdfghjk");

        // 4. Executar Busca
        page.getByLabel("Search button").press("Enter");
        page.waitForTimeout(5000); // Espera para garantir que os resultados da busca sejam carregados// Espera o carregamento da página de "Nenhum resultado"

        //5. Validar a mensagem de erro (REMOVIDO o locator #post-18248 que causava erro)
        
        // Criamos o locator da section que contém a mensagem de erro
        Locator sectionErro = page.locator("section")
                .filter(new Locator.FilterOptions()
                .setHasText(Pattern.compile("Lamentamos, mas nada foi.*", Pattern.DOTALL)));

        // Verifica se a seção está visível e contém o texto esperado
        assertThat(sectionErro).isVisible();
        assertThat(sectionErro).containsText(Pattern.compile(".*Lamentamos, mas nada foi .*", Pattern.DOTALL));
        
    }

     @Test
    @DisplayName("Deve buscar por campo vazio e validar mensagem de erro ")
    void testeDeBuscaVazio() {
        // 1. Navegação
        page.navigate("https://blog.agibank.com.br/");

        // 2. Abrir Busca (Cuidado: clicar duas vezes pode fechar o campo em alguns casos)
        page.getByLabel("Search button").click();

        page.waitForTimeout(5000); // Espera para garantir que o campo de busca esteja visível

        page.getByLabel("Search button").click();

        // 3. Preencher Termo Inexistente
        // Usamos o seletor desktop para garantir que o Playwright digite no campo visível
        page.getByPlaceholder("Search...").fill(" ");

        // 4. Executar Busca
        page.getByLabel("Search button").press("Enter");
        page.waitForTimeout(5000); // Espera para garantir que os resultados da busca sejam carregados// Espera o carregamento da página de "Nenhum resultado"

        //5. Validar a mensagem de erro (REMOVIDO o locator #post-18248 que causava erro)
        
        assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("7 dicas de como ganhar dinheiro na internet sem sair de casa").setExact(true))).isVisible();
        
    }

}

