package com.phonebook.tests.tests;

import com.phonebook.models.User;
import com.phonebook.tests.core.TestBase;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

//import static com.phonebook.core.ApplicationManager.softAssert;

public class CreateAccountTests extends TestBase {


    @BeforeMethod
    public void ensurePrecondition(){
        if(!app.getUser().isLoginLinkPresent()){
            app.getUser().clickOnSignOutButton();
        }
    }

    @Test(enabled = false) //чтобы не падал при регистрации с уже использованными емайл и пароль
    public void newUserRegisterPositiveTest(){
//        int i = (int) ((System.currentTimeMillis()/1000)%3600);
        
        app.getUser().clickOnLoginLink();
        
        app.getUser().fillLoginRegisterForm(new User()
                .setEmail("UserData.email")
                .setPassword( "UserData.password"));

        app.getUser().clickOnRegistrationButton();

        //Assert Sign out button present
        Assert.assertTrue(app.getUser().isSignOutButtonPresent());

    }

    @Test
    public void newUserRegisterNegativeTest(){
        //click on 'Login' link
        app.getUser().clickOnLoginLink();

        //enter Email field
        app.getUser().fillLoginRegisterForm(new User()
                        .setEmail("UserData.email")
                        .setPassword( "UserData.password"));

        //click on registration button

        app.getUser().clickOnRegistrationButton();

        //Assert Alert appears
        // Проверка появления alert (если используется)
        Assert.assertTrue(app.getUser().isAlertPresent());

        //Assert т.к. при регистрации пишет код 409 для пользователя
// SoftAssert позволяет проверить оба условия сразу
//        softAssert.assertTrue(app.getUser().isAlertPresent());
        // Проверка отображения сообщения "Registration failed with code 409"
//        softAssert.assertTrue(app.getUser().isErrorMessagePresent());
// Обязательный вызов для выполнения всех soft-проверок
 //       softAssert.assertAll();
    }

}
