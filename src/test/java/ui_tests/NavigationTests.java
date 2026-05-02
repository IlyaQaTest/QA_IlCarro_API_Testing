package ui_tests;

import manager.ApplicationManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.SearchPage;
import utils.enums.FooterMenuItem;


public class NavigationTests extends ApplicationManager {

    @Test(groups = "smoke")
    public void iconFacebookNavigationTest(){
        Assert.assertTrue(new SearchPage(getDriver()).clickIconFooter
                (FooterMenuItem.ICON_FACEBOOK,"Facebook"));
    }
    @Test
    public void iconTelegramNavigationTest(){
        Assert.assertTrue(new SearchPage(getDriver()).clickIconFooter
                (FooterMenuItem.ICON_TELEGRAM,"Telegram Messenger"));
    }
    @Test
    public void iconVkNavigationTest(){
        Assert.assertTrue(new SearchPage(getDriver()).clickIconFooter
                (FooterMenuItem.ICON_VK,"VK | Welcome"));
    }
    @Test
    public void iconInstagramNavigationTest(){
        Assert.assertTrue(new SearchPage(getDriver()).clickIconFooter
                (FooterMenuItem.ICON_INSTAGRAM,"Instagram"));
    }
    @Test
    public void iconSlackNavigationTest(){
        Assert.assertTrue(new SearchPage(getDriver()).clickIconFooter
                (FooterMenuItem.ICON_SLACK,"Slack"));
    }
}
