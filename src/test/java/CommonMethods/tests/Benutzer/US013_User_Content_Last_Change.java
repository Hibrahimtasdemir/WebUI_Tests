package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US013_User_Content_Last_Change extends POManager {
    @Test
    @Description("23271 User Content Last Change")
    @Severity(SeverityLevel.CRITICAL)

    public void BenutzerPage_User_Content_Last_Change() {

        getBenutzerPage()
                .openBrowser(Config.getProperty("url"));
        getBenutzerPage()
                .writeSearchText("Benutzer");
        getBenutzerPage()
                .clickBenutzerBtn();
        getBenutzerPage().clickLetzteÄnderungMain();
        Assert.assertTrue(getBenutzerPage().verifyLetzteÄnderung().isDisplayed());
        getBenutzerPage().clickAufsteigendSortieren();
        Assert.assertTrue(getBenutzerPage().getVerifyAufsteigendSortieren().isDisplayed());
        getBenutzerPage().clickLetzteÄnderungMain();
        getBenutzerPage().clickAbsteigendSortieren();
        Assert.assertTrue(getBenutzerPage().getVerifyAufsteigendSortieren().isDisplayed());
        getBenutzerPage().clickBtnCheckMark();
        getBenutzerPage().getClickAktionen();
        Assert.assertTrue(getBenutzerPage().getVerifyBtnBearbeiten().isDisplayed());

    }
}
