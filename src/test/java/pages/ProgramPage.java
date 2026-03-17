package pages;

import base.BasePage;
import config.Constants;
import org.openqa.selenium.By;

import java.util.List;

public class ProgramPage extends BasePage {

    By btnCreate = By.xpath("//button[normalize-space()='Thêm mới']");
    By titlePopupCreate = By.xpath("//div[normalize-space()='Thêm mới']");
    By programName = By.id("name");
    By selectLoaiHinh = By.xpath("//mat-select//span[text()='Chọn loại hình']");
    By selectPhongBan = By.xpath("//app-select-search-pro//mat-select");
    By selectTieuChi = By.xpath("//mat-select[.//span[normalize-space()='Chọn loại tiêu chí']]");
    By btnSave = By.xpath("//button[normalize-space()='Lưu']");

    public void openProgram() {
        openUrl(Constants.PROGRAM_PATH);
    }

    public void createProgram(String name, String loaiHinh, List<String> phongBans, String tieuChi) {
        click(btnCreate);
        waitVisible(titlePopupCreate);
        setText(programName, name);
        selectMatOption(selectLoaiHinh, loaiHinh);
        selectMatOptions(selectPhongBan, phongBans);
        selectMatOption(selectTieuChi, tieuChi);
        click(btnSave);
    }
}