package CommonMethods.tests.Rollen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US001_User_Menu extends POManager {

    @Test(description = "23095 User_Menu")

    public void TC_01_User_Menu() {

        getRollenPage()
                .openBrowser(Config.getProperty("url"));
        getRollenPage()
                .writeSearchText("Rollen");
        getRollenPage()
                .clickRollenBtn();
        Assert.assertTrue(getRollenPage().isSideBarDisplayed());

        // Liste_Kompakt

        getRollenPage()
                .getUserListBtn();
        Assert.assertTrue(getRollenPage().getListeOptionMenu().isDisplayed());

        getRollenPage()
                .getClickKompakte();
        getRollenPage()
                .getList();
        getRollenPage()
                .getUserListBtn();
        getRollenPage()
                .getUserList1Btn();
        getRollenPage()
                .getUserInfoBtn();


        // Fullscreen
        Assert.assertTrue(getRollenPage().getBlueRibbon().isDisplayed());
        Assert.assertTrue(getRollenPage().getSideBar().isDisplayed());

        getRollenPage()
                .user_Fullscreen_Button();
        Assert.assertFalse(getRollenPage().isSideBarDisplayed());

        getRollenPage()
                .user_Fullscreen_Button();
        Assert.assertTrue(getRollenPage().getBlueRibbon().isDisplayed());
        Assert.assertTrue(getRollenPage().getSideBar().isDisplayed());

    }


}


