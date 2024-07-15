package CommonMethods.tests.Gruppen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US005_Groups_Edit_Group_Add_Group extends POManager {
    @Test
    @Description("23062 Groups_Edit_Group_Add_Group")
    @Severity(SeverityLevel.CRITICAL)
    public void GruppenPage_Edit_Group_Add_Group(){

        getGruppenPage().openBrowser(Config.getProperty("url"));
        getGruppenPage().writeSearchText("Gruppen");
        getGruppenPage().clickGruppenBtn();
        getGruppenPage().clickFilterIcon();
        String searchString = "GroupT";
        for (char c :searchString.toCharArray()){
            getGruppenPage().keywordFilter(c);
        }
        getGruppenPage().clickFirstCheckBox();
        getGruppenPage().getEditButton();
        getGruppenPage().clickGroupPanelGruppen();
        try {
            getGruppenPage().searchAssignmentField("120 Lesen");
        } catch (Exception e) {
            System.out.println("An error occurred during searchAssignmentField: " + e.getMessage());
            // Optionally log the exception or take other actions if needed
        }
        getGruppenPage().clickGroupPanelBenutzer();
        getGruppenPage().clickGroupPanelGruppen();
        getGruppenPage().clickGroupNeuZuweisung();
        Assert.assertTrue(getGruppenPage().getGroupUserAddPanel().isDisplayed());;
        getGruppenPage().selectGroupAdd("120 Lesen");
        getGruppenPage().clickUbernehmenButton();
        getGruppenPage().clickSpeichernButton();
        getGruppenPage().getNotificationPanel();
        getGruppenPage().getEditButton();
        getGruppenPage().theLastViewAfterUpdate();

        /*
        getGruppenPage().buttonLöschenAssignment();
        getGruppenPage().clickSpeichernButton();
         */



    }
}
