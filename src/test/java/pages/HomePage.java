package pages;

import org.openqa.selenium.WebDriver;

public class HomePage extends Page{
    public final String account = "myAccount";
    public final String logins = "login";

    public HomePage(WebDriver driver) {
        super(driver);
    }
}
