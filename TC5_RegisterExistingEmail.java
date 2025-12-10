package stadi_assignment;




import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC5_RegisterExistingEmail {
    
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
        driver.get("https://automationexercise.com/signup");
        driver.manage().window().maximize();
    }
    
    @Test(priority=3)
    void Validation3() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Virat Kohli");
        pause();
        driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("kohli018@yopmail.com");
        pause();
        driver.findElement(By.xpath("//button[normalize-space()='Signup']")).click();
    }
    
    @Test(priority=4)
    void Validation4() throws InterruptedException {
        pause();
        // When email already exists, site may show 'Email Address already exist!' or similar
        driver.findElement(By.xpath("//p[contains(text(),'Email Address already exist')]")).isDisplayed();
    }
    
    @Test(priority=5)
    void Validation5() {
        driver.close();
    }
}
