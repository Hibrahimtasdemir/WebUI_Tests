package CommonMethods.tests.OrganizationEinheiten;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US003_OE_Fullscreen extends POManager {
    @Test(priority = 17)
    @Description("22995 OE Full Screen")
    @Severity(SeverityLevel.MINOR)
    public void OE_Fullscreen(){

        getOrganizationseinheiten().openBrowser(Config.getProperty("url"));
        getOrganizationseinheiten().writeSearchText("Organisationseinheiten");
        getOrganizationseinheiten().click_OE_Btn();
        Assert.assertTrue(getOrganizationseinheiten().getBlueRibbon().isDisplayed());
        Assert.assertTrue(getOrganizationseinheiten().getSideBar().isDisplayed());
        getOrganizationseinheiten().OE_Fullscreen_Button();
        Assert.assertFalse(getOrganizationseinheiten().isSideBarDisplayed());
        getOrganizationseinheiten().OE_Fullscreen_Button();
        Assert.assertTrue(getOrganizationseinheiten().getBlueRibbon().isDisplayed());
        Assert.assertTrue((getOrganizationseinheiten().getSideBar().isDisplayed()));
    }
}
