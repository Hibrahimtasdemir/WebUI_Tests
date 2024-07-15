package CommonMethods.tests.Rollen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US002_User_Content extends POManager {
    @Test(description = "23094 Rollers_Content")

    public void RollenPage_User_Content() {

        getRollenPage()
                .openBrowser(Config.getProperty("url"));
        getRollenPage()
                .writeSearchText("Rollen");
        getRollenPage()
                .clickRollenBtn();
        Assert.assertTrue(getRollenPage().isSideBarDisplayed());
        getRollenPage()
                .getRollenName();
        getRollenPage()
                .getDropdownMenu();
        Assert.assertTrue(getRollenPage().isSideBarDisplayed());
        getRollenPage().
                getAbsteigendSortieren();
        getRollenPage()
                .getAufsteigendSortieren();
        Assert.assertTrue(getRollenPage().isSideBarDisplayed());

        }

    }


