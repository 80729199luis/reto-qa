package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import net.thucydides.core.annotations.Managed;
import userinterfaces.LoginPage;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginStepDefinitions {

    @Managed
    WebDriver driver;

    LoginPage loginPage;

    @Given("el usuario navega a la página de login")
    public void elUsuarioNavegaALaPaginaDeLogin() {
        System.setProperty("webdriver.chrome.driver",
                "C:/Users/lagun/Downloads/chromedriver-win64/chromedriver-win64/chromedriver.exe");
        loginPage.open();
    }

    @When("el usuario ingresa el email {string}")
    public void elUsuarioIngresaElEmail(String email) {
        loginPage.ingresarEmail(email);
    }

    @When("el usuario ingresa el password {string}")
    public void elUsuarioIngresaElPassword(String password) {
        loginPage.ingresarPassword(password);
    }

    @When("el usuario hace clic en el botón Submit")
    public void elUsuarioHaceClicEnElBotonSubmit() {
        loginPage.clickSubmit();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @When("el usuario deja el email vacío")
    public void elUsuarioDejaElEmailVacio() {
        loginPage.ingresarEmail("");
    }

    @When("el usuario deja el password vacío")
    public void elUsuarioDejaElPasswordVacio() {
        loginPage.ingresarPassword("");
    }

    @Then("el usuario debería ser redirigido a la página de contactos")
    public void elUsuarioDeberiaSerRedirigidoALaPaginaDeContactos() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        assertThat(driver.getCurrentUrl()).contains("contactList");
    }

    @Then("el usuario debería ver el botón de Logout")
    public void elUsuarioDeberiaVerElBotonDeLogout() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        assertThat(loginPage.isLogoutButtonVisible()).isTrue();
    }

    @Then("el usuario debería ver un mensaje de error")
    public void elUsuarioDeberiaVerError() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Busca directamente en el driver cualquier elemento con texto de error
        String pageSource = driver.getPageSource();
        boolean hasError = pageSource.contains("Incorrect") ||
                pageSource.contains("required") ||
                pageSource.contains("error");

        assertThat(hasError).isTrue();
    }

    @Then("el usuario NO debería ser redirigido")
    public void elUsuarioNoDeberiaSerRedirigido() {
        assertThat(driver.getCurrentUrl()).contains("login");
    }
}