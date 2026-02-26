package com.phonebook.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateAccountTests extends TestBase {

    @Test
    public void newUserRegisterPositiveTest(){
//        int i = (int) ((System.currentTimeMillis()/1000)%3600);
        
        clickOnLoginLink();
        
        fillLoginRegisterForm("kristitomash33@gmail.com", "Aa12345!");

        clickOnRegistrationButton();

        //Assert Sign out button present
        Assert.assertTrue(isSignOutButtonPresent());

    }

    @Test
    public void newUserRegisterNegativeTest(){
        //click on 'Login' link
        clickOnLoginLink();

        //enter Email field
        fillLoginRegisterForm("kristitomash33@gmail.com", "Aa12345!");

        //click on registration button

        clickOnRegistrationButton();

        //Assert Alert appears

        Assert.assertTrue(isAlertPresent());

    }

}
