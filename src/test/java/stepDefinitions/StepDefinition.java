package stepDefinitions;
import static io.restassured.RestAssured.given;
import static org.junit.Assert.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.ResponseSpecification;
import resources.APIResourcesENUM;
import resources.TestDataBuild;
import resources.UtilsReuseablemethods;
import POJO.AddPlace;
import POJO.Location;

public class StepDefinition  extends UtilsReuseablemethods {
	
	ResponseSpecification resspec;
	RequestSpecification res;
	Response response;
	TestDataBuild data= new TestDataBuild();
	static String place_id;
	
	
	@Given("Add Place Payload with {string}  {string} {string}")
	public void add_place_payload_with(String name, String language, String address) throws IOException {
		
		resspec =new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		res= given().spec(requestspecifications())
		.body(data.addPlacePayLoad(name, language, address));
	}

	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resource, String method) {
		
		APIResourcesENUM resourceapi=APIResourcesENUM.valueOf(resource);
	    System.out.println(resourceapi.getResources());
		if(method.equalsIgnoreCase("POST"))
		{
			response =res.when().post(resourceapi.getResources());
		}
		else if(method.equalsIgnoreCase("Get"))
		{
			response =res.when().get(resourceapi.getResources());
		}
		
		
				
				
		//.then().spec(resspec).extract().response();

	}

	@Then("API call is success with status code {int}")
	public void api_call_is_success_with_status_code(Integer int1) {
		assertEquals(response.getStatusCode(),200);
		
		
	}

	@Then("{string} in response body is {string}")
	public void in_response_body_is(String keyValue, String Expectedvalue) {
	
		
		
		 assertEquals(getJsonPath(response, keyValue), Expectedvalue);
		
	}
	
	@Then("Verify place_id created maps to {string}  in {string}")
	public void verify_place_id_created_maps_to_in(String expectedName, String resource) throws IOException {
	    // Write code here that turns the phrase above into concrete actions
		place_id= getJsonPath(response, "place_id");
		res= given().spec(requestspecifications())
				.queryParam("place_id", place_id);
		
		user_calls_with_http_request(resource, "Get");
		String actuaNname= getJsonPath(response, "name");
		assertEquals(actuaNname,expectedName);
	}
	
	@Given("DeletePlace Payload")
	public void delete_place_payload() throws IOException {
	    // Write code here that turns the phrase above into concrete actions
		res =given().spec(requestspecifications()).body(data.deleteplacepayload(place_id));
	}
	
}
