package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProgramPage;

import java.util.Arrays;

public class ProgramTest extends BaseTest {

    @Test
    public void createProgramTest(){
        LoginPage loginPage = new LoginPage();
        ProgramPage programPage = new ProgramPage();

        loginPage.login("viptienit@gmail.com","Admin@123");
        programPage.openProgram();
        programPage.createProgram("Nghiên cứu sinh vật biển",
                "Nghiên cứu cơ bản",
                Arrays.asList(
                        "Quản lý nghiên cứu cơ bản",
                        "Quản lý nghiên cứu ứng dụng"
                ),
                "Điền biểu mẫu đánh giá");

        programPage.verifyUrlContains("program-type-form");
    }
}
