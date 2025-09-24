package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import java.time.Duration;

public class practice01 {
    protected static WebDriver driver ;

    public static void main(String[] args) {

        //Navigate to Page
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://united.classsync.co.uk/.");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //Verify Page title with Assertion
        String title = driver.getTitle();
        Assert.assertEquals(title, "United Store Fixtures – Refurbished Used Fixtures with Low Prices");
        System.out.println(title);

        //Move to Any Product
        Actions actions = new Actions(driver);
        WebElement element = driver.findElement(By.xpath("//h2[text()= 'Aisle Gondola Shelves & Wall Shelves']"));
        actions.moveToElement(element).perform();
        element.click();

        //Verify the Product Title
        String actual_product_title = driver.findElement(By.xpath("//h3[text()='Aisle Gondola Shelves & Wall Shelves']")).getText();
        String expected_product_title = "Aisle Gondola Shelves & Wall Shelves";
        Assert.assertEquals(actual_product_title, expected_product_title, "Product name does not match");
        System.out.println(actual_product_title);

        //Verify the Product Price
//        String actual_price = driver.findElement(By.xpath("//span[@class='woocommerce-Price-currencySymbol']")).getText();
//        String expected_price = "449.00";
//        Assert.assertEquals(actual_price, expected_price);

        //Increasing the Product value By Clicking
        WebElement increaseProduct = driver.findElement(By.cssSelector("input[type='number']"));
        actions.moveToElement(increaseProduct).perform();
        increaseProduct.click();

        //Click on Add to Cart
        WebElement clickOnAddCart = driver.findElement(By.xpath("//button[@name='add-to-cart']"));
        clickOnAddCart.click();

        //Click To View Cart
        WebElement clickViewCart = driver.findElement(By.xpath("//a[text()='View cart']"));
        clickViewCart.click();

        //Verify Product Displayed in Cart
        WebElement productAvailable = driver.findElement(By.linkText("Aisle Gondola Shelves & Wall Shelves"));
        Assert.assertTrue(productAvailable.isDisplayed(), "Product is not available in Cart");
        System.out.println(productAvailable.isDisplayed());

        //Verify Product Quantity
        WebElement productQuantityVerification = driver.findElement(By.cssSelector("input[type='number']"));
        int productValue = Integer.parseInt(productQuantityVerification.getAttribute("value"));
        Assert.assertEquals(productValue,2, "Quantity value is not equal to 2");
        System.out.println(productValue);

        //Verify Product Price
//        WebElement priceElement = driver.findElement(By.xpath("//span[@class='woocommerce-Price-amount amount']"));
//        Assert.assertTrue(priceElement.isDisplayed(), "Price is not displayed");
//        System.out.println(priceElement.isSelected());
//        System.out.println(priceElement.isDisplayed());
//
//        String actualPriceText = priceElement.getText();
//        System.out.println(actualPriceText);
//        Assert.assertEquals(actualPriceText,"$449.00", "Product price is not matching");

        //Increase the Quantity and then Update and verify the update message
        driver.findElement(By.cssSelector("input[type='number']")).clear();
        driver.findElement(By.cssSelector("input[type='number']")).sendKeys("3");
        driver.findElement(By.xpath("//button[text()='Update Cart']")).click();
        WebElement updateMessage = driver.findElement(By.xpath("//div[@class='woocommerce-message']"));
        actions.moveToElement(updateMessage).perform();
        String actualUpdateMessage = updateMessage.getText().trim();
        System.out.println(actualUpdateMessage);
        Assert.assertEquals(actualUpdateMessage, "Cart updated.", "Cart Update Message is incorrect!");


        //Close Browsers
        driver.quit();
    }


}
