package tests;

import com.microsoft.playwright.*;
import org.testng.annotations.*;
import pages.LoginPage;
import utils.ExcelReader;

public class DataDrivenTest {

    Playwright playwright;
    Browser browser;
    Page page;
    LoginPage loginPage;

    // Excel-ல இருந்து data எடுப்பது
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() throws Exception {
        return ExcelReader.getLoginData("testdata/loginData.xlsx");
    }

    @BeforeMethod
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        page = browser.newPage();
        loginPage = new LoginPage(page);
    }

    // dataProvider-ல இருந்து username, password, expected தானா வரும்
    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password, String expected) {
        loginPage.navigate();
        loginPage.login(username, password);

        if (expected.equals("success")) {
            // Success ஆகணும்
            assert loginPage.getUrl().contains("logged-in-successfully")
                    : "Expected success but login failed!";
            System.out.println("✅ Success - User: " + username);

        } else {
            // Failure ஆகணும்
            assert loginPage.isErrorVisible()
                    : "Expected failure but login succeeded!";
            System.out.println("✅ Failure handled - User: " + username);
        }
    }

    @AfterMethod
    public void teardown() {
        browser.close();
        playwright.close();
    }
}