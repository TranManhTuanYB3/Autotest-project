package pages;

import base.BasePage;
import org.openqa.selenium.By;
import utils.WaitHelper;

public class BaseAuthenticatedPage extends BasePage {

    private static final class HeaderLocators {
        private static final By USER_MENU_BTN =
                By.cssSelector(".header-button button, button[aria-label='User menu'], .user-menu button");
        private static final By BTN_LOGOUT =
                By.xpath("//button[normalize-space()='Đăng xuất']");
        private static final By BTN_PROFILE =
                By.xpath("//button[contains(normalize-space(),'Thông tin cá nhân') or contains(normalize-space(),'Tài khoản')]");
    }

    private static final class ChangePasswordLocators {
        private static final By FORM_TITLE =
                By.xpath("//div[normalize-space()='Thay đổi mật khẩu']");
        private static final By INPUT_OLD_PASSWORD =
                By.xpath("//input[@placeholder='Nhập mật khẩu cũ']");
        private static final By INPUT_NEW_PASSWORD =
                By.xpath("//input[@placeholder='Nhập mật khẩu mới']");
        private static final By INPUT_CONFIRM_PASSWORD =
                By.xpath("//input[@placeholder='Xác nhận lại mật khẩu']");
        private static final By BTN_UPDATE =
                By.xpath("//button[.//span[normalize-space()='Cập nhật']] | //button[normalize-space()='Cập nhật']");
    }

    public void openUserMenu() {
        click(HeaderLocators.USER_MENU_BTN);
    }

    public void goToProfile() {
        openUserMenu();
        WaitHelper.waitForClickable(HeaderLocators.BTN_PROFILE);
        click(HeaderLocators.BTN_PROFILE);
    }

    public void logout() {
        openUserMenu();
        WaitHelper.waitForClickable(HeaderLocators.BTN_LOGOUT);
        click(HeaderLocators.BTN_LOGOUT);
    }

    public boolean changePasswordIfPrompt(String oldPass, String newPass, String confirmPass) {
        if (!isDisplayed(ChangePasswordLocators.FORM_TITLE)) {
            return false;
        }
        setText(ChangePasswordLocators.INPUT_OLD_PASSWORD, oldPass);
        setText(ChangePasswordLocators.INPUT_NEW_PASSWORD, newPass);
        setText(ChangePasswordLocators.INPUT_CONFIRM_PASSWORD, confirmPass);
        click(ChangePasswordLocators.BTN_UPDATE);
        return true;
    }
}
