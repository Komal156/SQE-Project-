package com.automation.steps;

import com.automation.pages.ProductsPage;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class ProductSteps {
    
    ProductsPage productsPage = new ProductsPage(Hooks.driver);

    @When("I click on {string} button")
    public void i_click_nav_button(String btnName) {
        if(btnName.equals("Products")) {
            productsPage.clickProductsNav();
        }
    }

    @When("I search for {string}")
    public void i_search_for(String searchText) {
        productsPage.searchFor(searchText);
    }

    @Then("I should see {string} header")
    public void i_verify_header(String headerText) {
        Assert.assertTrue("Search header not visible", productsPage.isSearchHeaderVisible());
    }

    @Then("I should see at least one product listed")
    public void i_verify_product_list() {
        Assert.assertTrue("No products found!", productsPage.getProductCount() > 0);
    }

    @When("I scroll down to products")
    public void i_scroll_down() {
        // Handled inside the page object method for simplicity
    }

    @When("I hover and click Add to Cart on the first product")
    public void i_add_to_cart() {
        productsPage.addFirstProductToCart();
    }

    @Then("I should see the {string} modal message")
    public void i_verify_modal(String msg) {
        Assert.assertTrue("Added modal not displayed", productsPage.isAddedModalVisible());
    }
}