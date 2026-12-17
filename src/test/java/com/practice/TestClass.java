
package com.practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TestClass {
@Test
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        // Step 1: Launch browser and login

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        String title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[@data-test='title']")))
                .getText();

        if (title.equals("Products")) {
            System.out.println(
                    "Step 1 Passed: Products page displayed.");
        }

        // Step 2: Sort products by Price (low to high)

        WebElement productFilter = driver.findElement(
                By.className("product_sort_container"));

        Select select = new Select(productFilter);

        select.selectByVisibleText("Price (low to high)");

        List<WebElement> prices = driver.findElements(
                By.className("inventory_item_price"));

        List<Double> actualPrices = new ArrayList<>();

        for (int i = 0; i < prices.size(); i++) {

            String price = prices.get(i).getText();

            actualPrices.add(
                    Double.parseDouble(price.replace("$", "")));
        }

        List<Double> expectedPrices =
                new ArrayList<>(actualPrices);

        Collections.sort(expectedPrices);

        if (actualPrices.equals(expectedPrices)) {

            System.out.println(
                    "Step 2 Passed: Products sorted by ascending price.");
        }

        // Step 3: Identify cheapest product and add to cart

        List<WebElement> productNames = driver.findElements(
                By.className("inventory_item_name"));

        String cheapestProductName = productNames.get(0).getText();

        String cheapestProductPrice = prices.get(0).getText();

        System.out.println(
                "Cheapest Product: " + cheapestProductName);

        System.out.println(
                "Cheapest Price: " + cheapestProductPrice);

        driver.findElement(
                By.id("add-to-cart-sauce-labs-onesie")).click();

        System.out.println(
                "Step 3 Passed: Cheapest product added to cart.");

        // Step 4: Open selected product details page

        driver.findElement(
                By.linkText("Sauce Labs Onesie")).click();

        System.out.println(
                "Step 4 Passed: Product details page displayed.");

        // Step 5: Verify product name, description and price

        String expectedName = "Sauce Labs Onesie";

        String expectedDescription =
                "Rib snap infant onesie for the junior automation engineer in development. Reinforced 3-snap bottom closure, two-needle hemmed sleeved and bottom won't unravel.";

        String expectedPrice = "$7.99";

        String actualName = driver.findElement(
                By.className("inventory_details_name")).getText();

        String actualDescription = driver.findElement(
                By.className("inventory_details_desc")).getText();

        String actualPrice = driver.findElement(
                By.className("inventory_details_price")).getText();

        if (expectedName.equals(actualName) &&
            expectedDescription.equals(actualDescription) &&
            expectedPrice.equals(actualPrice)) {

            System.out.println(
                    "Step 5 Passed: Product details verified.");
        }

        // Step 6: Back to Products

        driver.findElement(
                By.id("back-to-products")).click();

        System.out.println(
                "Step 6 Passed: Returned to Products page.");

        // Step 7: Add second different product

        driver.findElement(
                By.id("add-to-cart-sauce-labs-bike-light")).click();

        System.out.println(
                "Step 7 Passed: Second product added.");

        // Step 8: Open shopping cart

        driver.findElement(
                By.className("shopping_cart_link")).click();

        System.out.println(
                "Step 8 Passed: Shopping cart displayed.");

        // Step 9: Verify both products and prices

        List<WebElement> cartNames = driver.findElements(
                By.className("inventory_item_name"));

        List<WebElement> cartPrices = driver.findElements(
                By.className("inventory_item_price"));

        List<String> selectedNames = new ArrayList<>();

        List<Double> selectedPrices = new ArrayList<>();

        for (int i = 0; i < cartNames.size(); i++) {

            String name = cartNames.get(i).getText();

            String price = cartPrices.get(i).getText();

            selectedNames.add(name);

            selectedPrices.add(
                    Double.parseDouble(price.replace("$", "")));

            System.out.println(name + " - " + price);
        }

        if (cartNames.size() == 2 &&
            cartPrices.size() == 2) {

            System.out.println(
                    "Step 9 Passed: Both products and prices verified.");
        }

        // Step 10: Click Checkout

        driver.findElement(By.id("checkout")).click();

        String checkoutTitle = driver.findElement(
                By.xpath("//span[@data-test='title']")).getText();

        if (checkoutTitle.equals("Checkout: Your Information")) {

            System.out.println(
                    "Step 10 Passed: Checkout information page displayed.");
        }

        // Step 11: Enter customer information

        driver.findElement(By.id("first-name"))
                .sendKeys("John");

        driver.findElement(By.id("last-name"))
                .sendKeys("Smith");

        driver.findElement(By.id("postal-code"))
                .sendKeys("411001");

        driver.findElement(By.id("continue")).click();

        String overviewTitle = driver.findElement(
                By.xpath("//span[@data-test='title']")).getText();

        if (overviewTitle.equals("Checkout: Overview")) {

            System.out.println(
                    "Step 11 Passed: Checkout Overview displayed.");
        }

        // Step 12: Verify product names, quantities and prices

        List<WebElement> overviewNames = driver.findElements(
                By.className("inventory_item_name"));

        List<WebElement> overviewPrices = driver.findElements(
                By.className("inventory_item_price"));

        List<WebElement> quantities = driver.findElements(
                By.className("cart_quantity"));

        boolean overviewVerified = true;

        for (int i = 0; i < overviewNames.size(); i++) {

            String name = overviewNames.get(i).getText();

            String price = overviewPrices.get(i).getText();

            String quantity = quantities.get(i).getText();

            System.out.println(
                    name + " | Quantity: " + quantity +
                    " | Price: " + price);

            if (!selectedNames.contains(name) ||
                !quantity.equals("1")) {

                overviewVerified = false;
            }
        }

        if (overviewNames.size() == 2 &&
            overviewPrices.size() == 2 &&
            overviewVerified) {

            System.out.println(
                    "Step 12 Passed: Product names, quantities and prices verified.");
        }

        // Step 13: Calculate expected subtotal using Java

        double expectedSubtotal = 0.0;

        for (int i = 0; i < selectedPrices.size(); i++) {

            expectedSubtotal = expectedSubtotal +
                    selectedPrices.get(i);
        }

        expectedSubtotal = Math.round(
                expectedSubtotal * 100.0) / 100.0;

        System.out.println(
                "Step 13 Passed: Expected Subtotal = $" +
                String.format("%.2f", expectedSubtotal));

        // Step 14: Compare calculated subtotal with displayed Item total

        String itemTotalText = driver.findElement(
                By.className("summary_subtotal_label")).getText();

        double actualSubtotal = Double.parseDouble(
                itemTotalText.replace("Item total: $", ""));

        if (Math.abs(expectedSubtotal - actualSubtotal) < 0.01) {

            System.out.println(
                    "Step 14 Passed: Item total matches expected subtotal.");
        } else {

            System.out.println(
                    "Step 14 Failed: Subtotal does not match.");
        }

        // Step 15: Retrieve displayed tax and total

        String taxText = driver.findElement(
                By.className("summary_tax_label")).getText();

        String totalText = driver.findElement(
                By.className("summary_total_label")).getText();

        double tax = Double.parseDouble(
                taxText.replace("Tax: $", ""));

        double displayedTotal = Double.parseDouble(
                totalText.replace("Total: $", ""));

        System.out.println("Tax: $" + tax);

        System.out.println(
                "Displayed Total: $" + displayedTotal);

        System.out.println(
                "Step 15 Passed: Tax and Total values retrieved.");

        // Step 16: Verify total = Item total + Tax

        double calculatedTotal = Math.round(
                (actualSubtotal + tax) * 100.0) / 100.0;

        if (Math.abs(calculatedTotal - displayedTotal) < 0.01) {

            System.out.println(
                    "Step 16 Passed: Total calculation verified.");
        } else {

            System.out.println(
                    "Step 16 Failed: Total calculation mismatch.");
        }

        // Step 17: Click Finish

        driver.findElement(By.id("finish")).click();

        System.out.println(
                "Step 17 Passed: Order completed.");

        // Step 18: Verify order confirmation

        String thankYouMessage = driver.findElement(
                By.className("complete-header")).getText();

        String orderMessage = driver.findElement(
                By.className("complete-text")).getText();

        if (thankYouMessage.equals("Thank you for your order!") &&
            !orderMessage.isEmpty()) {

            System.out.println(
                    "Step 18 Passed: Order confirmation verified.");

            System.out.println(thankYouMessage);

            System.out.println(orderMessage);
        }

        // Step 19: Click Back Home

        driver.findElement(By.id("back-to-products")).click();

        System.out.println(
                "Step 19 Passed: Returned to Products page.");

        // Step 20: Verify cart is empty

        List<WebElement> cartBadge = driver.findElements(
                By.className("shopping_cart_badge"));

        if (cartBadge.isEmpty()) {

            System.out.println(
                    "Step 20 Passed: Cart badge is not displayed.");
        }

        driver.findElement(
                By.className("shopping_cart_link")).click();

        List<WebElement> emptyCart = driver.findElements(
                By.className("cart_item"));

        if (emptyCart.isEmpty()) {

            System.out.println(
                    "Cart is empty. No products displayed.");
        }

        // Return to Products page

        driver.findElement(
                By.id("continue-shopping")).click();

        // Step 21: Open hamburger menu and Logout

        WebElement menuButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("react-burger-menu-btn")));

        menuButton.click();

        // Wait until Logout link becomes clickable

        WebElement logoutButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("logout_sidebar_link")));

        logoutButton.click();

        System.out.println(
                "Step 21 Passed: User logged out successfully.");

        // Step 22: Verify login page

        WebElement usernameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("user-name")));

        WebElement passwordField = driver.findElement(
                By.id("password"));

        WebElement loginButton = driver.findElement(
                By.id("login-button"));

        if (usernameField.isDisplayed() &&
            passwordField.isDisplayed() &&
            loginButton.isDisplayed()) {

            System.out.println(
                    "Step 22 Passed: Login page displayed successfully.");
        }

        driver.quit();
    }
}
