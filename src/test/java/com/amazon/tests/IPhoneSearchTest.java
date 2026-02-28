package com.amazon.tests;

import com.amazon.tests.base.BaseTest;
import com.amazon.tests.pages.AmazonPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Case 1: Search for an iPhone on Amazon, add it to cart,
 * and retrieve/print its price.
 */
public class IPhoneSearchTest extends BaseTest {

    @Test(description = "Search for iPhone, add to cart, and print the price")
    public void testSearchIPhoneAndAddToCart() {
        AmazonPage amazonPage = new AmazonPage(getPage());

        // Step 1: Search for iPhone
        System.out.println("=== Test Case 1: iPhone Search ===");
        amazonPage.searchProduct("iPhone");

        

        // Step 2: Retrieve and print the price
        String price = amazonPage.getProductPrice();
        Assert.assertNotNull(price, "Price should not be null");
        System.out.println("iPhone Price: " + price);

        // Step 3: Add to cart
        amazonPage.addToCart();
    }
}
