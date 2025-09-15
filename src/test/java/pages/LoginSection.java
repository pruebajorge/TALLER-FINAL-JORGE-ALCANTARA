package pages;

import control.Button;
import control.TextBox;
import org.openqa.selenium.By;

public class LoginSection {

public TextBox emailTextBox = new TextBox(By.id("element-0") ,"[Email] textbox in login section");
public TextBox passwordTextBox = new TextBox(By.id("element-2") ,"[password] textbox in login section");
public Button loginButton = new Button(By.xpath("//button[contains(.,'Iniciar sesión')]"),"[login] button in login section");
}
