package com.phonebook.tests.tests;

import com.phonebook.data.ContactData;
import com.phonebook.data.UserData;
import com.phonebook.models.Contact;
import com.phonebook.models.User;
import com.phonebook.tests.core.TestBase;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class AddContactTests extends TestBase {

    @BeforeMethod(alwaysRun = true)
    public void precondition(){
        if(!app.getUser().isLoginLinkPresent()){
            app.getUser().clickOnSignOutButton();
        }
        app.getUser().clickOnLoginLink();
        //enter Email field
        app.getUser().fillLoginRegisterForm(new User()
                .setEmail(UserData.email)
                .setPassword(UserData.password));
        app.getUser().clickOnButtonLogin();

    }

    @Test(groups = "smoky")
    public void addContactPositiveTest(){
        //click on Add link
        app.getContact().clickOnAddLink();
        app.getContact().fillContactForm(new Contact()
                .setName(ContactData.name)
                .setSurname(ContactData.surname)
                .setPhone(ContactData.phone)
                .setEmail(ContactData.email)
                .setAddress(ContactData.address)
                .setDescription(ContactData.description));
        //click on Save button
        app.getContact().clickOnSaveButton();
        //assert by name(text)
        Assert.assertTrue(app.getContact().isContactCreatedByName(ContactData.name));
    }

    @AfterMethod(alwaysRun = true)
    public void postCondition(){
        //делаем метод для удаления ранее созданного контакта
        //click on Card
        app.getContact().removeContact();
    }

    @DataProvider
    public Iterator<Object[]>addNewContact() {

        List<Object[]> list = new ArrayList<>();
        list.add(new Object[]{"Oliver", "Kan", "1234567890", "Test1@gmail.com", "Berlin", "QA"});
        list.add(new Object[]{"Lev", "Kan", "12345678901", "Test1@gmail.com", "Berlin", "QA"});
        list.add(new Object[]{"Irina", "Kan", "123456789012", "Test1@gmail.com", "Berlin", "QA"});

        return list.iterator();
    }

    //dataProvider дает возможность один и тот же тест запускать с множеством разных данных (имя, телефон и т.д.)


        @DataProvider
    public Iterator<Object[]>addNewContactFromCsv() throws IOException {
            List<Object[]> list = new ArrayList<>();
            BufferedReader reader = new BufferedReader(new FileReader(new File("src/test/resources/ContactData.csv")));
            String line = reader.readLine();
            while (line != null) {
                String[] split = line.split(",");
                list.add(new Object[]{new Contact()
                        .setName(split[0])
                        .setSurname(split[1])
                        .setPhone(split[2])
                        .setEmail(split[3])
                        .setAddress(split[4])
                        .setDescription(split[5])});
                line = reader.readLine();
            }
                return list.iterator();
    }

    @Test(dataProvider = "addNewContactFromCsv")
    public void addContactPositiveTestFromCsv(Contact contact){
        //click on Add link
        app.getContact().clickOnAddLink();
        app.getContact().fillContactForm(contact);

        app.getContact().clickOnSaveButton();

        Assert.assertTrue(app.getContact().isContactCreatedByPhone(contact.getPhone()));//заменили имя на телефон т.к. разные телефоны в таблице
    }
}



