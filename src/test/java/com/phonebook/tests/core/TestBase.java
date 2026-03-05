package com.phonebook.tests.core;

import com.phonebook.core.ApplicationManager;
import org.openqa.selenium.remote.Browser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Objects;

public class TestBase {


    protected static ApplicationManager app =
            new ApplicationManager(System.getProperty("browser", Browser.CHROME.browserName()));

    //нужен Logger версия org slf4j
    Logger logger = LoggerFactory.getLogger(TestBase.class);

    protected SoftAssert softAssert;

    @BeforeMethod
    public void startTest(Method method, Object[] p){
        logger.info("Start test {} with data: {}", method.getName(), Arrays.asList(p));
    }

    @BeforeSuite(alwaysRun = true) //аннотация будет отрабатывать единожды в одном окне
    public void setUp(){
        softAssert = new SoftAssert();
        app.init();

    }

    @AfterMethod
    public void stopTest(ITestResult result){
        if(result.isSuccess()){
            logger.info("PASSED:" + result.getMethod().getMethodName());
        }else {
            logger.error("FAILED: {} Screenshot: {}", result.getMethod().getMethodName(),
                    app.getContact().takeScreenshot() );
        }
        logger.info("Stop Test");
        logger.info("**********");
    }

    @AfterSuite(alwaysRun = true)
    public void tearDown(){
        app.stop();
    }
//для запуска группы тестов, предварительно добавили параметры в Test необходимых тестов
    @BeforeGroups("smoky")
    public void setUpSmokyGroup(){
        logger.info("Start smoky");
    }

    @AfterGroups("smoky")
    public void stopSmokyGroup(){
        logger.info("Stop smoky tests");
    }

}
