package com.phonebook.core;

import com.google.common.io.Files;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class BaseHelper {
    protected WebDriver driver;


    public BaseHelper(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isElementPresent(By locator){
        return driver.findElements(locator).size()>0; //универсальный метод для поиска, передать локатор

    }

    public void type(By locator, String text) {
        if(text!=null) {
            driver.findElement(locator).click();//находим эл-т и кликаем по нему
            driver.findElement(locator).clear();//очищает поле
            driver.findElement(locator).sendKeys(text);//заполнить поле данными
        }
    }

    public void click(By locator) {
        driver.findElement(locator).click();
    }

    public boolean isAlertPresent() {
        Alert alert = getWait(20)
                .until(ExpectedConditions.alertIsPresent());
        if (alert == null) {
            return false;
        } else {
            driver.switchTo().alert().accept(); //switchTo чтобы перейти на алерт и нажать ок
            return true;
        }
    }

    public WebDriverWait getWait(int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }
    //Эффективнее способ(т.к. если Alert не появится — будет TimeoutException и null не вернет):
//    public boolean isAlertPresent() {
//        try {
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
//            alert.accept();
//            return true;
//        } catch (TimeoutException e) {
//            return false;
//        }
//    }

    public void pause(int millis){
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    public String takeScreenshot(){

        try {
            Alert alert = getWait(10).until(ExpectedConditions.alertIsPresent());
            alert.accept();
        } catch (NoAlertPresentException ignored) {
        }



        File tmp = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File screenshot = new File("screenshots/screen-" + System.currentTimeMillis() + ".png");
//Files (версия google.common)
        try {
            Files.copy(tmp, screenshot);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return screenshot.getAbsolutePath();
    }

}
