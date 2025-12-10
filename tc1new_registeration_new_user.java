package stadi_assignment;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class tc1new_registeration_new_user {
    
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
    void Validation3() {
        driver.findElement(By.xpath("//a[normalize-space()='Home']")).isEnabled();
    }
    
    @Test(priority=4)
    void Validation4() {
        driver.findElement(By.xpath("//a[normalize-space()='Signup / Login']")).click();
    }
    
    @Test(priority=5)
    void Validation5() {
        driver.findElement(By.xpath("//h2[normalize-space()='New User Signup!']")).isDisplayed();
    }
    
    @Test(priority=6)
    void Validation6() {
        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Virat Kohli");
        driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("kohli018@yopmail.com");
    }
    
    @Test(priority=7)
    void Validation7() {
        driver.findElement(By.xpath("//button[normalize-space()='Signup']")).click();
    }
    
    @Test(priority=8)
    void Validation8() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//input[@value='Virat Kohli']")).isDisplayed();
        pause();
        driver.findElement(By.xpath("//input[@value='kohli018@yopmail.com'][1]")).isDisplayed();
    }
    
    @Test(priority=9)
    void Validation9() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//input[@id='id_gender1']")).click();
        pause();
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Asif@123188");
        pause();
        Select days = new Select(driver.findElement(By.xpath("//select[@id='days']")));
        Select months = new Select(driver.findElement(By.xpath("//select[@id='months']")));
        Select years = new Select(driver.findElement(By.xpath("//select[@id='years']")));
        days.selectByVisibleText("5"); pause();
        months.selectByVisibleText("November"); pause();
        years.selectByVisibleText("1987"); pause();
    }
    
    @Test(priority=10)
    void Validation10() {
        driver.findElement(By.xpath("//input[@id='newsletter']")).click();
    }
    
    @Test(priority=11)
    void Validation11() {
        driver.findElement(By.xpath("//input[@id='optin']")).click();
    }
    
    @Test(priority=12)
    void Validation12() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//input[@id='first_name']")).sendKeys("Virat");
        pause();
        driver.findElement(By.xpath("//input[@id='last_name']")).sendKeys("Kohli");
        pause();
        driver.findElement(By.xpath("//input[@id='company']")).sendKeys("Royal Challengers");
        pause();
        driver.findElement(By.xpath("//input[@id='address1']")).sendKeys("Some Street");
        pause();
        driver.findElement(By.xpath("//input[@id='address2']")).sendKeys("Near Stadium");
        pause();
        Select country = new Select(driver.findElement(By.xpath("//select[@id='country']")));
        country.selectByVisibleText("India");
        pause();
        driver.findElement(By.xpath("//input[@id='state']")).sendKeys("Karnataka"); pause();
        driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Bangalore"); pause();
        driver.findElement(By.xpath("//input[@id='zipcode']")).sendKeys("513001"); pause();
        driver.findElement(By.xpath("//input[@id='mobile_number']")).sendKeys("9876543210"); pause();
    }
    
    @Test(priority=13)
    void Validation13() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//button[normalize-space()='Create Account']")).click();
    }
    
    @Test(priority=14)
    void Validation14() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//b[normalize-space()='Account Created!']")).isDisplayed();
    }
    
    @Test(priority=15)
    void Validation15() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();
    }
    
    @Test(priority=16)
    void Validation16() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//b[normalize-space()='Virat Kohli']")).isDisplayed();
    }
    
    @Test(priority=17)
    void Validation17() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//a[normalize-space()='Delete Account']")).click();
    }
    
    @Test(priority=18)
    void Validation18() throws InterruptedException {
        pause();
        driver.findElement(By.xpath("//b[normalize-space()='Account Deleted!']")).isDisplayed();
    }
    
    @Test(priority=19)
    void Validation19() {
        driver.close();
    }
}


