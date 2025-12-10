package stadi_assignment;


import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC7_VerifyTestCasesPage {
    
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
        driver.get("https://automationexercise.com/");
        driver.manage().window().maximize();
    }
    
    @Test(priority=3)
    void Validation3() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//a[normalize-space()='Test Cases']")).click();
    }
    
    @Test(priority=4)
    void Validation4() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//h2[normalize-space()='Test Cases']")).isDisplayed();
    }
    
    @Test(priority=5)
    void Validation5() {
        driver.close();
    }
}
