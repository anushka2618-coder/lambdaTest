package com.amazon.tests;

import com.amazon.tests.base.BaseTest;
import com.amazon.tests.pages.AmazonPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Case 2: Search for a Galaxy device on Amazon, add it to cart,
 * and retrieve/print its price.
 */
public class GalaxySearchTest extends BaseTest {

    @Test(description = "Search for Galaxy device, add to cart, and print the price")
    public void testSearchGalaxyAndAddToCart() {
        AmazonPage amazonPage = new AmazonPage(getPage());

        // Step 1: Search for Galaxy device
        System.out.println("=== Test Case 2: Galaxy Device Search ===");
        amazonPage.searchProduct("Samsung Galaxy");

        // Step 2: Retrieve and print the price
        String price = amazonPage.getProductPrice();
        Assert.assertNotNull(price, "Price should not be null");
        System.out.println("Galaxy Device Price: " + price);

        // Step 3: Add to cart
        amazonPage.addToCart();
    }
}
