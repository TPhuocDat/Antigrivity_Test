package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    // Giải thích: Tách biệt logic Test (Assertion - Asserts) và logic tương tác UI (Nằm tại Page Object).
    // Tuân thủ SRP. Lớp LoginTest chỉ có 1 trách nhiệm là xác minh tính đúng đắn của tính năng.

    @Test
    public void testLoginSuccessful() {
        LoginPage loginPage = new LoginPage(driver);
        
        // Nhập đúng tài khoản đã cung cấp
        // Account: 0932438743 / Abc@1234
        loginPage.loginToSSO("0932438743", "Abc@1234");
        
        // --- Xác minh login thành công ---
        // Ghi chú: Có thể thêm assert Title trang, URL chuyển hướng, 
        // hoặc đợi element thuộc màn hình Dashboard
        String expectedUrlContains = "dashboard"; // Giả sử điều hướng vào dashboard
        
        // Assert dựa trên URL thay đổi sau khi Login SSO để tránh flakiness
        Assert.assertTrue(driver.getCurrentUrl().contains(expectedUrlContains), 
                "Đăng nhập không thành công / Không chuyển hướng về hệ thống chính.");
    }

    @Test
    public void testLoginWithInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        
        // Nhập tài khoản đúng và password sai
        loginPage.loginToSSO("0932438743", "WrongPass123!");
        
        // Lấy error message thông qua explicitly wait bên LoginPage
        String errorMessage = loginPage.getErrorMessage();
        
        // Xác minh Validation / Error message có hiển thị
        Assert.assertFalse(errorMessage.isEmpty(), "Thông báo lỗi không xuất hiện.");
        Assert.assertTrue(errorMessage.contains("sai mật khẩu") 
                          || errorMessage.contains("không hợp lệ") 
                          || errorMessage.toLowerCase().contains("invalid"), 
                          "Nội dung thông báo lỗi chưa chuẩn: " + errorMessage);
    }

    @Test
    public void testLoginWithEmptyFields() {
        LoginPage loginPage = new LoginPage(driver);
        
        // Bỏ trống cả 2 field (hoặc 1 trong 2)
        loginPage.loginToSSO("", "");
        
        // Lấy error message bắt buộc nhập field (required message)
        String errorMessage = loginPage.getErrorMessage();
        
        Assert.assertFalse(errorMessage.isEmpty(), "Không hiển thị cảnh báo khi bỏ trống field.");
        Assert.assertTrue(errorMessage.contains("không được để trống") 
                          || errorMessage.toLowerCase().contains("required"), 
                          "Nội dung thông báo lỗi khi bỏ trống không đúng chuẩn: " + errorMessage);
    }
}
