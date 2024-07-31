package CommonMethods.tests.Rollen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US001_Rollen_Menu extends POManager {

    @Test(priority = 19)
    @Severity(SeverityLevel.MINOR)
    @Description("23095 Rollen_Menu")

    public void RollenPage_User_Menu() {

        getRollenPage().openBrowser(Config.getProperty("url"));
        getRollenPage().writeSearchText("Rollen");
        getRollenPage().clickRollenBtn();
        Assert.assertTrue(getRollenPage().isSideBarDisplayed());
        // Liste_Kompakt

        getRollenPage().getUserListBtn();
        Assert.assertTrue(getRollenPage().getListeOptionMenu().isDisplayed());
        getRollenPage().getClickKompakte();
        getRollenPage().getList();
        getRollenPage().getUserListBtn();
        getRollenPage().getUserList1Btn();
        getRollenPage().getUserInfoBtn();
        // Fullscreen
        Assert.assertTrue(getRollenPage().getBlueRibbon().isDisplayed());
        Assert.assertTrue(getRollenPage().getSideBar().isDisplayed());

        getRollenPage().user_Fullscreen_Button();
        Assert.assertFalse(getRollenPage().isSideBarDisplayed());

        getRollenPage().user_Fullscreen_Button();
        Assert.assertTrue(getRollenPage().getBlueRibbon().isDisplayed());
        Assert.assertTrue(getRollenPage().getSideBar().isDisplayed());

    }


}


