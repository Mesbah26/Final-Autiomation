package com.test.run;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Stepdef {
	WebDriver driver;
@Given("Open browser")
public void open_browser() {
	driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
    
    
}

@Given("Go to application")
public void go_to_application() {
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    
    
}

@When("Put user {string}")
public void put_user(String user) {
    driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(user);
    
}

@When("Put password  {string}")
public void put_password(String pass) {
    driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(pass);
    
}
@And("Click the login button")
public void click_the_login_button() {
    driver.findElement(By.xpath("//button[@type='submit']")).click();
   
}

@Then("Validate  login")
public void validate_login() {
    SoftAssert sa =new SoftAssert();
    if (driver.findElement(By.xpath("//a[@class='oxd-main-menu-item active']")).isDisplayed()) {
    System.out.println("Login pass");
    sa.assertTrue(driver.findElement(By.xpath("//a[@class='oxd-main-menu-item active']")).isDisplayed());
    }
    if(!driver.findElement(By.xpath("//a[@class='oxd-main-menu-item active']")).isDisplayed()) {
   System.out.println("login failed");
   sa.assertTrue(!driver.findElement(By.xpath("//a[@class='oxd-main-menu-item active']")).isDisplayed());
    }
    sa.assertAll();
    driver.quit();
}
}
