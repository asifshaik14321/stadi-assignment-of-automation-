package stadi_assignment;
import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC2_LoginCorrect {
    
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
        driver.get("https://automationexercise.com/login");
        driver.manage().window().maximize();
    }
    
    @Test(priority=3)
    void Validation3() {
        driver.findElement(By.xpath("//h2[normalize-space()='Login to your account']")).isDisplayed();
    }
    
    @Test(priority=4)
    void Validation4() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("kohli018@yopmail.com");
        pause();
        driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("Asif@123188");
        pause();
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
    }
    
    @Test(priority=5)
    void Validation5() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//a[normalize-space()='Logout']")).isDisplayed();
    }
    
    @Test(priority=6)
    void Validation6() {
        driver.close();
    }
}
