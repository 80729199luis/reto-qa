package stepdefinitions.apisteps;

import io.cucumber.java.es.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Assert;

import java.util.HashMap;
import java.util.Map;

public class ApiStepDefinitions {

    private Response response;
    private String authToken;

    //  credenciales las mismas que uso en UI//
    private String email = "laguniq@hotmail.com";
    private String password = "80729199luis";

    @Dado("que me autentico con credenciales válidas")
    public void queMeAutenticoConCredencialesValidas() {
        RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";

        Map<String, String> credentials = new HashMap<>();
        credentials.put("email", email);
        credentials.put("password", password);

        response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(credentials)
                .when()
                .post("/users/login");

        authToken = response.jsonPath().getString("token");

        System.out.println(" Login exitoso. Token obtenido: " + authToken);
        System.out.println(" Código de respuesta login: " + response.getStatusCode());

        // aquí  verifico que el login fue exitoso
        Assert.assertEquals(200, response.statusCode());
        Assert.assertNotNull("El token no debe ser null", authToken);
    }

    @Cuando("solicito la lista de contactos")
    public void solicitoLaListaDeContactos() {
        response = RestAssured
                .given()
                .header("Authorization", "Bearer " + authToken)
                .when()
                .get("/contacts");

        System.out.println(" Código de respuesta contactos: " + response.getStatusCode());
    }

    @Entonces("el código de respuesta debe ser {int}")
    public void elCodigoDeRespuestaDebeSer(int statusCode) {
        Assert.assertEquals(statusCode, response.statusCode());
        System.out.println(" Código de respuesta correcto: " + statusCode);
    }
}