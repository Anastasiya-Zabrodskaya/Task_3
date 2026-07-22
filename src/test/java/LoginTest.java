import client.UserClient;
import driver.WebDriverFactory;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import pageobject.ForgotPasswordPage;
import pageobject.MainPage;
import pageobject.RegisterPage;
import pageobject.LoginPage;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class LoginTest {
    private WebDriver driver;
    private UserClient userClient;
    private String accessToken;
    private String email;
    private String password;

    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private ForgotPasswordPage forgotPasswordPage;

    @Before
    public void setUp() {
        userClient = new UserClient();
        email = "user_" + System.currentTimeMillis() + "@yandex.ru";
        password = "password123";

        ValidatableResponse response = userClient.createUser(email, password, "Anastasiya");
        accessToken = response.extract().path("accessToken");

        driver = WebDriverFactory.getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        userClient.deleteUser(accessToken);
    }

    @Test
    @DisplayName("Вход по кнопке 'Войти в аккаунт' на главной")
    public void loginFromMainPageButton() {
        mainPage.open();
        mainPage.clickLoginAccountButton();
        loginPage.login(email, password);

        assertTrue("После входа должна быть видна кнопка 'Оформить заказ'", loginPage.isLoginSuccessful());
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    public void loginFromPersonalAccountButton() {
        mainPage.open();
        mainPage.clickPersonalAccountButton();
        loginPage.login(email, password);

        assertTrue("Вход должен успешно выполняться", loginPage.isLoginSuccessful());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void loginFromRegisterPageLink() {
        registerPage.open();
        registerPage.clickLoginLink();
        loginPage.login(email, password);

        assertTrue("Вход из формы регистрации должен быть успешным", loginPage.isLoginSuccessful());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void loginFromForgotPasswordPageLink() {
        forgotPasswordPage.open();
        forgotPasswordPage.clickLoginLink();
        loginPage.login(email, password);

        assertTrue("Вход из формы восстановления пароля должен быть успешным", loginPage.isLoginSuccessful());
    }
}
