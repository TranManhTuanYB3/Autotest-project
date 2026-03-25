package tests;

import base.BaseTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.BaseAuthenticatedPage;
import pages.CreateAccountForOrg;
import pages.LoginPage;
import utils.ExcelHelper;
import utils.ProvinceHelper;

import java.io.File;

/**
 * Luồng nghiệp vụ: Tạo tài khoản quản trị đơn vị và cấu hình ngân sách từ dữ liệu Excel.
 * - Bắt đầu từ dòng 54, cột B=Đơn vị, C=Dự toán 2026, D=Số điện thoại, E=Đã điền hay chưa.
 * - Có thể cấu hình cột theo tên header nếu cấu trúc Excel khác.
 */
public class CreateAccountForOrgWorkflowTest extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(CreateAccountForOrgWorkflowTest.class);

    private static final String ADMIN_EMAIL = "admin@admin.com";
    private static final String ADMIN_PASSWORD = "nafosted@@##!";
    private static final String DEFAULT_PASSWORD = "Stm@2025#&";
    private static final int START_ROW = 53; // Row 54 in Excel (0-based = 53)
    private static final int COL_DON_VI = 1;     // B
    private static final int COL_DU_TOAN = 2;    // C - DỰ TOÁN 2026 ĐƯỢC TTCP GIAO
    private static final int COL_PHONE = 3;      // D - Số điện thoại
    private static final int COL_DA_DIEN = 4;    // E - Đã điền hay chưa

    private LoginPage loginPage;
    private BaseAuthenticatedPage authPage;
    private CreateAccountForOrg createAccountPage;
    private ExcelHelper excelHelper;
    private String excelPath;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage();
        authPage = new BaseAuthenticatedPage();
        createAccountPage = new CreateAccountForOrg();
        excelPath = System.getProperty("user.dir") + "/src/test/resources/excel/1. Phụ lục kèm theo CV.xls";
        File excelFile = new File(excelPath);
        if (excelFile.exists()) {
            excelHelper = new ExcelHelper(excelPath, 0);
        }
    }

    @DataProvider(name = "excelData")
    public Object[][] getExcelData() {
        excelPath = System.getProperty("user.dir") + "/src/test/resources/excel/1. Phụ lục kèm theo CV.xls";
        if (!new File(excelPath).exists()) {
            log.warn("Excel file not found: {}", excelPath);
            return new Object[][]{};
        }
        ExcelHelper helper = new ExcelHelper(excelPath, 0);
        int rowCount = helper.getRowCount();
        java.util.List<Object[]> rows = new java.util.ArrayList<>();
        for (int row = START_ROW; row <= rowCount; row++) {
            String daDien = helper.getCellData(row, COL_DA_DIEN);
            if ("ok".equalsIgnoreCase(daDien.trim())) {
                continue; // Bỏ qua dòng đã xử lý
            }
            String donVi = helper.getCellData(row, COL_DON_VI);
            if (donVi == null || donVi.trim().isEmpty()) {
                continue;
            }
            rows.add(new Object[]{row, donVi.trim(),
                    helper.getCellData(row, COL_DU_TOAN),
                    helper.getCellData(row, COL_PHONE)});
        }
        return rows.toArray(new Object[0][]);
    }

    @Test(dataProvider = "excelData")
    public void createAccountAndBudgetWorkflow(int excelRow, String donVi, String duToan, String phone) {
        log.info("Processing row {}: Don vi={}", excelRow + 1, donVi);

        String searchText = "Sở KH&CN " + donVi;
        String emailPart = ProvinceHelper.toEmailPart(donVi);
        String unitCode = ProvinceHelper.toUnitCode(donVi);
        String email = "sokhcn@" + emailPart + ".gov.vn";
        String newAdminEmail = "admin_" + emailPart + "@stm.mst.gov.vn";

        // 1. Đăng nhập Admin
        loginPage.login(ADMIN_EMAIL, ADMIN_PASSWORD);
        createAccountPage.openOrgManager();

        // 2. Tìm kiếm đơn vị
        createAccountPage.searchOrganization(searchText);
        createAccountPage.waitForResultTableLoaded();

        // 3a. Nếu không có trong bảng -> Thêm mới đơn vị
        if (!createAccountPage.isOrganizationInTable(searchText)) {
            createAccountPage.clickAddNewOrganization();
            createAccountPage.fillNewOrganizationForm(donVi, email, unitCode);
            createAccountPage.clickSave();
            createAccountPage.waitForOverlayToDisappear();
            createAccountPage.searchOrganization(searchText);
        }

        // 4. Click Xem
        createAccountPage.clickViewFirstResult();
        createAccountPage.waitForOrganizationDetailLoaded();

        // 5. Kiểm tra nút Thêm quản trị đơn vị
        if (!createAccountPage.hasThemQuanTriDonViButton()) {
            log.info("Button 'Thêm quản trị đơn vị' not found, skip to next row");
            authPage.logout();
            return;
        }

        createAccountPage.clickThemQuanTriDonVi();

        // 6. Điền form thêm tài khoản quản trị (Ảnh 3)
        createAccountPage.fillAdminAccountForm(donVi, phone, phone, DEFAULT_PASSWORD);
        createAccountPage.clickSave();

        // 7. Đăng xuất và đăng nhập tài khoản mới
        authPage.logout();
        loginPage.login(newAdminEmail, DEFAULT_PASSWORD);

        // 8. Đổi mật khẩu (Ảnh 4)
        try {
            authPage.changePasswordIfPrompt(DEFAULT_PASSWORD, DEFAULT_PASSWORD, DEFAULT_PASSWORD);
        } catch (Exception e) {
            log.debug("Change password step: {}", e.getMessage());
        }

        // 9. Đăng nhập lại với mật khẩu mới
        loginPage.login(newAdminEmail, DEFAULT_PASSWORD);

        // 10. Cấu hình ngân sách (Ảnh 6, 7)
        createAccountPage.openBudgetManager();
        createAccountPage.clickAddNewBudget();
        String budgetValue = (duToan == null || duToan.isEmpty()) ? "0" : duToan;
        createAccountPage.fillBudgetForm("2026", budgetValue);
        createAccountPage.clickSave();
        createAccountPage.waitForOverlayToDisappear();

        // 11. Cập nhật Excel - đánh dấu đã điền
        if (excelHelper != null) {
            excelHelper.setCellData(excelRow, COL_DA_DIEN, "ok");
            log.info("Marked row {} as completed in Excel", excelRow + 1);
        }

        log.info("Workflow completed for: {}", donVi);
    }
}
