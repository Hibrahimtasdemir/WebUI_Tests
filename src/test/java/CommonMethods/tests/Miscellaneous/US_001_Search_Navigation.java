package CommonMethods.tests.Miscellaneous;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US_001_Search_Navigation extends POManager {
    @Test()
    @Severity(SeverityLevel.CRITICAL)
    @Description("22843 = Test for searching navigation area")

    public void Miscellaneous_Search_Navigation(){

        getMiscellaneous().openBrowser(Config.getProperty("url"));
        getMiscellaneous().getNavigationButton();
        Assert.assertTrue(getMiscellaneous().getBrowseNavigationPanel().isDisplayed());
        getMiscellaneous().clickAlphabetischModul();
        getMiscellaneous().OrderOfBereiche();
        getMiscellaneous().getAscendingButton();
        getMiscellaneous().getNavigationButton();
        getMiscellaneous().OrderOfBereiche();



    }

}
