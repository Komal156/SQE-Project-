package com.automation.steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class SubscriptionSteps {
    
    // Locators
    By footer = By.id("footer");
    By emailInput = By.id("susbscribe_email");
    By arrowBtn = By.id("subscribe");
    By successMsg = By.id("success-subscribe");

    @When("I scroll down to the footer")
    public void i_scroll_to_footer() {
        WebElement footerElement = Hooks.driver.findElement(footer);
        JavascriptExecutor js = (JavascriptExecutor) Hooks.driver;
        js.executeScript("arguments[0].scrollIntoView(true);", footerElement);
    }

    @When("I enter email {string} in subscription input")
    public void i_enter_email(String email) {
        Hooks.driver.findElement(emailInput).sendKeys(email);
    }

    @When("I click the arrow button")
    public void i_click_arrow() {
        Hooks.driver.findElement(arrowBtn).click();
    }

    @Then("I should see the success message {string}")
    public void i_verify_success(String expectedText) {
        WebElement msg = Hooks.driver.findElement(successMsg);
        Assert.assertTrue(msg.isDisplayed());
        Assert.assertEquals(expectedText, msg.getText());
    }
}