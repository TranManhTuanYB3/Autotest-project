package pages;

import config.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import utils.ProvinceHelper;

import java.util.List;

public class CreateAccountForOrg extends BaseAuthenticatedPage {

    private static final class FundManagerLocators {
        private static final By INPUT_SEARCH_TRIGGER =
                By.xpath("//mat-label[normalize-space()='Tìm kiếm']/ancestor::mat-form-field//input");
        private static final By INPUT_SEARCH =
                By.xpath("//input[@placeholder='Nhập tên đơn vị...']");
        private static final By BTN_ADD_NEW =
                By.xpath("//button[contains(normalize-space(),'Thêm mới')]");
        private static final By BTN_VIEW =
                By.xpath("//button[@aria-label='Xem'] | //button[.//mat-icon[contains(@class,'visibility')]] | //tr//button[1]");
        private static final By TABLE_OR_ROWS =
                By.xpath("//mat-table | //table");
    }

    private static final class OrganizationDetailLocators {
        private static final By BTN_ADD_ORG_ADMIN =
                By.xpath("//button[normalize-space()='Thêm quản trị đơn vị']");
        private static final By TITLE_INFO =
                By.xpath("//*[contains(text(),'Thông tin')]");
    }

    private static final class OrganizationFormLocators {
        private static final By DDL_ORGANIZATION_TYPE =
                By.xpath("//label[contains(normalize-space(),'Đơn vị sử dụng')]/following::mat-select[1] | //mat-select[@formcontrolname='fundType']");
        private static final By DDL_SYSTEM_LEVEL =
                By.xpath("//label[contains(normalize-space(),'Cấp hệ thống')]/following::mat-select[1]");
        private static final By TXT_ORG_NAME =
                By.xpath("//input[@formcontrolname='fundName'] | //input[@id='fundName']");
        private static final By DDL_PROVINCE =
                By.xpath("//label[contains(normalize-space(),'Tỉnh')]/following::mat-select[1] | //mat-select[@formcontrolname='provinceId']");
        private static final By TXT_EMAIL =
                By.xpath("//input[@formcontrolname='email'] | //input[@id='email']");
        private static final By TXT_CODE =
                By.xpath("//input[@formcontrolname='code'] | //input[@id='code']");
    }

    private static final class OrgAdminFormLocators {
        private static final By TITLE_ADD_NEW =
                By.xpath("//div[contains(@class,'card-title') and normalize-space()='Thêm mới']");
        private static final By TXT_USERNAME =
                By.xpath("//input[@formcontrolname='email'] | //input[@placeholder='Nhập tên đăng nhập']");
        private static final By TXT_FULL_NAME =
                By.xpath("//input[@formcontrolname='name'] | //input[@placeholder='Nhập họ và tên']");
        private static final By TXT_PHONE =
                By.xpath("//input[@formcontrolname='phone'] | //input[@placeholder='Nhập số điện thoại']");
        private static final By TXT_CITIZEN_ID =
                By.xpath("//input[@formcontrolname='citizenId'] | //input[@placeholder='Nhập cmnd/cccd']");
        private static final By TXT_PASSWORD =
                By.xpath("//input[@formcontrolname='password'] | //input[@type='password' and @placeholder='Nhập mật khẩu']");
    }

    private static final class BudgetManagerLocators {
        private static final By TXT_YEAR =
                By.xpath("//input[@formcontrolname='year'] | //input[@placeholder='Nhập năm']");
        private static final By DDL_STAT_TYPE =
                By.xpath("//label[contains(text(),'Loại thống kê')]/following::mat-select[1] | //mat-select[@formcontrolname='type']");
        private static final By TXT_BUDGET =
                By.xpath("//input[@formcontrolname='value'] | //input[@placeholder='Nhập ngân sách']");
        private static final By OPTION_BUDGET =
                By.xpath("//mat-option//span[contains(normalize-space(),'Tổng Số Tiền Cấp Trên Đã Giao')]");
    }

    private static final class CommonLocators {
        private static final By BTN_SAVE = By.xpath("//button[normalize-space()='Lưu']");
    }

    private static final String OPTION_DON_VI = "Tỉnh, thành phố trực thuộc TW";
    private static final String OPTION_CAP_HE_THONG = "Hệ thống quản lý nhiệm vụ khoa học công nghệ (TT36)";

    public void openOrgManager() {
        openUrl(Constants.FUND_MANAGER_PATH);
    }

    public void openBudgetManager() {
        openUrl(Constants.BUDGET_MANAGER_PATH);
    }

    public void searchOrganization(String searchText) {
        click(FundManagerLocators.INPUT_SEARCH_TRIGGER);
        setText(FundManagerLocators.INPUT_SEARCH, searchText);
        getElement(FundManagerLocators.INPUT_SEARCH).sendKeys(org.openqa.selenium.Keys.ENTER);
        waitForResultTableLoaded();
    }

    public void waitForResultTableLoaded() {
        waitPresence(FundManagerLocators.TABLE_OR_ROWS);
    }

    public boolean isOrganizationInTable(String orgName) {
        try {
            String escaped = orgName.replace("'", "''");
            By locator = By.xpath("//mat-table//*[contains(., '" + escaped + "')] | //table//*[contains(., '" + escaped + "')]");
            return !driver.findElements(locator).isEmpty();
        } catch (NoSuchElementException | TimeoutException | StaleElementReferenceException e) {
            return false;
        }
    }

    public void clickAddNewOrganization() {
        click(FundManagerLocators.BTN_ADD_NEW);
    }

    public void fillNewOrganizationForm(String provinceName, String email, String unitCode) {
        selectMatOption(OrganizationFormLocators.DDL_ORGANIZATION_TYPE, OPTION_DON_VI);
        try {
            selectMatOption(OrganizationFormLocators.DDL_SYSTEM_LEVEL, OPTION_CAP_HE_THONG);
        } catch (NoSuchElementException | TimeoutException ignored) {
        }
        waitVisible(OrganizationFormLocators.TXT_ORG_NAME);
        setText(OrganizationFormLocators.TXT_ORG_NAME, "Sở KH&CN " + provinceName);
        selectMatOption(OrganizationFormLocators.DDL_PROVINCE, provinceName);
        setText(OrganizationFormLocators.TXT_EMAIL, email);
        setText(OrganizationFormLocators.TXT_CODE, unitCode);
    }

    public void clickViewFirstResult() {
        try {
            List<WebElement> viewBtns = driver.findElements(By.xpath("//button[@aria-label='Xem']"));
            if (!viewBtns.isEmpty()) {
                viewBtns.get(0).click();
            } else {
                List<WebElement> rows = driver.findElements(By.xpath("//table//tr[position()>1] | //mat-table//mat-row"));
                if (!rows.isEmpty()) {
                    WebElement firstAction = rows.get(0).findElement(By.xpath(".//button[1]"));
                    firstAction.click();
                } else {
                    click(FundManagerLocators.BTN_VIEW);
                }
            }
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            click(FundManagerLocators.BTN_VIEW);
        }
        waitForOrganizationDetailLoaded();
    }

    public void waitForOrganizationDetailLoaded() {
        waitPresence(OrganizationDetailLocators.TITLE_INFO);
    }

    public boolean hasThemQuanTriDonViButton() {
        return isDisplayed(OrganizationDetailLocators.BTN_ADD_ORG_ADMIN);
    }

    public void clickThemQuanTriDonVi() {
        click(OrganizationDetailLocators.BTN_ADD_ORG_ADMIN);
        waitVisible(OrgAdminFormLocators.TITLE_ADD_NEW);
    }

    public void fillAdminAccountForm(String provinceName, String phone, String citizenId, String password) {
        waitVisible(OrgAdminFormLocators.TITLE_ADD_NEW);
        String emailPart = ProvinceHelper.toEmailPart(provinceName);
        setText(OrgAdminFormLocators.TXT_USERNAME, "admin_" + emailPart + "@stm.mst.gov.vn");
        setText(OrgAdminFormLocators.TXT_FULL_NAME, "Admin Sở KH&CN " + provinceName);
        setText(OrgAdminFormLocators.TXT_PHONE, phone);
        setText(OrgAdminFormLocators.TXT_CITIZEN_ID, citizenId);
        setText(OrgAdminFormLocators.TXT_PASSWORD, password);
    }

    public void clickSave() {
        click(CommonLocators.BTN_SAVE);
        new CommonPage().closeToastIfPresent();
    }

    public void waitForOverlayToDisappear() {
        waitOverlayGone();
    }

    public void clickAddNewBudget() {
        click(FundManagerLocators.BTN_ADD_NEW);
    }

    public void fillBudgetForm(String year, String budgetValue) {
        setText(BudgetManagerLocators.TXT_YEAR, year);
        click(BudgetManagerLocators.DDL_STAT_TYPE);
        waitVisible(BudgetManagerLocators.OPTION_BUDGET);
        click(BudgetManagerLocators.OPTION_BUDGET);
        setText(BudgetManagerLocators.TXT_BUDGET, budgetValue + "000000");
    }
}
