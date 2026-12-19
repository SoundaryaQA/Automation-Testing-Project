package api_testing;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import  static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
public class Test_FormParamParameter {

	
	//RestAssured.baseURI="https://jsonplaceholder.typicode.com";

	
	
	@Test
	public void factorial_FormParam()
{
		
	String fact=	given()
		.contentType("application/x-www-form-urlencoded")
		.formParam("number",5)
		
		.when()
		.post("https://qainterview.pythonanywhere.com/factorial")
		
		
		.then()
        .statusCode(200)
        .body("answer",equalTo(120))
        .log().all()
        .extract().response().asString();
System.out.println(fact);
}
}
