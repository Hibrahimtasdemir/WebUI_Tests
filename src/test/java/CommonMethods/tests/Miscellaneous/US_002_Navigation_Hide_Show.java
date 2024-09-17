package CommonMethods.tests.Miscellaneous;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US_002_Navigation_Hide_Show extends POManager {
    @Test()
    @Severity(SeverityLevel.CRITICAL)
    @Description("23008 = Test for navigation hide and show")

    public void Miscellaneous_Navigation_Hide_Show() {

        getMiscellaneous().openBrowser(Config.getProperty("url"));
        getMiscellaneous().getNavigationButton();
        Assert.assertTrue(getMiscellaneous().getBrowseNavigationPanel().isDisplayed());

        getMiscellaneous().hoverOverChevronButton();
        String tooltipText = getMiscellaneous().getToolTipText();
        Assert.assertEquals(tooltipText,"Ausblenden", "Tool tip does not match exact");
        getMiscellaneous().hoverOverChevronButtonClick();
        getMiscellaneous().hoverOverHamburgerButton();
        String anzeigeText = getMiscellaneous().getAnzeigeText();
        Assert.assertEquals(anzeigeText, "Anzeigen", "Anzeige text does not match");

    }
}
