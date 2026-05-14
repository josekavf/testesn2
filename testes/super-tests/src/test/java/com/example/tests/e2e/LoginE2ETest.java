package com.example.tests.e2e;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginE2ETest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeAll
    public static void setupClass() {
        // Inicializa o chromedriver automaticamente via WebDriverManager
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    public void setupTest() {
        ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless"); // Teste com modo silencioso em background
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
public void teardown() {
    if (driver != null) {
        try {
            Thread.sleep(4000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.quit();
    }
}

    @Test
    public void testLoginComSucesso() {
        // 1. Acede à página de login do front-end
        driver.get("http://localhost:5173/login");

        // 2. Aguarda os inputs aparecerem na tela, utilizando os atributos 'id' definidos no Login.tsx
        WebElement inputLogin = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login")));
        WebElement inputSenha = driver.findElement(By.id("senha"));
        WebElement btnEntrar = driver.findElement(By.cssSelector("button[type='submit']"));

        // Preenche com credenciais válidas 
        inputLogin.sendKeys("admin_teste");
        inputSenha.sendKeys("123456");

        // 3. Clica no botão de login
        btnEntrar.click();

        // 4. Valida se o utilizador foi redirecionado para a Home ("/") de acordo com o navigate("/")
        wait.until(ExpectedConditions.urlToBe("http://localhost:5173/"));
        assertTrue(driver.getCurrentUrl().endsWith("/"), "A URL deveria ser a raiz da aplicação (Home) após autenticação de sucesso.");
    }

    @Test
    public void testLoginComCredenciaisInvalidas() {
        // 1. Acede à página de login
        driver.get("http://localhost:5173/login");

        // 2. Preenche com um utilizador falso
        WebElement inputLogin = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login")));
        WebElement inputSenha = driver.findElement(By.id("senha"));
        WebElement btnEntrar = driver.findElement(By.cssSelector("button[type='submit']"));

        inputLogin.sendKeys("usuario_falso_errado");
        inputSenha.sendKeys("senha_invalida_123");

        btnEntrar.click();

        // 3. Valida que o sistema manteve o utilizador na página de login
        wait.until(ExpectedConditions.urlContains("/login"));
        assertTrue(driver.getCurrentUrl().contains("/login"), "A URL deve continuar a ser a de login pois a credencial falhou.");
        
        // 4. (Bónus) Opcionalmente valida a presença da notificação toast do "sonner"
        WebElement toastErro = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(), 'Credenciais inválidas')]")));
        assertTrue(toastErro.isDisplayed(), "A mensagem de erro do Toast deveria ser exibida na tela.");
    }
}