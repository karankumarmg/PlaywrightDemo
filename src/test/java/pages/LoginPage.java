package pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    Page page;

    // Constructor
    public LoginPage(Page page) {
        this.page = page;
    }

    // Login page-க்கு போவது
    public void navigate() {
        page.navigate("https://practicetestautomation.com/practice-test-login/");
    }

    // Login பண்ணுவது
    public void login(String username, String password) {
        page.locator("#username").fill(username);
        page.locator("#password").fill(password);
        page.locator("#submit").click();
    }

    // Current URL return பண்ணுவது
    public String getUrl() {
        return page.url();
    }

    // Error message visible ஆ என்று check பண்ணுவது
    public boolean isErrorVisible() {
        return page.locator("#error").isVisible();
    }
}