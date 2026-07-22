package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {
    private final WebDriver driver;

    // Универсальный локатор кнопки выхода
    private final By logoutButton = By.xpath("//*[text()='Выйти'] | //button[text()='Выйти'] | //*[contains(@class,'Account_button')]");
    private final By profileInfoText = By.xpath("//*[contains(text(),'персональные данные')]");

    private final By constructorButton = By.xpath("//*[text()='Конструктор'] | //p[text()='Конструктор']");
    private final By logo = By.xpath("//div[contains(@class,'header__logo')]/a");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Дождаться загрузки страницы профиля")
    public void waitForProfilePage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.urlContains("/account"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(profileInfoText));
    }

    @Step("Нажать кнопку 'Выйти'")
    public void clickLogout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(logoutButton));

        // Надежный JS-клик для SPA React
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", button);
    }

    @Step("Нажать кнопку 'Конструктор'")
    public void clickConstructor() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(constructorButton));
        try {
            button.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
        }
    }

    @Step("Нажать на логотип Stellar Burgers")
    public void clickLogo() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(logo));
        try {
            button.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
        }
    }

    @Step("Проверить отображение личного кабинета")
    public boolean isProfilePageDisplayed() {
        waitForProfilePage();
        return driver.getCurrentUrl().contains("/account");
    }
}