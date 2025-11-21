package pages;

import org.openqa.selenium.WebDriver;

public class LoginPage extends Page{
    public final String emailAddres = "txtUserName";
    public final String password = "txtPassword";
    public final String loginbtn = "btnLogin";

    public LoginPage(WebDriver driver) {
        super(driver);
    }
}
