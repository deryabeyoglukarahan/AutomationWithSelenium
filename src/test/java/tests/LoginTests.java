package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.HomePage;
import pages.LoginPage;

import java.time.Duration;

public class LoginTests {

    private WebDriver driver;
    private HomePage homePage;
    private LoginPage loginPage;

    @BeforeEach
    void setup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize(); //ChromeDriver tüm ekranı kaplasın.
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
    }

    @Test
    void hepsiburadaLoginTest(){
        driver.get("https://www.hepsiburada.com");

        homePage.elementsvisibility(homePage.account);
        homePage.pressButton(homePage.account);
        homePage.elementsvisibility(homePage.logins);
        homePage.pressButton(homePage.logins);

        loginPage.elementsvisibility(loginPage.emailAddres);
        loginPage.writeField(loginPage.emailAddres, "seleniumOtomasyonu@gmail.com");
        loginPage.elementsvisibility(loginPage.password);
        loginPage.writeField(loginPage.password, "testsifre");
        loginPage.elementsvisibility(loginPage.loginbtn);
        loginPage.pressButton(loginPage.loginbtn);
    }

    @AfterEach
    void tearDown(){
        driver.close();
    }
}
