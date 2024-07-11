package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US008_User_Edit_Functions extends POManager {

    @Test
    @Description("23143 User Edit Functions")
    @Severity(SeverityLevel.CRITICAL)

    public void TC001_User_Edit_Functions() {

        getBenutzerPage()
                .openBrowser(Config.getProperty("url"));
        getBenutzerPage()
                .writeSearchText("Benutzer");
        getBenutzerPage()
                .clickBenutzerBtn();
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
        getBenutzerPage().
                clickBtnFunktionen();
        getBenutzerPage()
                .clickBtn220Mitarbeit();
        getBenutzerPage()
                .clickBtnEdit();
        getBenutzerPage()
                .verifyDialogBoxName();
        //getBenutzerPage().getTextDialogBox();
        getBenutzerPage()
                .getBtnListBox();
        String[] expectedValues ={"Unbeschränkt gültig","Benutzerdefiniert","Aktuelle Woche","Aktueller Monat","Nächste Woche","Nächster Monat"};
        Assert.assertTrue(getBenutzerPage().getBtnDropDownList(expectedValues),"One or more of the expected values are not available.");
        getBenutzerPage().
                getBtnListBox();
        getBenutzerPage()
                .clickBtnAbbrechen();
        getBenutzerPage()
                .clickBtn220Lesen();
        getBenutzerPage()
                .clickBtnLöschen();
        getBenutzerPage()
                .clickBtnAbbrechen1();
        getBenutzerPage()
                .verifyDialogBoxName();
        getBenutzerPage()
                .clickBtnVerwerfen();

    }
}