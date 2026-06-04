package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {

    WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    By name = By.id("name");
    By email = By.id("email");
    By password = By.id("password");
    By registerBtn = By.xpath("//button[contains(text(),'Register')]");

    public void enterName(String uname) {
        driver.findElement(name).sendKeys(uname);
    }

    public void enterEmail(String mail) {
        driver.findElement(email).sendKeys(mail);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void clickRegister() {
        driver.findElement(registerBtn).click();
    }
}