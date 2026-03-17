package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;

    // Giải thích: BaseTest chịu trách nhiệm duy nhất là khởi tạo và dọn dẹp môi trường Test.
    // Việc này tuân thủ Single Responsibility Principle (SRP) trong thiết kế và SOLID.
    @BeforeMethod
    public void setUp() {
        // Khởi tạo WebDriver (Lưu ý: Selenium 4+ có thể tự động quản lý ChromeDriver)
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        // Điều hướng tới URL của web app
        driver.get("https://eco-lending-dev.finviet.com.vn/auth/login");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // Đảm bảo đóng trình duyệt sau mỗi test case để tiết kiệm bộ nhớ
        }
    }
}
