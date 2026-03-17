package pages;

import base.BasePage;
import org.openqa.selenium.By;
import utils.WaitHelper;

public class LoginPage extends BasePage {

    By username = By.xpath("//input[@formcontrolname='email']");
    By password = By.xpath("//input[@formcontrolname='password']");
    By btnLogin = By.className("btn-login");
    By btnLoginPopup = By.xpath("//button[.//span[contains(text(),'ĐĂNG NHẬP')]]");

    public void login(String user, String pass){
        click(btnLogin);

        setText(username, user);

        setText(password, pass);

        click(btnLoginPopup);
    }
}
