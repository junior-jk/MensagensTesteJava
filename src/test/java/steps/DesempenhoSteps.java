package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import config.DriverFactory;

import java.time.Duration;
import java.time.LocalTime;

public class DesempenhoSteps {

    private WebDriver driver;
    private WebDriverWait wait;
    private long tempoCarregamento;

    // Hook para iniciar driver e WebDriverWait antes de cada cenário
    @Before
    public void setup() {
        driver = DriverFactory.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Given("que acesso a URL principal da plataforma LearnWorlds")
    public void acessarPaginaInicial() {
        driver.get("https://iterasys.learnworlds.com/");
    }

    @When("a pagina for carregada")
    public void paginaCarregada() {
        long inicio = System.currentTimeMillis();

        // ** ATENÇÃO: substituir ".seletor-do-banner" por um seletor real da página que indica que carregou **
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".seletor-do-banner")));

        tempoCarregamento = System.currentTimeMillis() - inicio;
    }

    @Then("todos os elementos visuais devem aparecer em ate 3 segundos")
    public void validarTempoPaginaInicial() {
        Assert.assertTrue("Tempo de carregamento: " + tempoCarregamento + " ms", tempoCarregamento <= 3000);
    }

    @And("nao deve haver travamentos ou carregamento parcial")
    public void validarElementosPresentes() {
        // ** ATENÇÃO: substituir ".elemento-principal" por seletor real que represente elementos principais **
        boolean elementosPresentes = driver.findElements(By.cssSelector(".elemento-principal")).size() > 0;
        Assert.assertTrue("Elementos faltando na página", elementosPresentes);
    }

    @Given("que estou na plataforma LearnWorlds")
    public void estouNaPlataforma() {
        driver.get("https://iterasys.learnworlds.com/");
    }

    @When("clico em um menu principal como {string} ou {string}")
    public void clicarMenu(String menu1, String menu2) {
        long inicio = System.currentTimeMillis();

        // Tenta clicar no primeiro menu; se não achar, tenta o segundo
        boolean clicou = false;
        try {
            WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(By.linkText(menu1)));
            menu.click();
            clicou = true;
        } catch (Exception e) {
            WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(By.linkText(menu2)));
            menu.click();
            clicou = true;
        }

        if (!clicou) {
            Assert.fail("Nenhum dos menus foi clicado: " + menu1 + ", " + menu2);
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));

        tempoCarregamento = System.currentTimeMillis() - inicio;
    }

    @Then("a nova pagina deve ser exibida em no maximo 3 segundos")
    public void validarTempoMenu() {
        Assert.assertTrue("Tempo de carregamento da página: " + tempoCarregamento + " ms", tempoCarregamento <= 3000);
    }

    @And("os botoes devem estar interativos imediatamente")
    public void botoesInterativos() {
        WebElement botao = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button")));
        Assert.assertNotNull("Botões não estão interativos", botao);
    }

    @Given("que estou acessando a plataforma entre 18h e 22h")
    public void validarHorarioPico() {
        LocalTime agora = LocalTime.now();
        Assert.assertTrue("Teste deve ser executado entre 18h e 22h, horário atual: " + agora,
                agora.isAfter(LocalTime.of(18, 0)) && agora.isBefore(LocalTime.of(22, 0)));
    }

    @When("navego entre diferentes secoes")
    public void navegarSecoes() {
        long inicio = System.currentTimeMillis();

        WebElement coursesMenu = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Courses")));
        coursesMenu.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));

        tempoCarregamento = System.currentTimeMillis() - inicio;
    }

    @Then("o tempo de resposta deve permanecer abaixo de 4 segundos")
    public void validarTempoHorarioPico() {
        Assert.assertTrue("Tempo de resposta alto: " + tempoCarregamento + " ms", tempoCarregamento <= 4000);
    }

    @And("nao deve ocorrer erro de timeout ou travamento de tela")
    public void validarSemTimeout() {
        boolean carregouCorretamente = driver.findElements(By.tagName("body")).size() > 0;
        Assert.assertTrue("Erro de carregamento na página", carregouCorretamente);
    }

    @Given("que estou em um curso da plataforma LearnWorlds")
    public void abrirCurso() {
        driver.get("https://iterasys.learnworlds.com/");
    }

    @When("clico para assistir uma video aula")
    public void clicarVideo() {
        long inicio = System.currentTimeMillis();

        // ** ATENÇÃO: substituir ".botao-play" pelo seletor real do botão play no vídeo **
        WebElement botaoPlay = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".botao-play")));
        botaoPlay.click();

        // ** ATENÇÃO: substituir ".video-player" pelo seletor real do player de vídeo **
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".video-player")));

        tempoCarregamento = System.currentTimeMillis() - inicio;
    }

    @Then("o player deve iniciar o video em ate 2 segundos")
    public void validarTempoVideo() {
        Assert.assertTrue("Vídeo iniciou em " + tempoCarregamento + " ms, que é maior que 2000 ms",
                tempoCarregamento <= 2000);
    }

    @And("o video deve ser reproduzido sem travar")
    public void validarVideoSemTravamento() {
        // Pode incluir aqui validação extra se quiser, ex: verificar se player está reproduzindo
        WebElement video = driver.findElement(By.cssSelector(".video-player"));
        Assert.assertTrue("Vídeo não está visível", video.isDisplayed());
    }

    // Hook para fechar driver após cada cenário
    @After
    public void fecharBrowser() {
        DriverFactory.quitDriver();
    }
}