package com.phonebook.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends TestBase {

    @Test
    public void loginPositiveTest(){
        clickOnLoginLink();

        //enter Email field
        fillLoginRegisterForm("kristitomash33@gmail.com", "Aa12345!");

        clickOnButtonLogin();

        Assert.assertTrue(isAlertPresent());
    }

    @Test
    public void randomTest(){
        System.out.println(getRandomEmail());
        System.out.println(getRandomEmail());
        System.out.println(getRandomEmail());
        System.out.println(getRandomEmail());
        System.out.println(getRandomEmail());
        System.out.println(getRandomEmail());
    }
}
