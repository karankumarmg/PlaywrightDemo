package tests;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;

public class HeadlessTest {

    Playwright playwright;
    Browser browser;
    Page page;
    LoginPage loginPage;

    @BeforeMethod
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                // true = browser தெரியாது ⚡
                new BrowserType.LaunchOptions().setHeadless(true)
        );
        page = browser.newPage();
        loginPage = new LoginPage(page);
    }

    @Test
    public void testLoginHeadless() {
        loginPage.navigate();
        loginPage.login("student", "Password123");

        Assert.assertTrue(
                loginPage.getUrl().contains("logged-in-successfully")
        );
        System.out.println("✅ Headless Test Passed! - Browser தெரியாம test ஆச்சு!");
    }

    @AfterMethod
    public void teardown() {
        browser.close();
        playwright.close();
    }
}