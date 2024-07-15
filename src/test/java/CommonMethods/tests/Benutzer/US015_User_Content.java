package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US015_User_Content extends POManager {
    @Test
    @Description("23246 User Content")
    @Severity(SeverityLevel.CRITICAL)

    public void BenutzerPage_User_Content() {

        getBenutzerPage()
                .openBrowser(Config.getProperty("url"));
        getBenutzerPage()
                .writeSearchText("Benutzer");
        getBenutzerPage()
                .clickBenutzerBtn();
        Assert.assertTrue(getBenutzerPage().getUserMainPage().isDisplayed());
        getBenutzerPage().testMenuWidth();

    }
}
