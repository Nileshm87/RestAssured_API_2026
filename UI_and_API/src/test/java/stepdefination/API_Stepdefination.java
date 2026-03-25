package stepdefination;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;
import pom_pages.commonpage;
import utility.TestContext;

public class API_Stepdefination
{
	RequestSpecification request;
	Response response;
	String token;
//	Map<String, String> queryParams = new HashMap<>();
//	Map<String, String> getheader = new HashMap<>();
	TestContext context = new TestContext();


@Given("Post API endpoint is available for the service: {string}")
public void post_api_endpoint_is_available_for_the_service(String Auth2Config2) 
{
	RestAssured.baseURI=Auth2Config2;
	request=RestAssured.given();
}
@Given("Get API endpoint is available for the service: {string}")
public void get_api_endpoint_is_available_for_the_service(String Auth2Config2) 
{
	RestAssured.baseURI=Auth2Config2;
	request=RestAssured.given();
}

@Given("Query parameters for the service {string} are constructed using the below details")
public void query_parameters_for_the_service_are_constructed_using_the_below_details(String string, io.cucumber.datatable.DataTable dataTable)
{
	 Map<String, String> map_paramter = dataTable.asMap(String.class, String.class);

	    // ✅ Basic Auth
	    String clientId = map_paramter.get("client_id");
	    String clientSecret = map_paramter.get("client_secret");
	    String Content_Type_value = map_paramter.get("Content-Type");
	    String grant_type_value = map_paramter.get("grant_type");
	    
	    request.auth().preemptive().basic(clientId, clientSecret);

	    // ✅ Content-Type
	    
	    request.param("Content-Type",Content_Type_value);
	
         //grant type
	    request.param("grant_type",grant_type_value);
}
@When("a POST request is made to the service with endpoints {string}")
public void a_post_request_is_made_to_the_service_with_endpoints(String Auth_endpoints)
{

	response=request.post(Auth_endpoints);
	
	System.out.print(response.asPrettyString());
	
}
@When("Post status code of the response equals {int}")
public void post_status_code_of_the_response_equals(int expectedstatuscode) 
{
	
	Assert.assertEquals(expectedstatuscode,response.statusCode());
}


@When("copy the accesstoken")
public void copy_the_accesstoken()
{
    token=response.jsonPath().getString("access_token");
}


@Given("Header section")
public void header_section(io.cucumber.datatable.DataTable dataTable)
{
	Map<String, String> getheader = dataTable.asMap(String.class, String.class);
	  
	    String Content_Type_value = getheader.get("Content-Type");
	    String authorization_value = getheader.get("Authorization");
	    
	    
	    //content type
	    request.header("Content-Type",Content_Type_value);
		
        //authorization
	    request.header("Authorization",authorization_value + " " + token);
	    //or
	     // request.header("Authorization","Bearer "+token);
	    
}
@When("Get request is made to the service with endpoints {string}")
public void get_request_is_made_to_the_service_with_endpoints(String Auth_endpoints_get) 
{
	
	response=request.get(Auth_endpoints_get);
	System.out.print(response.asPrettyString());
}
@Then("get status code of the response equals {int}")
public void get_status_code_of_the_response_equals(int expectedstatuscode)
{
	System.out.print(response.asPrettyString());
	Assert.assertEquals(expectedstatuscode,response.statusCode());
	
	
	  JsonPath jsonpath=response.jsonPath();
	 String actual=jsonpath.getString("addresses[1].admin_area_2");
	 System.out.println("actual="+actual);
	 
	 
}

@Then("verfiy get response value with UI value")
public void verfiy_get_response_value_with_ui_value(io.cucumber.datatable.DataTable dataTable) 
{

	List<List<String>> data = dataTable.asLists();

    String jsonPath = data.get(0).get(0);
    String uiVariable = data.get(0).get(1);

    // 🔹 Get value from API response dynamically
    String apiValue = response.jsonPath().getString(jsonPath);

    // 🔹 Get value from UI dynamically
    String uiValue = (String) context.getValue(uiVariable);;

    System.out.println("API VALUE : " + apiValue);
    System.out.println("UI VALUE  : " + uiValue);

    Assert.assertEquals("API and UI values are not matching!", apiValue, uiValue);
    
}

}


