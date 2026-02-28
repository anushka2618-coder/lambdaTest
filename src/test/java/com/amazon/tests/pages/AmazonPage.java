package com.amazon.tests.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

/**
 * Page Object for Amazon – encapsulates search, product selection,
 * add-to-cart, and price retrieval interactions using Playwright.
 */
public class AmazonPage {

    private final Page page;

    // Selectors
    private static final String SEARCH_BOX = "#twotabsearchtextbox";
    private static final String SEARCH_BUTTON = "#nav-search-submit-button";
    private static final String SEARCH_RESULTS = "div[data-component-type='s-search-result']";
    private static final String PRODUCT_TITLE_LINK = "h2 a.a-link-normal";
    private static final String ADD_TO_CART_BUTTON = "Add to Cart"; // add the first product to cart
    private static final String PRICE_WHOLE = "span.a-price span.a-offscreen";
    private static final String CART_CONFIRMATION ="form[action*='/cart/add-to-cart']";

    public AmazonPage(Page page) {
        this.page = page;
    }

    /**
     * Types a search query and submits the search.
     */
    public void searchProduct(String productName) {
        page.locator(SEARCH_BOX).click();
        page.locator(SEARCH_BOX).fill(productName);
        page.locator(SEARCH_BUTTON).click();
        page.waitForSelector(SEARCH_RESULTS);
    }


    /**
     * Retrieves and prints the price from the product detail page.
     *
     * @return the price string, or "Price not available" if not found
     */
    public String getProductPrice() {
        try {
            page.waitForSelector(PRICE_WHOLE, new Page.WaitForSelectorOptions()
                    .setState(WaitForSelectorState.ATTACHED));
            String price = page.locator(PRICE_WHOLE).first().textContent().trim();
            System.out.println("[" + Thread.currentThread().getName()
                    + "] Product Price: " + price);
            return price;
        } catch (Exception e) {
            System.out.println("[" + Thread.currentThread().getName()
                    + "] Price not available on this page.");
            return "Price not available";
        }
    }

    /**
     * Clicks the "Add to Cart" button on the product list page.
     */
    public void addToCart() {
        try {
            page.getByText(ADD_TO_CART_BUTTON).first().click();
            System.out.println("[" + Thread.currentThread().getName()
                    + "] Clicked 'Add to Cart'.");

            // Wait for cart confirmation
            page.waitForSelector(CART_CONFIRMATION);
            System.out.println("[" + Thread.currentThread().getName()
                    + "] Product added to cart successfully.");
        } catch (Exception e) {
            System.out.println("[" + Thread.currentThread().getName()
                    + "] Could not add to cart – the product may have additional options. "
                    + e.getMessage());
        }
    }
}
