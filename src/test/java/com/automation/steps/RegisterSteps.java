package com.automation.steps;

import com.automation.pages.SignupPage;
import com.automation.utils.ExcelReader;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import java.io.IOException;
import java.util.Map;

public class RegisterSteps {
    
    SignupPage signupPage = new SignupPage(Hooks.driver);
    Map<String, String> excelData;

    @Given("I navigate to Automation Exercise URL")
    public void i_navigate_to_url() {
        Hooks.driver.get("https://automationexercise.com/login");
    }

    @When("I perform initial signup with name {string} and email {string}")
    public void i_perform_initial_signup(String name, String email) throws InterruptedException {
        String uniqueEmail = System.currentTimeMillis() + "_" + email;
        
        Hooks.driver.findElement(By.cssSelector("input[data-qa='signup-name']")).sendKeys(name);
        Hooks.driver.findElement(By.cssSelector("input[data-qa='signup-email']")).sendKeys(uniqueEmail);
        
        // Small safety wait for ads to clear
        Thread.sleep(1000); 
        
        Hooks.driver.findElement(By.cssSelector("button[data-qa='signup-button']")).click();
    }

    @When("I fill the registration form using data from Excel row {int}")
    public void i_fill_form_excel(int rowIndex) throws IOException {
        String filePath = "src/test/resources/testdata/UserData.xlsx";
        excelData = ExcelReader.getData(filePath, "Sheet1", rowIndex);

        signupPage.selectTitle();
        signupPage.fillPassword(excelData.get("Password"));
        signupPage.selectDOB(excelData.get("Day"), excelData.get("Month"), excelData.get("Year"));
        
        signupPage.fillAddressDetails(
            excelData.get("FirstName"), 
            excelData.get("LastName"), 
            excelData.get("Address"), 
            excelData.get("State"), 
            excelData.get("City"), 
            excelData.get("Zip"), 
            excelData.get("Mobile")
        );
    }

    @When("I click Create Account button")
    public void i_click_create_account() {
        // Use Javascript click here too, just in case
        JavascriptExecutor js = (JavascriptExecutor) Hooks.driver;
        js.executeScript("arguments[0].click();", Hooks.driver.findElement(By.cssSelector("button[data-qa='create-account']")));
    }

    @Then("I should see the Account Created message")
    public void i_verify_message() {
        Assert.assertTrue("Account Created message not visible", signupPage.isAccountCreatedDisplayed());
    }
}