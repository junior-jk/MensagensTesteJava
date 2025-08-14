package tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class IdiomaMisturadoTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeAll
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://iterasys.learnworlds.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterAll
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void validarTextosMenuPrincipal() throws InterruptedException {

        // Menu Home
        WebElement elemento = driver.findElement(By.cssSelector(".lw-topbar-option-link-lbl.nowrap"));
        assertTrue(elemento.getText().contains("Home"));

        // Courses
        elemento = driver.findElement(By.id("menuItem7"));
        assertTrue(elemento.getText().contains("Courses"));

        // About me
        elemento = driver.findElement(By.id("menuItem_1592487994826_6"));
        assertTrue(elemento.getText().contains("About me"));

        // Sign in
        elemento = driver.findElement(By.id("menuItem5"));
        assertTrue(elemento.getText().contains("Sign in"));

        // Sign up
        elemento = driver.findElement(By.id("menuItem_1594985863854_2"));
        assertTrue(elemento.getText().contains("Sign up"));

        // Texto da Home
        WebElement elemento2 = driver.findElement(By.id("el_1644319413880_606"));
        Assertions.assertEquals("Take your life back", elemento2.getText());

        // Courses → verificar texto
        driver.findElement(By.id("menuItem7")).click();
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("el_1661431887260_347")));
        Assertions.assertEquals("Learn how you can do it the easy way", element.getText(), "O texto do elemento não está correto!");

        // About me → verificar texto
        driver.findElement(By.id("el_1661431910156_391")).click();
        WebElement elementoAboutme = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("el_1644925018004_567")));
        Assertions.assertTrue(elementoAboutme.getText().contains("I am Sue"));
        Assertions.assertTrue(elementoAboutme.getText().contains("your life coach"));

        // Sign in → clicar e verificar texto
        Thread.sleep(2000); // ideal substituir por wait explícito
        driver.findElement(By.cssSelector("a#menuItem5[data-interactive-link-type='openformslink']")).click();
        WebElement elementoSignIn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.js-login-full")));
        Assertions.assertEquals("Faça login ou cadastre-se para começar a aprender", elementoSignIn.getText(), "O texto do elemento não está correto!");

        // Espera o botão fechar ficar clicável e clica
        Thread.sleep(2000);
        WebElement element1 = driver.findElement(By.cssSelector("span.login-form-close.learnworlds-icon.fas.fa-times"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element1);

        // Sign up → verificar texto
        Thread.sleep(2000);
        driver.findElement(By.id("menuItem_1594985863854_2")).click();
        WebElement elementoSignUp = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".landing-form-title-social.learnworlds-heading3-normal.mb-30")));
        Assertions.assertEquals("Inscreva-se em Iterasys!", elementoSignUp.getText(), "O texto do elemento não está correto!");

        // Espera o botão fechar ficar clicável e clica
        WebElement closeButton2 = driver.findElement(By.cssSelector("span.login-form-close.learnworlds-icon.fas.fa-times"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeButton2);
    }
}
