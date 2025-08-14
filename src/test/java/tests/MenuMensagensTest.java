package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.cdimascio.dotenv.Dotenv;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class MenuMensagensTest {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeAll
    static void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Teste Exploratório - Menu Mensagens")
    void testarEnvioMensagens() {
        Dotenv dotenv = Dotenv.load();

        String email = dotenv.get("USERNAME_Email");
        String senha = dotenv.get("SENHA_Email");

        driver.get("https://iterasys.learnworlds.com/");

        String textoEsperado = "se reinvente";
        WebElement heading = driver.findElement(By.cssSelector("[data-element-id='heading1Large']"));
        Assertions.assertEquals(textoEsperado, heading.getText());

        driver.findElement(By.cssSelector("#menuItem5 > span")).click();

        String textoEsperado2 = "Faça login ou cadastre-se para começar a aprender";
        WebElement heading2 = driver.findElement(By.cssSelector(".js-login-full"));
        Assertions.assertEquals(textoEsperado2, heading2.getText());

        WebElement emailInput = driver.findElement(By.cssSelector(".mb-10.email-input-wrapper input"));
        emailInput.sendKeys(email);

        WebElement senhaInput = driver.findElement(By.cssSelector(".mb-20.pass-input-wrapper input"));
        senhaInput.sendKeys(senha);

        driver.findElement(By.id("submitLogin")).click();

        WebElement elemento = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#el_1600856593662_49")));
        String textoEncontrado = "Hi, José Cardoso Junior";
        Assertions.assertEquals(textoEncontrado, elemento.getText());

        WebElement menuMensagem = driver.findElement(By.cssSelector(".col.flex-item.span_2_of_12"));
        menuMensagem.click();

        WebElement campo = driver.findElement(By.id("receiver"));
        campo.sendKeys("Squad142@gmail.com");

        WebElement mensagem = driver.findElement(By.id("message"));
        mensagem.sendKeys("Olá, esta é uma mensagem de teste!");

        WebElement botaoEnviar = driver.findElement(By.cssSelector(".post-editor-tools-icon--send.learnworlds-button.learnworlds-button-solid-brand"));
        botaoEnviar.click();
    }
}