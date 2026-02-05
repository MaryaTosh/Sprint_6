import POM.PageAboutArenda;
import POM.PageForWhom;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;


public class SecondButtonOrderTest {
    private WebDriver driver;

    @BeforeEach
    void setUp() {
//        driver = new FirefoxDriver();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://qa-scooter.praktikum-services.ru");
    }
    @Test
    public void orderHeaderTest() {
        PageForWhom forWhom = new PageForWhom(driver);
        forWhom.clickOnButtonOrderHeader();
        forWhom.enterDataForWhom("Иван", "Иванов", "Просторная, 43", "Черкизовская", "89563215465");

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