package CommonMethods.pages;

import CommonMethods.pagefactory.Base;
import CommonMethods.utils.BrowserUtils;
import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.Browser;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import static CommonMethods.pagefactory.Annotations.driver;


public class FunctionPage extends Base {

    @FindBy(xpath = "//input[@placeholder='Navigation durchsuchen']")
    private WebElement txtSearchbox;
    public void writeSearchText(String searchText) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(txtSearchbox));
            txtSearchbox.clear();
            txtSearchbox.sendKeys(searchText);

    }
    @FindBy(css = ".highlighted.highlighted-211")
    private WebElement btnFunction;
    public void clickFunctionBtn() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(btnFunction));
        if (btnFunction.isEnabled()) {
            btnFunction.click();
            BrowserUtils.waitForVisibility(mainMenuBar, 5);
        }
    }
    @FindBy(xpath = "//button[@title='Bearbeiten']")
    private WebElement btnEdit;
    public WebElement getBtnEdit() {
        BrowserUtils.waitFor(5);
        btnEdit.click();
        return btnEdit;
    }
    @FindBy(css = "div#commandBarContainer")
    private WebElement mainMenuBar;
    public WebElement getMainMenuBar() {
        return mainMenuBar;
    }
    @FindBy(xpath = "//button[@type='button' and @role='menuitem' and @aria-expanded='false' and @aria-haspopup='true']")   //*[text()='Liste']
    private WebElement listMenu;
    @FindBy(css = "div.ms-DetailsList")
    private WebElement listTable;
    public WebElement getListTable() {
        return listTable;
    }
    public void selectListView() {
        listMenu.click();
        BrowserUtils.waitForVisibility(listPanel, 2);

        if (listView.isEnabled()) {
            listView.click();
            BrowserUtils.waitForVisibility(listTable, 3);
        }
    }
    @FindBy(css = "div.ms-DetailsList.ms-DetailsList--Compact")
    private WebElement compactTable;
    @FindBy(xpath = "//li[@role='presentation'][2]")
    private WebElement compactView;
    @FindBy(xpath = "//li[@role='presentation'][1]")
    private WebElement listView;
    @FindBy(css = "ul.ms-ContextualMenu-list")
    private WebElement listPanel;
    public void selectCompactView() {
        BrowserUtils.waitFor(3);
        controlledClick(listMenu, listPanel);
        BrowserUtils.waitForVisibility(listPanel, 3);
        if (compactView.isEnabled()) {
            compactView.click();
            BrowserUtils.waitForVisibility(compactTable, 5);
        }
    }
    public void controlledClick(WebElement element, WebElement control) {
        try {
            BrowserUtils.waitForClickability(element, 3);
            if (element.isEnabled()) {
                element.click();
            }

        } catch (Exception ex) {
            System.out.println("Can not click element: " + ex.getMessage());
            element.click();
        }
        BrowserUtils.waitForVisibility(control, 5);
    }
    @FindBy(css = "span.ms-Dialog-action>button")
    private WebElement btnCreateFunction;
    public WebElement getBtnCreateFunction() {
        BrowserUtils.waitFor(2);
        if (btnCreateFunction.isEnabled()) {
            btnCreateFunction.click();
        }
        return btnCreateFunction;
    }
    @FindBy(xpath = "(//button[contains(@class,'ms-ComboBox-CaretDown-button')])[1]")
    private WebElement comboBoxOrganisation;
    //css = "div.ms-ComboBox-container:nth-child(1)>div"
    // @FindBy(css = "div.ms-ComboBox-container:nth-child(1) input")
    //private WebElement comboBoxOrganizationEinheit;
    @FindBy(css = "div.ms-ComboBox-container:nth-child(2) input")
    private WebElement comboBoxRole;
    @FindBy(xpath = "//span[text()='Lesen']")
    private WebElement cbbRoleLesen;
    @FindBy(xpath = "(//div[@class='ms-List-page'])[2]")
    private WebElement functionRoleList;
    @FindBy(xpath = "//button[@title='Hinzufügen']")
    private WebElement btnHinzufugen;
    @FindBy(xpath = "(//div[@role='radio'])[1]")
    private WebElement functionCheckBox;
    @FindBy(xpath = "(//div[@role='radio'])[2]")
    private WebElement functionCheckBoxForRemove;
    @FindBy(xpath = "(//div[@role='radio'])[3]")
    private WebElement functionCheckBoxForDropdown;
    @FindBy(xpath = "(//i[@data-icon-name='MoreVertical'])[3]")
    private WebElement functionDropdown;
    @FindBy(xpath = "//button[@title='Löschen']")
    private WebElement btnLoschen;
    @FindBy(xpath = "(//button[@title='Löschen'])[2]")
    private WebElement btnLoschen2;
    @FindBy(css = "span.ms-Dialog-action:nth-child(1)")
    private WebElement confirmLoschen;
    @FindBy(xpath = "(//input[@type='text'])[2]")
    private WebElement chooseEndDatum;
    @Getter
    @FindBy(xpath = "(//div[starts-with(@class,'ms-Stack root')])[4]")
    private WebElement datePickerControl;
    @FindBy(css = "span.ms-Dialog-action:nth-child(1)")
    private WebElement btnUbernehmen;
    @FindBy(css = "span.ms-Dialog-action:nth-child(1)")
    private WebElement clickUbernehmen;
    @FindBy(xpath = "/html/body/div[1]/div/div[3]/div[2]/div[5]/div/div/div/div/div[2]/div/div[3]/div/div/button[1]/span/span/span")   //span[contains(text(),'Speichern')]
    private WebElement clickSpeichern;
    @FindBy(xpath = "//span[contains(text(),'Unbeschränkt gültig')]")
    private WebElement unbeschranktGultig;
    @FindBy(xpath = "//span[contains(text(),'Benutzerdefiniert')]")
    private WebElement benutzerDefiniert;
    @FindBy(xpath = "//span[contains(text(),'Aktuelle Woche')]")
    private WebElement aktuelleWoche;
    @FindBy(xpath = "//span[contains(text(),'Aktueller Monat')]")
    private WebElement aktuellerMonat;
    @FindBy(xpath = "//span[contains(text(),'Nächste Woche')]")
    private WebElement nächsteWoche;
    @FindBy(xpath = "//span[contains(text(),'Nächster Monat')]")
    private WebElement nächsterMonat;
    @FindBy(xpath = "//div[contains(text(),'Ibrahim.Tasdemir')]")
    private WebElement userNameVerify;

    @FindBy(xpath = "//div[contains(@class, 'root')]/div[text()='104']")
    private WebElement clickOn104;
    public WebElement getClickOn104() {
        BrowserUtils.waitFor(6);
        clickOn104.click();
        return clickOn104;
    }
    @FindBy(css = ".ms-Dropdown")
    private WebElement gultigkeitArea;
    @FindBy(css = ".ms-Suggestions-itemButton")
    private WebElement clickOnUser;
    @FindBy(xpath = "//input[@aria-haspopup='listbox']")
    private WebElement addUserInput;
    @FindBy(css = ".ms-Modal-scrollableContent")
    private WebElement functionUserAddPanel;
    @FindBy(css = ".ms-Panel-main")
    private WebElement functionEditPanel;
    @FindBy(css = "button[type='button'][role='menuitem'][aria-label='Filter']")
    private WebElement filterIcon;
    @FindBy(xpath = "//input[@placeholder='Nach Stichwort filtern']")
    private WebElement stichwortFilternField;
    @FindBy(css = ".ms-List-page")
    private WebElement filteredList;
    @FindBy(xpath = "//i[@data-icon-name='ChevronRight']")
    private WebElement breadcrumbIcon;
    @FindBy(xpath = "//span[contains(text(), 'Neue Zuweisung')]")
    private WebElement functionNeueZuweisung;
    @FindBy(xpath = ".//button[@role='option']")
    private List<WebElement> listOfTimeAssignments;
    @FindBy(xpath = "//li[@role='presentation']")
    private List<WebElement> listOfOrganizationStruktur;
    @FindBy(xpath = "(//button[contains(@class,'ms-ContextualMenu-link')])[4]")
    private WebElement clickBreadcrumb;
    @FindBy(css = ".ms-Persona-details")
    private WebElement newCreatedAssignment;
    @FindBy(css = ".Toastify")
    private WebElement notificationPanel;
    @FindBy(css = ".ms-Panel-navigation")
    private WebElement memberAndUpdate;
    @FindBy(css = ".ms-Persona-details")
    private WebElement functionEmptyPanel;
    @FindBy(xpath = "//span[text()='Herunterladen']")
    private WebElement btnHerunterladen;
    @FindBy(xpath = "//div[@data-focuszone-id='FocusZone2']")
    private WebElement blueRibbon;
    @FindBy(css = "#contentContainer")
    private WebElement sideBar;
    @FindBy(xpath = "//button[@aria-label='Vollbildschirm']")
    private WebElement btnFullScreen;
    @FindBy(css = ".navbarContent")
    private List<WebElement> sideBarControlElement;
    @FindBy(xpath = "(//span[text()='Organisationseinheit'])[1]")
    private WebElement organizationEinheitFilter;
    @FindBy(xpath = "(//span[text()='Rolle'])[1]")
    private WebElement rolleFilter;
    @FindBy(xpath = "//i[@data-icon-name='CheckMark']")
    private List<WebElement> checkboxOrganizationEinheit;
    @FindBy(xpath = "//i[@data-icon-name='CheckMark']")
    private List<WebElement> checkboxRolle;
    @FindBy(css = ".ms-DetailsList-contentWrapper")
    private WebElement contentWrapper;
    @FindBy(xpath = "(//span[text()='Abbrechen'])[2]")
    private WebElement btnAbbrechen;
    @FindBy(css = "ul.ms-ContextualMenu-list")
    private WebElement BearbeitenUndLoschenDisplay;
    @FindBy(xpath = "(//input[contains(@class,'ms-SearchBox-field')])[2]")
    private WebElement searchAssignment;

    public void searchAssignmentField(String searchUser){
        BrowserUtils.waitFor(2);
        BrowserUtils.clickWithJS(searchAssignment);
        searchAssignment.sendKeys(searchUser);
    }
    public void setClickAbbrechen() {
        BrowserUtils.waitFor(2);
        btnAbbrechen.click();
    }

    public WebElement getBearbeitenUndLoschenDisplay() {
        return BearbeitenUndLoschenDisplay;
    }

    public void setFunctionDropdown() {
        BrowserUtils.waitFor(2);
        functionDropdown.click();
    }

    public WebElement getContentWrapper() {
        BrowserUtils.waitFor(2);
        return contentWrapper;
    }

    public List<WebElement> clickCheckBoxRolle() {
        BrowserUtils.waitFor(2);
        for (WebElement checkbox : checkboxRolle) {
            checkbox.click();
        }
        return checkboxRolle;
    }

    public List<WebElement> clickCheckBoxOrganizationEinheit() {
        BrowserUtils.waitFor(2);
        for (WebElement checkbox : checkboxOrganizationEinheit) {
            checkbox.click();
        }
        return checkboxOrganizationEinheit;
    }
       /* for (int i = 0; i < 3 && i < checkboxOrganizationEinheit.size(); i++) {
            checkboxOrganizationEinheit.get(i).click();
            break;
            //return clickCheckBoxOrganizationEinheit(); // checkboxOrganizationEinheit.isEmpty() ? null : checkboxOrganizationEinheit.get(0);
        }*/


    public void clickRolleFiltern() {
        BrowserUtils.waitFor(2);
        rolleFilter.click();
    }

    public void clickOrganizationEinheitFiltern() {
        BrowserUtils.waitFor(2);
        organizationEinheitFilter.click();
    }

    public boolean isSideBarDisplayed() {
//        BrowserUtils.waitForVisibility(sideBarControlElement,10);
        BrowserUtils.waitFor(2);
        if (sideBarControlElement.size() == 0) // bu element yoktur
        {
            return false;
        } else {
            return true;
        }
    }

    /**
     * User click Fullscreen button
     */
    public void function_Fullscreen_Button() {
        BrowserUtils.waitFor(2);
        btnFullScreen.click();
    }

    public WebElement getSideBar() {
        BrowserUtils.waitForVisibility(sideBar, 3);
        return sideBar;
    }

    public WebElement getBlueRibbon() {
        BrowserUtils.waitFor(2);
        return blueRibbon;
    }



    public WebElement setBtnHerunterladen() {
        BrowserUtils.waitFor(2);
        btnHerunterladen.click();
        return btnHerunterladen;
    }

    public void setFunctionEmptyPanel() {
        BrowserUtils.waitFor(2);
        if (!functionEmptyPanel.isDisplayed()) {
            System.out.println("No assignment");
        }
    }

    public WebElement getMemberAndUpdate() {
        BrowserUtils.waitFor(2);
        System.out.println(memberAndUpdate.getText());
        return memberAndUpdate;
    }

    public WebElement getNewCreatedAssignment() {
        BrowserUtils.waitFor(2);
        System.out.println(newCreatedAssignment.getText());
        return newCreatedAssignment;
    }

    public WebElement getNotificationPanel() {
        BrowserUtils.waitFor(5);
        System.out.println(notificationPanel.getText());
        return notificationPanel;
    }

    public void getClickBreadcrumb() {
        BrowserUtils.waitFor(2);
        BrowserUtils.clickWithJS(clickBreadcrumb);
    }

    public String getListOfOrganizationStruktur() {
        BrowserUtils.waitFor(2);
        StringBuilder actualStruktur = new StringBuilder();
        for (WebElement breadcrumb : listOfOrganizationStruktur) {
            actualStruktur.append(breadcrumb.getText()).append(", ");
            System.out.println(breadcrumb.getText());
        }
        return actualStruktur.toString().trim();
    }

    public boolean getListOfTimeAssignments(String[] expectedValues) {
        BrowserUtils.waitFor(2);

        for (String expectedValue : expectedValues) {
            boolean found = false;
            for (WebElement option : listOfTimeAssignments) {
                if (option.getText().equals(expectedValue)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }
    public String getValidElementText(String expectedPrefix) {
        BrowserUtils.waitFor(2);

        for (WebElement element : listOfTimeAssignments) {
            String text = element.getText();
            if (text.startsWith(expectedPrefix)) {
                return text;
            }
        }

        return "No element found with prefix: " + expectedPrefix;
    }

    public void getChooseEndDatum(String endDatumAuswahlen) {
        chooseEndDatum.sendKeys(endDatumAuswahlen);
        BrowserUtils.waitFor(2);
        Assert.assertTrue(getButtonUbernehmen().isEnabled());
    }



    public void setBreadcrumbIcon() {
        BrowserUtils.waitFor(2);
        breadcrumbIcon.click();
    }

    public void setFilterIcon() {
        BrowserUtils.waitFor(10);
        BrowserUtils.clickWithJS(filterIcon);
    }
    /*public void searchAssignmentField(String searchGroup){
        BrowserUtils.waitFor(2);
        BrowserUtils.clickWithJS(searchAssignment);
        searchAssignment.sendKeys(searchGroup);
        try {
            if (groupNameVerifyAssignment.isDisplayed()) {
                buttonLöschenAssignment();
            } else {
                System.out.println("Group name " + searchGroup + "not found");
            }
        }catch(NoSuchElementException | TimeoutException e){
            System.out.println("Group name " + searchGroup + "not found");

        }
    }*/
    @FindBy(xpath = "(//button[@title='Löschen'])[2]")
    private WebElement btnLoschenAssignment;

    public void buttonLöschenAssignment(){
        BrowserUtils.waitFor(3);
        Actions action = new Actions(driver);
        action.click(btnLoschenAssignment).build().perform();
    }
    @FindBy(xpath = "//div[contains(text(),'Ibrahim.Tasdemir')]")
    private WebElement functionUserVerify;

    public void löschenFunctionUser(String searchUser){
        BrowserUtils.waitFor(2);
        BrowserUtils.clickWithJS(searchAssignment);
        searchAssignment.sendKeys(searchUser);
        try{
            if(functionUserVerify.isDisplayed()){
                buttonLöschenAssignment();
            }else{
                System.out.println("Function User " + searchUser + "not found");
            }
        }catch(NoSuchElementException | TimeoutException e){
            System.out.println("Function User " + searchUser + "not found");
        }

    }

    public void keywordFilter(char keyword){
        BrowserUtils.waitFor(2);
        stichwortFilternField.sendKeys(String.valueOf(keyword));
    }

    public WebElement filteredList() {
        BrowserUtils.waitFor(3);
        if (filteredList.isDisplayed()) {
            System.out.println(filteredList.getText());
        }
        return filteredList;
    }

    public WebElement getUnbeschranktGultig() {
        BrowserUtils.waitFor(2);
        unbeschranktGultig.click();

        return unbeschranktGultig;
    }

    public void setBenutzerDefiniert() {
        BrowserUtils.waitFor(2);

        benutzerDefiniert.click();
    }

    public void setAktuelleWoche() {
        BrowserUtils.waitFor(2);
        aktuelleWoche.click();
    }

    public void setAktuellerMonat() {
        BrowserUtils.waitFor(2);
        aktuellerMonat.click();
    }

    public void setNächsteWoche() {
        BrowserUtils.waitFor(2);
        nächsteWoche.click();
    }

    public void setNächsterMonat() {
        BrowserUtils.waitFor(2);
        nächsterMonat.click();
    }

    public void selectBenutzer(String AddUser) {
        addUserInput.sendKeys(AddUser);
        BrowserUtils.waitForVisibility(userNameVerify, 4);
        clickOnUser.click();
    }

    public void setGultigkeitArea() {
        BrowserUtils.waitFor(2);
        BrowserUtils.clickWithJS(gultigkeitArea);
    }

    public void clickUbernehmenButton() {
        BrowserUtils.waitFor(2);
        clickUbernehmen.click();
    }

    public WebElement getButtonUbernehmen() {
        BrowserUtils.waitFor(2);
        // btnUbernehmen.click();
        return btnUbernehmen;
    }

    public void clickSpeichernButton() {
        BrowserUtils.waitFor(3);
        clickSpeichern.click();
    }

    public WebElement getFunctionEditPanel() {
        return functionEditPanel;
    }

    public WebElement getUserNameVerify() {
        return userNameVerify;
    }

    public void clickNeuZuweisung() {
        BrowserUtils.waitFor(2);
        functionNeueZuweisung.click();
    }

    public WebElement getFunctionUserAddPanel() {

        return functionUserAddPanel;
    }

    public WebElement getComboBoxRole() {
        BrowserUtils.waitFor(2);
        comboBoxRole.click();
        return comboBoxRole;
    }

    public WebElement getComboBoxOrganisation() {
        BrowserUtils.waitFor(2);
        comboBoxOrganisation.click();
        return comboBoxOrganisation;
    }

    public void confirmLöschenButton() {
        confirmLoschen.click();
    }

    /*
    Select the 10th checkbox in the function list
     */
    public void functionCheckBoxClick() {
        BrowserUtils.waitFor(2);
        functionCheckBox.click();
    }

    /*
    Select the 4th checkbox in the function list (for removing)
     */
    public void setFunctionCheckBoxForRemove() {
        BrowserUtils.waitFor(2);
        functionCheckBoxForRemove.click();
    }

    /*
     * Select the 7th function in the list (for dropdown)
     */
    public void setFunctionCheckBoxForDropdown() {
        BrowserUtils.waitFor(2);
        functionCheckBoxForDropdown.click();
    }

    public WebElement getBtnLoschen() {
        BrowserUtils.waitFor(2);
        return btnLoschen;
    }
    public void clickButtonLöschenMainBar() {
        BrowserUtils.waitFor(2);
        btnLoschen.click();
    }
    public WebElement getFunctionRoleList() {
        BrowserUtils.waitForVisibility(functionRoleList, 4);
        return functionRoleList;
    }
    public WebElement getBtnHinzufugen() {
        BrowserUtils.waitFor(4);
        if (btnHinzufugen.isEnabled()) {
            btnHinzufugen.click();
        }
        return btnHinzufugen;
    }
    public WebElement getCbbRoleLesen() {
        BrowserUtils.waitFor(2);
        cbbRoleLesen.click();
        return cbbRoleLesen;
    }

    public void selectCbb(WebElement cbb, WebElement cbbOption) {
        cbb.click();
        BrowserUtils.clickWithJS(cbb);
        BrowserUtils.waitForVisibility(cbbOption, 4);
        cbbOption.click(); // Seçeneği tıkla
        System.out.println("Selected option: " + cbbOption.getText()); // Print the selected one

    }

    public void selectOrganisation(WebElement cbbOption) {
        BrowserUtils.waitFor(2);
        selectCbb(comboBoxOrganisation, cbbOption);
    }

    public void selectRole(WebElement cbbOption) {
        BrowserUtils.waitFor(2);
        selectCbb(comboBoxRole, cbbOption);
    }


    public WebElement getCompactTable() {
        return compactTable;
    }



    public void openBrowser(String url) {
        driver.get(url);
        BrowserUtils.waitFor(2);
    }


    public WebElement getComboBoxOrganizationEinheit(String Einheit) {
        BrowserUtils.waitFor(2);
        comboBoxOrganizationEinheit.click();
        comboBoxOrganizationEinheit.sendKeys(Einheit);
        clickOrganization.click();
        return comboBoxOrganizationEinheit;
    }

    @FindBy(css = "div.ms-ComboBox-container:nth-child(1) input")
    private WebElement comboBoxOrganizationEinheit;

    public WebElement getSelectOrganization(String Role) {
        BrowserUtils.waitFor(2);
        selectOrganization.click();
        selectOrganization.sendKeys(Role);
        clickOrganization.click();
        return selectOrganization;
    }

    @FindBy(css = "div.ms-ComboBox-container:nth-child(2) input")
    private WebElement selectOrganization;
    @FindBy(css = ".ms-ComboBox-optionText")
    private WebElement clickOrganization;

    public WebElement getFunctionPageContainer() {

        return functionPageContainer;
    }

    @FindBy(css = "#detailsContainer")
    private WebElement functionPageContainer;

    @FindBy(css = ".ms-List-cell")
    private List<WebElement> allFunctions;

    public List<WebElement> allFunctionsVisible(){
        BrowserUtils.waitFor(2);
        if (allFunctions.size()>1) {
            System.out.println(allFunctions.size());
        }else {
            System.out.println("No functions found");
        }
        return allFunctions;
    }

    public WebElement getFunctionHeaderWrapper() {
        BrowserUtils.waitFor(2);

        System.out.println(functionHeaderWrapper.getText());
        return functionHeaderWrapper;
    }

    @FindBy(css = ".ms-DetailsList-headerWrapper")
    private WebElement functionHeaderWrapper;

    @FindBy(css = "ms-DetailsRow-cell")
    private List<WebElement> allRows;

    public void allRowsInLine(String[] rows){
        BrowserUtils.waitFor(5);
        for (String row : rows)
        for (WebElement option : allRows){
            if (option.getText().equals(row)){
                option.click();
                break;
            }
        }

    }
    @FindBy(xpath = "(//div[@role='radio'])[1]")
    private WebElement functionCheckBoxForCreate;

    public void functionCheckBoxForCreate(){
        BrowserUtils.waitFor(5);
        functionCheckBoxForCreate.click();
    }

    public WebElement getHinzugefügtAm() {
        BrowserUtils.waitFor(5);
        System.out.println(hinzugefügtAm.getText());
        return hinzugefügtAm;
    }

    @FindBy(xpath = "//span[contains(text(),'Hinzugefügt am')]")
    private WebElement hinzugefugtAmSortieren;

    public void clickHinzugefugtAmSortieren(){
        BrowserUtils.waitFor(3);
        hinzugefugtAmSortieren.click();
    }

    public WebElement getAscendingAndDescendingPanel() {
        BrowserUtils.waitFor(2);
        return AscendingAndDescendingPanel;
    }

    @FindBy(css = ".ms-ContextualMenu-list.is-open")
    private WebElement AscendingAndDescendingPanel;
    @FindBy(xpath = "(//div[@role='gridcell'])[4]")
    private WebElement hinzugefügtAm;


    @FindBy(css = "li.ms-ContextualMenu-item:nth-child(1)")
    private WebElement aufsteigenSortieren;
    public void clickAbsteigenSortieren(){
        BrowserUtils.waitFor(2);
        absteigenSortieren.click();
    }
    @FindBy(css = "li.ms-ContextualMenu-item:nth-child(2)")
    private WebElement absteigenSortieren;
    public void clickAufsteigenSortieren(){
        BrowserUtils.waitFor(2);
        aufsteigenSortieren.click();
    }


}



