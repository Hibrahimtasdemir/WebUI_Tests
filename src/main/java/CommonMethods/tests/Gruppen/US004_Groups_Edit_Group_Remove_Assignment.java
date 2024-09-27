package CommonMethods.tests.Gruppen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;

public class US004_Groups_Edit_Group_Remove_Assignment extends POManager {
    @Test
    @Description("23058 Groups_Edit_Group_Remove_Assignment")
    @Severity(SeverityLevel.CRITICAL)
    public void GruppenPage_Edit_Group_Remove_Assignment(){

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
            getGruppenPage().searchAssignmentForRemove("100 Lesen");
        } catch (Exception e) {
            System.out.println("An error occurred during searchAssignmentField: " + e.getMessage());
            // Optionally log the exception or take other actions if needed
        }
        getGruppenPage().clickGroupPanelBenutzer();
        getGruppenPage().clickGroupPanelGruppen();
        getGruppenPage().clickGroupNeuZuweisung();
        getGruppenPage().selectGroup("100 Lesen");
        getGruppenPage().clickUbernehmenButton();
        getGruppenPage().getAssignmentList();
        //getGruppenPage().buttonLöschenAssignment();
        //getGruppenPage().getAssignmentList();
        getGruppenPage().clickSpeichernButton();
        getGruppenPage().getNotificationPanel();
    }
}
