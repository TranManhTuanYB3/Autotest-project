package pages;

import base.BasePage;
import org.openqa.selenium.By;
import utils.WaitHelper;

public class LoginPage extends BasePage {

    private final By loginPopupTitle = By.xpath("//h2[normalize-space()='Đăng nhập']");
    private final By username = By.xpath("//input[@formcontrolname='email']");
    private final By password = By.xpath("//input[@formcontrolname='password']");
    private final By btnLogin = By.className("btn-login");
    private final By btnLoginPopup = By.xpath("//button[.//span[contains(text(),'ĐĂNG NHẬP')]]");

    public void openLoginForm() {
        click(btnLogin);
        WaitHelper.waitForVisible(loginPopupTitle);
    }

    public void login(String user, String pass){
        openLoginForm();
        setText(username, user);
        setText(password, pass);
        click(btnLoginPopup);
        new CommonPage().waitForToastAfterLogin();
    }
}
