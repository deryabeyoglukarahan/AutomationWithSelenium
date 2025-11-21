package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Page {

    WebDriver driver;

    public Page(WebDriver driver){
        this.driver = driver;
    }

    public void elementsvisibility(String elementId){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(elementId)));
    }

    public void pressButton(String buttonId){
        driver.findElement(By.id(buttonId)).click();
    }

    public void writeField(String elementId, String emailAddress){
        driver.findElement(By.id(elementId)).sendKeys(emailAddress);
    }
}
