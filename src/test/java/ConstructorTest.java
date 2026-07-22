import driver.WebDriverFactory;
import io.qameta.allure.junit4.DisplayName;
import pageobject.MainPage;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class ConstructorTest {
    private WebDriver driver;
    private MainPage mainPage;

    @Before
    public void setUp() {
        driver = WebDriverFactory.getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        mainPage = new MainPage(driver);
        mainPage.open();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    public void navigateToSaucesSection() {
        mainPage.clickSaucesSection();
        assertTrue("Таб 'Соусы' должен стать активным", mainPage.isSaucesTabActive());
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    public void navigateToFillingsSection() {
        mainPage.clickFillingsSection();
        assertTrue("Таб 'Начинки' должен стать активным", mainPage.isFillingsTabActive());
    }

    @Test
    @DisplayName("Переход к разделу 'Булки'")
    public void navigateToBunsSection() {
        mainPage.clickSaucesSection(); // Переключаемся на соусы
        mainPage.clickBunsSection();   // Затем возвращаемся к булкам
        assertTrue("Таб 'Булки' должен стать активным", mainPage.isBunsTabActive());
    }
}
