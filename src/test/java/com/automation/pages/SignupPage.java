package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SignupPage {
    WebDriver driver;

    // --- Locators (Modular and Reusable) ---
    By titleMr = By.id("id_gender1");
    By passwordField = By.id("password");
    By dayDropdown = By.id("days");
    By monthDropdown = By.id("months");
    By yearDropdown = By.id("years");
    By firstNameField = By.id("first_name");
    By lastNameField = By.id("last_name");
    By addressField = By.id("address1");
    By stateField = By.id("state");
    By cityField = By.id("city");
    By zipField = By.id("zipcode");
    By mobileField = By.id("mobile_number");
    By createAccountBtn = By.cssSelector("button[data-qa='create-account']");
    By accountCreatedMsg = By.cssSelector("h2[data-qa='account-created']");

    public SignupPage(WebDriver driver) {
        this.driver = driver;
    }

    // --- Actions ---
    public void selectTitle() {
        driver.findElement(titleMr).click();
    }

    public void fillPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void selectDOB(String day, String month, String year) {
        new Select(driver.findElement(dayDropdown)).selectByVisibleText(day);
        new Select(driver.findElement(monthDropdown)).selectByVisibleText(month);
        new Select(driver.findElement(yearDropdown)).selectByVisibleText(year);
    }

    public void fillAddressDetails(String fName, String lName, String address, String state, String city, String zip, String mobile) {
        driver.findElement(firstNameField).sendKeys(fName);
        driver.findElement(lastNameField).sendKeys(lName);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(stateField).sendKeys(state);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(zipField).sendKeys(zip);
        driver.findElement(mobileField).sendKeys(mobile);
    }

    public void clickCreateAccount() {
        driver.findElement(createAccountBtn).click();
    }
    
    public boolean isAccountCreatedDisplayed() {
        return driver.findElement(accountCreatedMsg).isDisplayed();
    }
}