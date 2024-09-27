package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US004_User_Filter_Status extends POManager {


    @Test(priority = 4)
    @Severity(SeverityLevel.CRITICAL)
    @Description("23039 User Filtering Status")

    public void BenutzerPage_User_Filtering_Status() {

        getBenutzerPage().openBrowser(Config.getProperty("url"));
        getBenutzerPage().writeSearchText("Benutzer");
        getBenutzerPage().clickBenutzerBtn();
        getBenutzerPage().clickFilter();
        getBenutzerPage().clickStatusOptionMenu();
        Assert.assertTrue(getBenutzerPage().filteredList().isDisplayed());

    }
}
