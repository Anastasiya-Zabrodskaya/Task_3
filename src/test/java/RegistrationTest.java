import driver.WebDriverFactory;
import io.qameta.allure.junit4.DisplayName;
import pageobject.LoginPage;
import pageobject.RegisterPage;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class RegistrationTest {
    private WebDriver driver;
    private RegisterPage registerPage;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        driver = WebDriverFactory.getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);

        registerPage.open();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Успешная регистрация пользователя")
    public void successfulRegistration() {
        String email = "test_user_" + System.currentTimeMillis() + "@yandex.ru";
        registerPage.register("Anastasiya", email, "password123");

        assertTrue("После успешной регистрации должен отображаться переход на страницу входа",
                loginPage.isLoginButtonDisplayed());
    }

    @Test
    @DisplayName("Ошибка при вводе пароля менее 6 символов")
    public void registrationWithShortPasswordDisplaysError() {
        String email = "test_user_" + System.currentTimeMillis() + "@yandex.ru";
        registerPage.register("Anastasiya", email, "12345");

        assertTrue("Должна отображаться ошибка 'Некорректный пароль'",
                registerPage.isPasswordErrorDisplayed());
    }
}
