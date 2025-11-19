import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginTests {

    WebDriver driver;

    @BeforeEach
    void setup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize(); //ChromeDriver tüm ekranı kaplasın.
    }

    @Test
    void hepsiburadaLoginTest(){
        driver.get("https://www.hepsiburada.com");

        driver.findElement(By.id("myAccount")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login"))).click();

        //driver.findElement(By.id("txtUserName")).sendKeys("seleniumOtomasyonu@gmail.com");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txtUserName"))).sendKeys("seleniumOtomasyonu@gmail.com");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txtPassword"))).sendKeys("testsifre");

        driver.findElement(By.id("btnLogin")).click();
    }

    @AfterEach
    void tearDown(){
        driver.close();
    }
}
