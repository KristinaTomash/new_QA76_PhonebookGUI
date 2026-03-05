package com.phonebook.core;

import com.phonebook.fw.ContactHelper;
import com.phonebook.fw.HomePageHelper;
import com.phonebook.fw.UserHelper;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.asserts.SoftAssert;

import java.security.SecureRandom;
import java.time.Duration;
import java.util.Random;


public class ApplicationManager{
//название браузера для запуска
    String browser;
//Основной  WebDriver
    protected WebDriver driver;
    //public static SoftAssert softAssert;
//Helper-слой
    UserHelper user;
    ContactHelper contact;
    HomePageHelper homePage;
//конструктор сохраняет выбранный браузер
    public ApplicationManager(String browser) {
        this.browser = browser;
    }


    //создание рандомных email отдельный метод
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

    public void init() {
        //отключить системные уведомления в консоли
        System.err.close();
//выбор браузера
        if(browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup(); //будет обновлять Chromdriver после выхода нового
            driver = new ChromeDriver();
        }else if (browser.equalsIgnoreCase("edge")){
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }else if (browser.equalsIgnoreCase("firefox")){
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

//переход на базовый URL
        driver.get("https://telranedu.web.app");
//максимизация окга
        driver.manage().window().maximize();
//базовое ожидание
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//Инициализация helper-слоя
        user = new UserHelper(driver);
        contact = new ContactHelper(driver);
        homePage = new HomePageHelper(driver);

    //    softAssert = new SoftAssert();
    }
//делаем getter для всех
    public UserHelper getUser() {
        return user;
    }

    public ContactHelper getContact() {
        return contact;
    }

    public HomePageHelper getHomePage() {
        return homePage;
    }


    public void stop() {
        driver.quit();
    }

}
