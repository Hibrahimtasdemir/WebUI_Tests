package CommonMethods.tests.OrganizationEinheiten;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US001_OE_Tree_Expand extends POManager {

    @Test(priority = 15)
    @Description("22836 OE Tree Expand and Collapse")
    @Severity(SeverityLevel.CRITICAL)
    public void OE_Tree_Expand(){

        getOrganizationseinheiten().openBrowser(Config.getProperty("url"));
        getOrganizationseinheiten().writeSearchText("Organisationseinheiten");
        getOrganizationseinheiten().click_OE_Btn();
        Assert.assertTrue(getOrganizationseinheiten().getListOfOE().isDisplayed());
        getOrganizationseinheiten().clickBonneaOETree();
        getOrganizationseinheiten().clickBonneaOETree();
        getOrganizationseinheiten().clickBonneaOETree();
        getOrganizationseinheiten().clickSubdivisionAbteilung();
        getOrganizationseinheiten().clickSubdivisionAbteilung();
    }
}
