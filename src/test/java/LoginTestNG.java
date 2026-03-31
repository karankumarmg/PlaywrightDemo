import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoginTestNG {

    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeMethod
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        page = browser.newPage();
    }

    @Test
    public void testValidLogin() {
        page.navigate("https://practicetestautomation.com/practice-test-login/");
        page.locator("#username").fill("student");
        page.locator("#password").fill("Password123");
        page.locator("#submit").click();

        // URL check பண்ணுவது
        Assert.assertTrue(
                page.url().contains("logged-in-successfully"),
                "Login failed!"
        );
        System.out.println("✅ Valid Login Test Passed!");
    }

    @Test
    public void testInvalidLogin() {
        page.navigate("https://practicetestautomation.com/practice-test-login/");
        page.locator("#username").fill("wronguser");
        page.locator("#password").fill("wrongpass");
        page.locator("#submit").click();

        // Error message வருதா என்று check பண்ணுவது
        Assert.assertTrue(
                page.locator("#error").isVisible(),
                "Error message not shown!"
        );
        System.out.println("✅ Invalid Login Test Passed!");
    }

    @AfterMethod
    public void teardown() {
        browser.close();
        playwright.close();
    }
}