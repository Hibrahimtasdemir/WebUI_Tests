package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US019_User_Edit_New_Assignment extends POManager {
    @Test
    @Description("23158 User Edit New Assignment")
    @Severity(SeverityLevel.CRITICAL)

    public void TC001_User_Edit_New_Assignment() {
        getBenutzerPage()
                .openBrowser(Config.getProperty("url"));
        getBenutzerPage()
                .writeSearchText("Benutzer");
        getBenutzerPage()
                .clickBenutzerBtn();
        getBenutzerPage()
                .clickFilter();
        String btnStichwortFilter = "Selim";
        for (int i = 0; i < btnStichwortFilter.length(); i++) {
            char letter = btnStichwortFilter.charAt(i);
            getBenutzerPage().getClickFilterText(String.valueOf(letter));
        }
        getBenutzerPage().clickFirstCheckBox();
        getBenutzerPage().clickBtnBearbeiten();
        Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed());
        getBenutzerPage().clickBtnFunktionen();
        getBenutzerPage().clickNeueZuweisung();
        getBenutzerPage().verifyDialogBoxName();
        getBenutzerPage().selectMultiBenutzerAdd("220 Mitarbeit","999 Prüfer");

        getBenutzerPage().setGultigkeitArea();
        String[] expectedValues = {"Unbeschränkt gültig", "Benutzerdefiniert", "Aktuelle Woche",
                "Aktueller Monat", "Nächste Woche", "Nächster Monat"};
        Assert.assertTrue(getBenutzerPage().getListOfAll(expectedValues), "One or more of the expected values are not available.");

        getBenutzerPage().getUnbeschranktGultig();
        getBenutzerPage().setGultigkeitArea();
        getBenutzerPage().setBenutzerDefiniert();
        Assert.assertTrue(getBenutzerPage().getDatePickerControl().isDisplayed());

        getBenutzerPage().setGultigkeitArea();
        getBenutzerPage().setAktuelleWoche();
        Assert.assertTrue(getBenutzerPage().btnUbernehmen().isEnabled());
        Assert.assertTrue(getBenutzerPage().getDatePickerControl().isDisplayed());

        getBenutzerPage().setGultigkeitArea();
        getBenutzerPage().setAktuellerMonat();
        Assert.assertTrue(getBenutzerPage().btnUbernehmen().isEnabled());
        Assert.assertTrue(getBenutzerPage().getDatePickerControl().isDisplayed());

        getBenutzerPage().setGultigkeitArea();
        getBenutzerPage().setNächsteWoche();
        Assert.assertTrue(getBenutzerPage().btnUbernehmen().isEnabled());
        Assert.assertTrue(getBenutzerPage().getDatePickerControl().isDisplayed());

        getBenutzerPage().setGultigkeitArea();
        getBenutzerPage().setNächsterMonat();
        Assert.assertTrue(getBenutzerPage().btnUbernehmen().isEnabled());
        Assert.assertTrue(getBenutzerPage().getDatePickerControl().isDisplayed());

        getBenutzerPage().setGultigkeitArea();
        getBenutzerPage().setBenutzerDefiniert();
        getBenutzerPage().getChooseEndDatum("31.12.2024");
        getBenutzerPage().btnUbernehmen().click();
        Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed());

        getBenutzerPage().clickBtnSpeichern();
        getBenutzerPage().getPopUpMessage();


        getBenutzerPage().clickBtnCheckMark();
        getBenutzerPage().clickBtnBearbeiten();
        Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed());

<<<<<<< HEAD
        getBenutzerPage().clickFunktionenSuchen("");
=======
        getBenutzerPage().clickFungktionenSuchen("");
>>>>>>> 8add457889f94cc1fe37f8f2bdfeea3d24a7a0ab
        getBenutzerPage().clickBtnSpeichern();
        getBenutzerPage().getPopUpMessage();

    }

}
