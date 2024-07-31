package CommonMethods.tests.OrganizationEinheiten;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US002_OE_Breadcrumb_Navigation extends POManager {
    @Test(priority = 16)
    @Description("22993 OE Breadcrumb Navigation")
    @Severity(SeverityLevel.CRITICAL)
    public void OE_Breadcrumb_Navigation(){
        getOrganizationseinheiten().openBrowser(Config.getProperty("url"));
        getOrganizationseinheiten().writeSearchText("Organisationseinheiten");
        getOrganizationseinheiten().click_OE_Btn();
        getOrganizationseinheiten().setBreadcrumbIcon();
        String actualStruktur = getOrganizationseinheiten().getListOfOrganizationStruktur();
        String[] expectedStruktur = {"Benutzer", "Funktionen", "Rollen", "Gruppen", "Organisationseinheiten", "Synchronisierung"};
        for (String expected : expectedStruktur) {
            Assert.assertTrue(actualStruktur.contains(expected), "Breadcrumb value " + expected + "' is missing in the list.");
        }
        getOrganizationseinheiten().setBreadcrumbIcon();
        getOrganizationseinheiten().setBreadcrumbIcon();
        getOrganizationseinheiten().breadcrumbElements();


    }
}
