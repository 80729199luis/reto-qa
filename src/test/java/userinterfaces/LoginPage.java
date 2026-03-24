package userinterfaces;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

@DefaultUrl("https://thinking-tester-contact-list.herokuapp.com/login")
public class LoginPage extends PageObject {

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(id = "error")
    private WebElement errorMessage;

    public void ingresarEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void ingresarPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickSubmit() {
        submitButton.click();
    }

    public boolean isLogoutButtonVisible() {
        try {
            WebElement logoutButton = find(By.id("logout"));
            return logoutButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isErrorMessageVisible() {
        try {
            // Espera 2 segundos a que aparezca el mensaje
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Busca cualquier mensaje de error en la página
        try {
            // Primero intenta con id="error"
            WebElement error = find(By.id("error"));
            if (error.isDisplayed() && error.getText().length() > 0) {
                return true;
            }
        } catch (Exception e) {
            // Si no encuentra por id, busca por texto
        }

        // Busca por cualquier texto que indique error
        try {
            WebElement error = find(By.xpath("//*[contains(text(),'Incorrect')]"));
            return error.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}