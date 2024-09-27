package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US017_User_Content_Functions extends POManager {
    @Test
    @Description("23269 User Content Functions")
    @Severity(SeverityLevel.CRITICAL)

    public void BenutzerPage_User_Content_Functions() {
        getBenutzerPage().openBrowser(Config.getProperty("url"));
        getBenutzerPage().writeSearchText("Benutzer");
        getBenutzerPage().clickBenutzerBtn();
        getBenutzerPage().clickFilter();

        String btnStichwortFilter = "Selim.Durmus";
        for (int i = 0; i < btnStichwortFilter.length(); i++) {
            char letter = btnStichwortFilter.charAt(i);
            getBenutzerPage().getClickFilterText(String.valueOf(letter));
        }

        getBenutzerPage().clickFirstCheckBox();
        getBenutzerPage().clickBtnBearbeiten();
        Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed());

        try {
            getBenutzerPage().löschenFunctionenZuweisung3("999 Lesen");
        } catch (Exception e) {
            System.out.println("An error occurred during searchAssignmentField: " + e.getMessage());
            // Optionally log the exception or take other actions if needed
        }
        getBenutzerPage().clickSpeichernButton();
        getBenutzerPage().clickBtnBearbeiten();
        getBenutzerPage().clickBtnFunktionen();
        getBenutzerPage().clickNeueZuweisung();
        getBenutzerPage().selectBenutzerFunktionen("999 Lesen");
        getBenutzerPage().clickBtnUbernehmen();
        getBenutzerPage().clickBtnSpeichern();
        getBenutzerPage().getPopUpMessage();
        //getBenutzerPage().clickBtnBearbeiten();
        //Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed());
        //getBenutzerPage().clickFunktionenDelete("");
        //getBenutzerPage().clickBtnSpeichern();
        //getBenutzerPage().getPopUpMessage();

    }
}