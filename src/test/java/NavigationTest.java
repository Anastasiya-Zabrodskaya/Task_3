import client.UserClient;
import driver.WebDriverFactory;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import pageobject.LoginPage;
import pageobject.MainPage;
import pageobject.ProfilePage;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class NavigationTest {
    private WebDriver driver;
    private UserClient userClient;
    private String accessToken;
    private String email;
    private String password;

    private MainPage mainPage;
    private LoginPage loginPage;
    private ProfilePage profilePage;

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
        profilePage = new ProfilePage(driver);

        // Вход через UI
        loginPage.open();
        loginPage.login(email, password);
        assertTrue("Авторизация не прошла", loginPage.isLoginSuccessful());

        sleep(1000);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        if (accessToken != null) {
            try {
                userClient.deleteUser(accessToken);
            } catch (Exception ignored) {
            }
        }
    }

    private void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {
        }
    }

    @Test
    @DisplayName("Переход в личный кабинет по клику на 'Личный Кабинет'")
    public void goToPersonalAccount() {
        mainPage.clickPersonalAccountButton();
        assertTrue("Должен отображаться личный кабинет", profilePage.isProfilePageDisplayed());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на 'Конструктор'")
    public void goToConstructorFromProfile() {
        mainPage.clickPersonalAccountButton();
        profilePage.waitForProfilePage();
        profilePage.clickConstructor();
        assertTrue("После перехода должен отображаться конструктор", mainPage.isBunsTabActive());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на логотип Stellar Burgers")
    public void goToConstructorViaLogo() {
        mainPage.clickPersonalAccountButton();
        profilePage.waitForProfilePage();
        profilePage.clickLogo();
        assertTrue("После клика на логотип должен отображаться конструктор", mainPage.isBunsTabActive());
    }

    @Test
    @DisplayName("Выход из аккаунта по кнопке 'Выйти' в личном кабинете")
    public void logoutFromProfile() {
        mainPage.clickPersonalAccountButton();
        profilePage.waitForProfilePage();
        sleep(1000); // Небольшая пауза перед кликом по 'Выйти'
        profilePage.clickLogout();
        assertTrue("После выхода должен отображаться экран входа", loginPage.isLoginButtonDisplayed());
    }
}