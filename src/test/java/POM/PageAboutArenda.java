package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PageAboutArenda {
    private WebDriver driver;
    private WebDriverWait wait;
public PageAboutArenda (WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
}

    private By when = By.xpath("//input[contains(@placeholder, 'Когда')] | //div[@contenteditable and contains(@aria-label, 'дата')]");
    //Поле срок аренды
    private By howLong = By.xpath("//div[contains(@class,'Dropdown-control')]");
    //Цвет самоката чекбокс черный
    private By black = By.xpath("//div[contains(@class,'Order_Checkboxes')]//input[contains(@id,'black')]");
    //Кнопка Заказать на странице Про аренду
    private By orderFinal = By.xpath("//div[contains(@class,'Order_Buttons')]//button[contains(.,'Заказать')]");
    //Кнопка Да
    private By yes = By.xpath("//button[text()='Да']");

    public void setData() {
        WebElement dateField = wait.until(ExpectedConditions.elementToBeClickable(when));
        dateField.click();
        WebElement nextMonthButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.className("react-datepicker__navigation--next")
        ));
        nextMonthButton.click();  // на февраль
        WebElement day5 = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class, 'react-datepicker__day') and text()='5']")
        ));
        day5.click();
    }

    public void setColor() {
        driver.findElement(black).click();
    }

    public void setHowLong() {
        driver.findElement(howLong).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'Dropdown-option')]")
        )).click();
    }

    public void clickOnOrderButtonFinish() {
        driver.findElement(orderFinal).click();
    }

    public void clickOnYesButton() {
        driver.findElement(yes).click();
    }

    public void checkOrderApproved() {
        WebElement orderSuccessModal = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'Order_Modal')]")
                )
        );

        String modalText = orderSuccessModal.getText();
        assertTrue(
                modalText.contains("Заказ оформлен") || modalText.contains("Номер заказа"),
                "Не найдено сообщение об успешном создании заказа"
        );
    }
    public void enterDataAboutArenda() {
        setData();
        setHowLong();
        setColor();
        clickOnOrderButtonFinish();
        clickOnYesButton();
    }
}
