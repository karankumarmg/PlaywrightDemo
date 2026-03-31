package tests;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AssertionTest {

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
    public void testAssertions() {
        page.navigate("https://practicetestautomation.com/practice-test-login/");

        // 1. Title check
        Assert.assertEquals(page.title(), "Test Login | Practice Test Automation");
        System.out.println("✅ Title correct!");

        // 2. URL check
        assertThat(page).hasURL("https://practicetestautomation.com/practice-test-login/");
        System.out.println("✅ URL correct!");

        // 3. Username field visible ஆ என்று check
        assertThat(page.locator("#username")).isVisible();
        System.out.println("✅ Username field visible!");

        // 4. Submit button enable ஆ என்று check
        assertThat(page.locator("#submit")).isEnabled();
        System.out.println("✅ Submit button enabled!");

        // Login பண்ணுவோம்
        page.locator("#username").fill("student");
        page.locator("#password").fill("Password123");
        page.locator("#submit").click();

        // 5. Login ஆன பிறகு URL check
        assertThat(page).hasURL("https://practicetestautomation.com/logged-in-successfully/");
        System.out.println("✅ Login URL correct!");

        // 6. Success message check
        assertThat(page.locator("h1")).hasText("Logged In Successfully");
        System.out.println("✅ Success message correct!");
    }

    @AfterMethod
    public void teardown() {
        browser.close();
        playwright.close();
    }
}