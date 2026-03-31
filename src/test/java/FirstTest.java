import com.microsoft.playwright.*;

public class FirstTest {
    public static void main(String[] args) {
        // Playwright start பண்ணுவது
        Playwright playwright = Playwright.create();

        // Browser திறப்பது (headless false = browser தெரியும்)
        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        // New page திறப்பது
        Page page = browser.newPage();

        // Website-க்கு போவது
        page.navigate("https://google.com");

        // Title print பண்ணுவது
        System.out.println("Title: " + page.title());

        // Browser மூடுவது
        browser.close();
        playwright.close();
    }
}