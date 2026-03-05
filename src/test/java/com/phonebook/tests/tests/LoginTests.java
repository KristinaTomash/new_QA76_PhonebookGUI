package com.phonebook.tests.tests;

import com.phonebook.core.ApplicationManager;
import com.phonebook.data.UserData;
import com.phonebook.models.User;
import com.phonebook.tests.core.TestBase;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginTests extends TestBase {

    @BeforeMethod
    public void ensurePrecondition(){
        if(!app.getUser().isLoginLinkPresent()){
            app.getUser().clickOnSignOutButton();
        }
    }

 @Parameters({"email","password"})
    @Test(priority = 1)
    public void loginPositiveTest(String email, String password){
        app.getUser().clickOnLoginLink();

        //enter Email field
        app.getUser().fillLoginRegisterForm(new User()
                .setEmail(email)
                .setPassword(password));

        app.getUser().clickOnButtonLogin();

        Assert.assertTrue(app.getUser().isSignOutButtonPresent());
    }

    @Test(priority = 2)
    public void loginNegativeWithoutEmailTest(){
        app.getUser().clickOnLoginLink();

        //enter Email field
        app.getUser().fillLoginRegisterForm(new User()
                .setPassword(UserData.password));

        app.getUser().clickOnButtonLogin();

        Assert.assertTrue(app.getUser().isAlertPresent());
    }


    //Проверка создания рандомных email
    @Test
    public void randomTest(){
        System.out.println(ApplicationManager.getRandomEmail());
        System.out.println(ApplicationManager.getRandomEmail());
        System.out.println(ApplicationManager.getRandomEmail());
        System.out.println(ApplicationManager.getRandomEmail());
        System.out.println(ApplicationManager.getRandomEmail());
        System.out.println(ApplicationManager.getRandomEmail());
    }
}
