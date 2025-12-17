package login;

import org.openqa.selenium.By;

public class Register extends Base {

    public void fillCustomer() {
        driver.findElement(By.id("fname")).sendKeys("Mehak");
        driver.findElement(By.id("lname")).sendKeys("Sharma");
        driver.findElement(By.id("email")).sendKeys("test@gmail.com");
        driver.findElement(By.name("addr")).sendKeys("Delhi");
        driver.findElement(By.id("telephoneno")).sendKeys("9876543210");
    }

    public void clickSubmit() {
        driver.findElement(By.name("submit")).click();
    }

    public void openLoginPage() {
        driver.get("https://demo.guru99.com/V4/");
    }

    public void login(String user, String pass) {
        driver.findElement(By.name("uid")).sendKeys(user);
        driver.findElement(By.name("password")).sendKeys(pass);
        driver.findElement(By.name("btnLogin")).click();
    }

    public static void main(String[] args) {

        Register obj = new Register();

        obj.openBrowser("https://demo.guru99.com/telecom/addcustomer.php");
        obj.fillCustomer();
        obj.clickSubmit();

        obj.openLoginPage();
        obj.login("mngr123", "password123");
    }
}
