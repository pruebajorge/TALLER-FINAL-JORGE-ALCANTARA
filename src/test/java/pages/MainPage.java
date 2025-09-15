package pages;

import control.Button;
import org.openqa.selenium.By;

public class MainPage {

public Button loginButton = new Button(By.xpath("//a[contains(@href,'app.todoist.com/auth/login')]"),"[login] button in Main Page");
}
