package CommonMethods.tests.OrganizationEinheiten;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US004_OE_View extends POManager {
    private static final Logger logger = LogManager.getLogger(US004_OE_View.class);

    @Test (priority = 18)
    @Description("22997 OE View")
    @Severity(SeverityLevel.MINOR)
    public void OE_View() {
        logger.info("Starting test case TC_01_OE_View");

        try {
            logger.debug("Opening browser with URL: " + Config.getProperty("url"));
            getOrganizationseinheiten().openBrowser(Config.getProperty("url"));

            logger.debug("Writing search text 'Organisationseinheiten'");
            getOrganizationseinheiten().writeSearchText("Organisationseinheiten");

            logger.debug("Clicking OE button");
            getOrganizationseinheiten().click_OE_Btn();

            Assert.assertTrue(getOrganizationseinheiten().getListOfOE().isDisplayed(), "List of OE is not displayed");
            logger.info("List of OE is displayed successfully");

            logger.debug("Clicking Bonnea OE Tree");
            getOrganizationseinheiten().clickBonneaOETree();

            logger.debug("Switching to Liste view");
            getOrganizationseinheiten().buttonListeView();

            logger.debug("Switching to Kompakt view");
            getOrganizationseinheiten().buttonKompaktView();

            logger.debug("Switching back to Kompakt view");
            getOrganizationseinheiten().buttonKompaktView();

            logger.debug("Switching back to Liste view");
            getOrganizationseinheiten().buttonListeView();
        } catch (Exception e) {
            logger.error("An error occurred during the test execution: ", e);
            throw e;
        }

        logger.info("Test case TC_01_OE_View completed");
    }
}
