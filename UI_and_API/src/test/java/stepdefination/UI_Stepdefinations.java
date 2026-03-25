package stepdefination;

import java.util.List;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pom_pages.commonpage;
import utility.BaseClass;
import utility.TestContext;

public class UI_Stepdefinations extends BaseClass {
	TestContext context = new TestContext();

	@Given("open url {string}")
	public void open_url(String url) {
		commonpage cp = new commonpage(driver);
		cp.setURL(url);
	}

	@And("Enter user name and password")
	public void enter_user_name_and_password() {
		commonpage cp = new commonpage(driver);
		cp.setCredentials();

	}

	@And("click on login button")
	public void click_on_login_button() {
		commonpage cp = new commonpage(driver);
		cp.buttonclick();
	}

	@And("verify {string} is available on home page")
	public void verify_is_available_on_home_page(String string) throws InterruptedException {
		commonpage cp = new commonpage(driver);
		cp.verifynname();
	}

	@Then("store value of admin in variable {string}")
	public void store_value_of_admin_in_variable(String varName) throws InterruptedException {

		commonpage cp = new commonpage(driver);
		String adminvalue = cp.verifynname1(varName);
		context.setValue(varName, adminvalue);

	}

	@Then("enter userename as")
	public void enter_userename_as(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
		commonpage cp = new commonpage(driver);
		List<String> values = dataTable.asList();

		String key = values.get(0); // adminvalue

		String actualValue = (String) context.getValue(key);
		cp.entersearchbox(actualValue);

	}
	
	

}
