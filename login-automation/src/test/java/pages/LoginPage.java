package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Các Locator (Cần cập nhật lại id/css/xpath chính xác theo hệ thống SSO thực tế)
    // Giải thích: Đóng gói (Encapsulation) các locator thành private, 
    // giữ đúng nguyên tắc thiết kế Page Object Model và OCP (Open-Closed Principle) 
    // để dễ bảo trì nếu UI thay đổi. Các Test Script khác không truy cập trực tiếp locator.
    private By btnLoginSSO = By.id("btn-login-sso"); // Nút chuyển hướng sang SSO (nếu có trên màn Portal)
    private By txtUsername = By.id("username"); // Field nhập tài khoản
    private By txtPassword = By.id("password"); // Field nhập mật khẩu
    private By btnSubmitLogin = By.id("submit-login"); // Nút đăng nhập
    private By lblErrorMessage = By.cssSelector(".error-message"); // Lable báo lỗi do sai pass/bỏ trống

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        // Yêu cầu: KHÔNG dùng Thread.sleep()
        // Giải thích: Khởi tạo WebDriverWait theo chuẩn Explicit Wait.
        // Wait sẽ thông minh chờ đến khi thoả điều kiện (tối đa 10s), giúp test ổn định và chạy nhanh nhất có thể.
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
    }

    // --- CÁC HÀM TƯƠNG TÁC (ACTIONS) ---

    public void clickLoginSsoIfPresent() {
        // Xử lý luồng: Nếu click Login trên trang Portal điều hướng sang SSO
        try {
             WebElement ssoBtn = wait.until(ExpectedConditions.elementToBeClickable(btnLoginSSO));
             ssoBtn.click();
        } catch (Exception e) {
             // Bỏ qua nếu form login SSO hiển thị trực tiếp luôn
        }
    }

    public void enterUsername(String username) {
        // Đợi Input sẵn sàng
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(txtUsername));
        element.clear();
        element.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(txtPassword));
        element.clear();
        element.sendKeys(password);
    }

    public void clickLoginButton() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(btnSubmitLogin));
        element.click();
    }

    // Giải thích: Hàm tổng hợp các bước login giúp code Reusable ở nhiều Test cases
    public void loginToSSO(String username, String password) {
        clickLoginSsoIfPresent();
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    // Lấy thông báo lỗi
    public String getErrorMessage() {
        // Cần đảm bảo element thông báo lỗi có thực sự xuất hiện
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(lblErrorMessage));
        return element.getText();
    }
}
