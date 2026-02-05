import POM.ManePage;
import POM.PageAboutArenda;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import POM.PageForWhom;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class HeaderButtonOrderTest {
    private WebDriver driver;
    private WebDriverWait wait;


    @BeforeEach
    void setUp() {
//        driver = new FirefoxDriver();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://qa-scooter.praktikum-services.ru");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void orderHeaderTest() {
        ManePage manePage = new ManePage(driver);
        manePage.acceptCookiesIfPresent();

        WebElement topOrderButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[normalize-space() = 'Заказать'])[2]")));
        topOrderButton.click();

        PageForWhom forWhom = new PageForWhom(driver);
        forWhom.enterDataForWhom("Мария", "Тестовая", "Мира 5", "Тульская", "89560315465");

        PageAboutArenda aboutArenda = new PageAboutArenda(driver);
        aboutArenda.enterDataAboutArenda();
        aboutArenda.checkOrderApproved();
    }

    @AfterEach
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}