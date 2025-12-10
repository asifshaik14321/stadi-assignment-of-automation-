package stadi_assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC8_AllProductsAndProductDetails {
    
    WebDriver driver;
    
    void pause() throws InterruptedException {
        Thread.sleep(1000);
    }
    
    @Test(priority=1)
    void Validation1() {
        driver = new ChromeDriver();
        
    }
    
    @Test(priority=2)
    void Validation2() {
        driver.get("https://automationexercise.com/products");
        driver.manage().window().maximize();
    }
    
    @Test(priority=3)
    void Validation3() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//h2[normalize-space()='All Products']")).isDisplayed();
    }
    
    @Test(priority=4)
    void Validation4() throws InterruptedException {
        pause();
        
        try {
            driver.findElement(By.xpath("(//a[contains(text(),'View Product')])[1]")).click();
        } catch (Exception e) {
            
            driver.findElement(By.xpath("(//div[@class='productinfo text-center']//p)[1]")).click();
        }
    }
    
    @Test(priority=5)
    void Validation5() throws InterruptedException {
        pause();
        
        driver.findElement(By.xpath("//div[@class='product-information' or @class='product-details']")).isDisplayed();
    }
    
    @Test(priority=6)
    void Validation6() {
        driver.close();
    }
}
