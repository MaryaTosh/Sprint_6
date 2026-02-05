package POM;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static java.time.Duration.ofSeconds;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PageForWhom {
    private WebDriver driver;
    private WebDriverWait wait;

    public PageForWhom(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, ofSeconds(10));
    }

    public void setUsername(String username) {
        assertTrue(driver.findElement(nameField).isEnabled());
        driver.findElement(nameField).clear();
        driver.findElement(nameField).sendKeys(username);
    }

    public void setSurname(String surname) {
        assertTrue(driver.findElement(lastNameField).isEnabled());
        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(surname);
    }

    public void setAddress(String address) {
        assertTrue(driver.findElement(addressField).isEnabled());
        driver.findElement(addressField).clear();
        driver.findElement(addressField).sendKeys(address);
    }

    public void setTelephone(String telephone) {
        assertTrue(driver.findElement(telephoneField).isEnabled());
        driver.findElement(telephoneField).clear();
        driver.findElement(telephoneField).sendKeys(telephone);
    }

    public void setMetro(String stationName) {
        WebElement metroInput = wait.until(ExpectedConditions.elementToBeClickable(metro));
        metroInput.click();
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(text(), '" + stationName + "')]")
        ));
        WebElement stationElement = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space()='" + stationName + "']")
        ));
        stationElement.click();
    }

    public void clickOnButtonOrderHeader() {
        WebElement topOrderButton = wait.until(ExpectedConditions.elementToBeClickable(orderHeader));
        topOrderButton.click();
    }

    public void clickOnNext() {
        WebElement nextButton = wait.until(ExpectedConditions.elementToBeClickable(next));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nextButton);
        nextButton = wait.until(ExpectedConditions.elementToBeClickable(nextButton));

        nextButton.click();
    }

    public void enterDataForWhom(String username, String surname,String address, String stationName, String telephone){
        setUsername(username);
        setSurname(surname);
        setAddress(address);
        setTelephone(telephone);
        setMetro(stationName);
        clickOnNext();
    }
    // Кнопка "Заказать"
    private By orderHeader = By.xpath("//div[contains(@class,'Header')]//button[contains(.,'Заказать')]");
    //Поле имя на фрме регистрации
    private By nameField = By.xpath("//div[contains(@class,'Order_Form')]//input[contains(@placeholder,'Имя')]");
    //Поле фамилия на форме регистрации
    private By lastNameField = By.xpath("//div[contains(@class,'Order_Form')]//input[contains(@placeholder,'Фамилия')]");
    //Поле адрес на форме регистрации
    private By addressField = By.xpath("//div[contains(@class,'Order_Form')]//input[contains(@placeholder,'Адрес')]");
    //Поле номер телефона на форме регистрации
    private By telephoneField = By.xpath("//div[contains(@class,'Order_Form')]//input[contains(@placeholder,'Телефон')]");
    //Станция метро
    private By metro = By.xpath("//input[contains(@placeholder, 'Станция метро')]");
    //Кнопка Далее
    private By next = By.xpath("//button[contains(text(), 'Далее')] | //button[.//span[contains(text(), 'Далее')]]");
}
