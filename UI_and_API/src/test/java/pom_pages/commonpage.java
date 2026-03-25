package pom_pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.cucumber.datatable.DataTable;
import junit.framework.Assert;
import utility.TestContext;

public class commonpage {
	WebDriver driver;
	TestContext context = new TestContext();
	By userxpath = By.xpath("//input[@id='userName']");
	By pwdxpath = By.xpath("//input[@id='password']");
	By loginbuttonxpath = By.xpath("//button[@id='login']");
	By selectnmenu = By.xpath("//span[text()='Select Menu']");
	By selectDropdown = By.xpath("//*[text()='Select One']//following::*[text()='Select Title']");
	By oldselectxpath = By.xpath("//select[@id='searchDropdownBox']");
	By admintext = By.xpath("//*[text()='admin']");
    By searchboxxpath=By.xpath("//input[@id='searchBox']");
	public commonpage(WebDriver driver) {
		this.driver = driver;
	}

	public void setURL(String weburl) {
		driver.get(weburl);
	}

	public void setCredentials() {
		WebElement username = driver.findElement(userxpath);
		username.sendKeys("Admin");

		WebElement password = driver.findElement(pwdxpath);
		password.sendKeys("Admin@123");

	}

	public void buttonclick() {
		WebElement loginbutton = driver.findElement(loginbuttonxpath);
		loginbutton.click();
	}

	public void verifynname() throws InterruptedException {
		Thread.sleep(5000);
		WebElement ele = driver.findElement(admintext);
		String textvalue1 = ele.getText();
		System.out.print("textvalue1=" + textvalue1);

	}

	public String verifynname1(String varName) throws InterruptedException {
		Thread.sleep(5000);
		WebElement ele = driver.findElement(admintext);

		String adminvalue = ele.getText().trim();

		return adminvalue;

	}

	public void entersearchbox(String usertext) throws InterruptedException {
		Thread.sleep(5000);
		WebElement username = driver.findElement(searchboxxpath);
		username.sendKeys(usertext);
	}
	
	

}
