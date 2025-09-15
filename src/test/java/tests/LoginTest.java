package tests;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pages.LoginSection;
import pages.MainPage;
import pages.MenuSection;
import singletonSession.Session;

public class LoginTest {
    MainPage mainPage = new MainPage();
    LoginSection loginSection = new LoginSection();
    MenuSection menuSection = new MenuSection();
    @Test
    @Epic("Authentication")
    @Feature("Login")
    @Story("IMP123 Login")
    @DisplayName("Login Successfully Test")
    @Description("This test case is to verify that a user can log in successfully with valid credentials.")
    // @Link(name="jira.com/TC454545",url="https://jira.com/TC454545")
    @Severity(SeverityLevel.CRITICAL)
    // @Issue("jira.com/BUG454545")
    @BeforeEach
    public void openBrowser(){
        Session.getInstance().getBrowser().get("https://www.todoist.com/es");
    }
    @Test
    public void loginSuccessfullyTest(){
        mainPage.loginButton.click();
        loginSection.emailTextBox.setText("alcantara.minaya.jorge.l@gmail.com");
        loginSection.passwordTextBox.setText("Taller02");
        loginSection.loginButton.click();
        Assertions.assertTrue(menuSection.BuscadorButton.isControlDisplayed(),
                "ERROR! The user is not logged in");
    }
    @AfterEach
    public void closeBrowser(){
        Session.getInstance().closeSession();
    }
}
