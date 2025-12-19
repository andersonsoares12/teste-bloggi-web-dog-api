package org.example;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Dog API")
@Feature("Validação de Endpoints Dog CEO")
public class DogApiTest {

    private static Playwright playwright;
    private static APIRequestContext request;
    private static final ObjectMapper mapper = new ObjectMapper();

    @BeforeAll
    static void setup() {
        playwright = Playwright.create();
        
        // CORREÇÃO: Adicionada a barra '/' ao final de 'api'
        request = playwright.request().newContext(new APIRequest.NewContextOptions()
            .setBaseURL("https://dog.ceo/api/")); 
    }

    @AfterAll
    static void tearDown() {
        if (request != null) request.dispose();
        if (playwright != null) playwright.close();
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @Story("Listar Raças")
    @Description("Valida se a lista de todas as raças é retornada com sucesso")
    @DisplayName("GET /breeds/list/all")
    void testListAllBreeds() throws IOException {
        // CORREÇÃO: Sem a barra inicial para concatenar com a pasta api/
        APIResponse response = request.get("breeds/list/all"); 
        
        assertEquals(200, response.status(), "Deveria retornar 200. URL acessada: " + response.url());
        
        JsonNode json = mapper.readTree(response.body());
        assertEquals("success", json.get("status").asText());
        assertTrue(json.get("message").has("bulldog"), "A raça bulldog deve existir no retorno");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Imagens por Raça")
    @Description("Valida o retorno de imagens para uma raça específica")
    @DisplayName("GET /breed/hound/images")
    void testGetBreedImages() throws IOException {
        // CORREÇÃO: Sem a barra inicial
        APIResponse response = request.get("breed/hound/images"); 
        
        assertEquals(200, response.status(), "Deveria retornar 200. URL acessada: " + response.url());
        
        JsonNode json = mapper.readTree(response.body());
        assertFalse(json.get("message").isEmpty(), "O array de imagens não deve estar vazio");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Imagem Aleatória")
    @Description("Garante que a API entrega uma URL de imagem válida")
    @DisplayName("GET /breeds/image/random")
    void testGetRandomImage() throws IOException {
        // CORREÇÃO: Sem a barra inicial
        APIResponse response = request.get("breeds/image/random"); 
        
        assertEquals(200, response.status(), "Deveria retornar 200. URL acessada: " + response.url());
        
        JsonNode json = mapper.readTree(response.body());
        String imageUrl = json.get("message").asText();
        
        assertTrue(imageUrl.startsWith("https://"), "A URL deve ser segura (https)");
        assertTrue(imageUrl.toLowerCase().matches(".*\\.(jpg|jpeg|png)$"), "Deve ser uma extensão de imagem válida");
    }
}