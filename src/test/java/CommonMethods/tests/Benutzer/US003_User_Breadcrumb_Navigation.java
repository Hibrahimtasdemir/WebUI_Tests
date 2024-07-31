package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US003_User_Breadcrumb_Navigation extends POManager {


    @Test(priority = 3)
    @Severity(SeverityLevel.MINOR)
    @Description("23096 User_Breadcrumb_Navigation")

    public void BenutzerPage_User_Breadcrumb_Navigation() {

        getBenutzerPage().openBrowser(Config.getProperty("url"));
        getBenutzerPage().writeSearchText("Benutzer");
        getBenutzerPage().clickBenutzerBtn();
        getBenutzerPage().clickOrganisationsstruktur();
        Assert.assertTrue(getBenutzerPage().isSideBarDisplayed());
        getBenutzerPage().clickOrganisationsstruktur();
        //getBenutzerPage().setBtnDropDownRollen();
        Assert.assertTrue(getBenutzerPage().isBreadcrumbDisplayed());
        getBenutzerPage().setBtnDropDownBenutzer();
        Assert.assertTrue(getBenutzerPage().isBreadcrumbDisplayed());

    }
}
