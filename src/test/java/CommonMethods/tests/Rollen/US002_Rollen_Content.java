package CommonMethods.tests.Rollen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US002_Rollen_Content extends POManager {
    @Test(priority = 20)
    @Severity(SeverityLevel.MINOR)
    @Description("23094 Rollers_Content")

    public void RollenPage_User_Content() {

        getRollenPage().openBrowser(Config.getProperty("url"));
        getRollenPage().writeSearchText("Rollen");
        getRollenPage().clickRollenBtn();
        Assert.assertTrue(getRollenPage().isSideBarDisplayed());
        getRollenPage().getRollenName();
        getRollenPage().getDropdownMenu();
        Assert.assertTrue(getRollenPage().isSideBarDisplayed());
        getRollenPage().getAbsteigendSortieren();
        getRollenPage().getAufsteigendSortieren();
        Assert.assertTrue(getRollenPage().isSideBarDisplayed());

        }

    }


