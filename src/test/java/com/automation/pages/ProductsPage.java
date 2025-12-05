package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class ProductsPage {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    // --- LOCATORS ---
    By productsNavBtn = By.cssSelector("a[href='/products']");
    By searchBox = By.id("search_product");
    By searchBtn = By.id("submit_search");
    By searchHeader = By.cssSelector("h2.title.text-center");
    By productList = By.cssSelector(".features_items .col-sm-4");
    
    // Simple Locator: Finds ALL 'Add to cart' buttons inside the product info boxes
    By allAddToCartButtons = By.cssSelector(".features_items .productinfo .add-to-cart");
    
    By addedModal = By.xpath("//h4[text()='Added!']");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
    }

    public void clickProductsNav() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(productsNavBtn));
        js.executeScript("arguments[0].click();", btn); 
    }

    public void searchFor(String text) {
        WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        box.clear();
        box.sendKeys(text);
        WebElement btn = driver.findElement(searchBtn);
        js.executeScript("arguments[0].click();", btn);
    }

    public boolean isSearchHeaderVisible() {
        try {
            Thread.sleep(2000); // Allow results to render
            return driver.findElement(searchHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int getProductCount() {
        return driver.findElements(productList).size();
    }

    public void addFirstProductToCart() {
        try {
            // 1. Scroll down
            js.executeScript("window.scrollBy(0, 500)");
            Thread.sleep(1000); 

            // 2. Get list of ALL add to cart buttons
            List<WebElement> buttons = driver.findElements(allAddToCartButtons);
            
            if (buttons.size() > 0) {
                // 3. Click the first one found
                WebElement firstBtn = buttons.get(0);
                js.executeScript("arguments[0].click();", firstBtn);
            } else {
                throw new RuntimeException("No 'Add to Cart' buttons found on the page!");
            }
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public boolean isAddedModalVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(addedModal)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}