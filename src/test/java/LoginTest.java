import com.microsoft.playwright.*;

public class LoginTest {
    public static void main(String[] args) {

        Playwright playwright = Playwright.create();

        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        Page page = browser.newPage();

        // Login page-க்கு போவது
        page.navigate("https://practicetestautomation.com/practice-test-login/");

        // Username type பண்ணுவது
        page.locator("#username").fill("student");

        // Password type பண்ணுவது
        page.locator("#password").fill("Password123");

        // Login button click பண்ணுவது
        page.locator("#submit").click();

        // Login ஆச்சா என்று URL check பண்ணுவது
        String currentUrl = page.url();
        System.out.println("Current URL: " + currentUrl);

        if (currentUrl.contains("logged-in-successfully")) {
            System.out.println("✅ Login SUCCESS!");
        } else {
            System.out.println("❌ Login FAILED!");
        }

        browser.close();
        playwright.close();
    }
}