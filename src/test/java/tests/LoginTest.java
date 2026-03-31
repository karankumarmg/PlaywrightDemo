package tests;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import java.nio.file.Paths;

public class LoginTest {

    Playwright playwright;
    Browser browser;
    Page page;
    LoginPage loginPage;

    @BeforeMethod
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        page = browser.newPage();
        loginPage = new LoginPage(page);
    }

    @Test
    public void testValidLogin() {
        loginPage.navigate();
        loginPage.login("student", "Password123");

        // Screenshot எடுப்பது
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/validLogin.png")));

        Assert.assertTrue(
                loginPage.getUrl().contains("logged-in-successfully"),
                "Login failed!"
        );
        System.out.println("✅ Valid Login Test Passed!");
    }

    @Test
    public void testInvalidLogin() {
        loginPage.navigate();
        loginPage.login("wronguser", "wrongpass");

        // Screenshot எடுப்பது
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/invalidLogin.png")));

        Assert.assertTrue(
                loginPage.isErrorVisible(),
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