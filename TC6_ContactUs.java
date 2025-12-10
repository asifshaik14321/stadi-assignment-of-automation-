package stadi_assignment;




import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC6_ContactUs {
    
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
        driver.get("https://automationexercise.com/contact_us");
        driver.manage().window().maximize();
    }
    
    @Test(priority=3)
    void Validation3() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//h2[normalize-space()='Get In Touch']")).isDisplayed();
    }
    
    @Test(priority=4)
    void Validation4() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Virat Kohli");
        pause();
        driver.findElement(By.xpath("//input[@name='email']")).sendKeys("kohli018@yopmail.com");
        pause();
        driver.findElement(By.xpath("//input[@name='subject']")).sendKeys("Automation Test Query");
        pause();
        driver.findElement(By.xpath("//textarea[@id='message']")).sendKeys("This is a test message from automation script.");
        pause();
        // file upload input if present - optional, attempting to find by name 'upload_file'
        try {
            driver.findElement(By.xpath("//input[@name='upload_file']")).sendKeys("");
        } catch (Exception e) {
            // ignore if not present
        }
        pause();
        driver.findElement(By.xpath("//input[@name='submit']")).click();
    }
    
    @Test(priority=5)
    void Validation5() throws InterruptedException {
        pause();
        
        try {
            driver.switchTo().alert().accept();
        } catch (Exception e) {
            
        }
        pause();
        driver.findElement(By.xpath("//div[contains(text(),'Success! Your details have been submitted successfully.')]")).isDisplayed();
    }
    
    @Test(priority=6)
    void Validation6() {
        driver.close();
    }
}

