package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US011_User_Edit_Info_Icon extends POManager {
    @Test
    @Description("23146 User Edit Info Icon")
    @Severity(SeverityLevel.MINOR)

    public void BenutzerPage_User_Edit_Info_Icon() {

        getBenutzerPage().openBrowser(Config.getProperty("url"));
        getBenutzerPage().writeSearchText("Benutzer");
        getBenutzerPage().clickBenutzerBtn();
        getBenutzerPage()
                .clickFilter();
        String btnStichwortFilter = "Selim.Durmus";
        for (int i = 0; i < btnStichwortFilter.length(); i++) {
            char letter = btnStichwortFilter.charAt(i);
            getBenutzerPage().getClickFilterText(String.valueOf(letter));
        }
        getBenutzerPage().clickFirstCheckBox();
        getBenutzerPage().clickBtnBearbeiten();
        Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed());
        getBenutzerPage().getBtnInfo();
        getBenutzerPage().verifyDialogBoxName();
        getBenutzerPage().getInternalIdText();
        getBenutzerPage().clickCopyButton();
        String internalId = getBenutzerPage().getInternalIdText();
        Assert.assertNotNull(internalId, "External ID is not copied successfully");

    }
}
