package com.phonebook.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.security.SecureRandom;
import java.time.Duration;
import java.util.Random;

public class TestBase {


    WebDriver driver;

    @BeforeMethod
    public void setUp(){
        WebDriverManager.chromedriver().setup(); //будет обновлять Chromdriver после выхода нового

        driver = new ChromeDriver();
        driver.get("https://telranedu.web.app");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

    public boolean isHomeComponentPresent(){
        return driver.findElements(By.xpath("//div[2]//h1")).size()>0; //Находим компонент h1 Home Component

    }

    public boolean isElementPresent(By locator){
        return driver.findElements(locator).size()>0; //универсальный метод для поиска, передать локатор

    }

    @AfterMethod(enabled = false)
    public void tearDown(){
        driver.quit();
    }

    public void type(By locator, String text) {
        driver.findElement(locator).click();//находим эл-т и кликаем по нему
        driver.findElement(locator).clear();//очищает поле
        driver.findElement(locator).sendKeys(text);//заполнить поле данными
    }

    public void click(By locator) {
        driver.findElement(locator).click();
    }

    protected boolean isAlertPresent() {
        Alert alert = new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.alertIsPresent());
        if (alert == null) {
            return false;
        } else {
            return true;
        }
    }

    public boolean isSignOutButtonPresent() {
        return isElementPresent(By.xpath("//button[.='Sing Out']"));
    }

    public void clickOnRegistrationButton() {
        click(By.name("registration"));
    }

    public void fillLoginRegisterForm(String email, String password) {
        type(By.name("email"), email);
//        driver.findElement(By.name("email")).sendKeys("kristitomash33 + i + @gmail.com");

        //enter password field
        type(By.name("password"), password);
    }

    public void clickOnLoginLink() {
        click(By.cssSelector("[href='/login']"));
    }

    protected void clickOnButtonLogin() {
        click(By.name("login"));
    }

    public static String getRandomEmail() {
        char[] chars = "0123456789abcdef".toCharArray();
        Random random = new SecureRandom();
        char[] result = new char[8];
        for (int i = 0; i < result.length; i++) {
            int randomIndex = random.nextInt(chars.length);
            result[i] = chars[randomIndex];
        }
        String email = new String(result) + "@test.com";
        return email;
    }
}
