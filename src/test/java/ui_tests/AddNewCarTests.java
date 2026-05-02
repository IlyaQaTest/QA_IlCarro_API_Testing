package ui_tests;

import dto.Car;
import dto.User;
import manager.ApplicationManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LetTheCarWorkPage;
import pages.LoginPage;
import pages.PopUpPage;
import pages.SearchPage;
import utils.CarFactory;
import utils.enums.HeaderMenuItem;

import static utils.PropertiesReader.getProperty;

public class AddNewCarTests extends ApplicationManager {
    SearchPage searchPage;
    LoginPage loginPage;
    LetTheCarWorkPage letTheCarWorkPage;

    @BeforeMethod(alwaysRun = true)
    public void openLetTheCarWorkPage() {
        searchPage = new SearchPage(getDriver());
        User user = User.builder()
                .email(getProperty("base.properties", "login")).
                password(getProperty("base.properties", "password")).
                build();
        SearchPage searchPage = new SearchPage(getDriver());
        loginPage = searchPage.clickButtonHeader
                (HeaderMenuItem.LOGIN);
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.typeLoginForm(user);
        loginPage.clickBtnYalla();
        loginPage.clickBtnOk();
        letTheCarWorkPage = searchPage.clickButtonHeader
                (HeaderMenuItem.LET_THE_CAR_WORK);

    }

    @Test(groups = "smoke")
    public void addNewCarPositiveTest() {
        Car car = CarFactory.positiveCar();
        letTheCarWorkPage.typeAddNewCarForm(car);
        letTheCarWorkPage.typeImage("carimage.jpg");
        searchPage.pause(5);
        letTheCarWorkPage.clickBtnSubmit();
        Assert.assertTrue(new PopUpPage(getDriver())
                .isTextInPopUpMessagePresent("must not be blank"));
    }

}
