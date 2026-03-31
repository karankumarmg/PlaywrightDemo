package tests;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;

public class MultiBrowserTest {

    Playwright playwright;
    Browser browser;
    Page page;
    LoginPage loginPage;

    // Browser name parameter-ஆ வரும்
    @Parameters("browserName")
    @BeforeMethod
    public void setup(String browserName) {
        playwright = Playwright.create();

        // எந்த browser என்று பொறுத்து launch பண்ணும்
        if (browserName.equalsIgnoreCase("chromium")) {
            browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );
        } else if (browserName.equalsIgnoreCase("firefox")) {
            browser = playwright.firefox().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );
        } else if (browserName.equalsIgnoreCase("webkit")) {
            browser = playwright.webkit().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );
        }

        page = browser.newPage();
        loginPage = new LoginPage(page);
    }

    @Test
    public void testValidLogin() {
        loginPage.navigate();
        loginPage.login("student", "Password123");

        Assert.assertTrue(
                loginPage.getUrl().contains("logged-in-successfully")
        );
        System.out.println("✅ Login Test Passed!");
    }

    @AfterMethod
    public void teardown() {
        browser.close();
        playwright.close();
    }
}