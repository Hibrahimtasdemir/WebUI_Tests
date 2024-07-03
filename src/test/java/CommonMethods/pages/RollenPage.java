package CommonMethods.pages;

import CommonMethods.pagefactory.Base;
import CommonMethods.utils.BrowserUtils;
import CommonMethods.utils.Driver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

import java.lang.module.Configuration;
import java.util.ArrayList;
import java.util.List;

import static CommonMethods.pagefactory.Annotations.driver;

public class RollenPage extends Base {


    @FindBy(css = ".highlighted.highlighted-211")
    private WebElement btnFunction;

    @FindBy(css = "#SearchBox17")
    private WebElement txtSearchbox;

    @FindBy(css = ".highlighted.highlighted-211")
    private WebElement btnRollen;

    @FindBy(xpath = "(//div[@class='ms-TooltipHost root-288'])[8]")
    private WebElement txtEdit;

    @FindBy(xpath = "//button[@aria-label='Vollbildschirm']")
    private WebElement btnFullScreen;
    @FindBy(css = "#commandBarContainer")
    private WebElement mainMenuBar;
    @FindBy(xpath = "//*[@class='ms-Stack root root-124']")
    private WebElement blueRibbon;

    @FindBy(css = "#contentContainer")
    private WebElement sideBar;

    @FindBy(xpath = "//div[contains(@class,'headerInvisible')]")
    private WebElement blueRibbonControlElement;

    @FindBy(css = ".navbarContent")
    private List<WebElement> sideBarControlElement;

    @FindBy(xpath = "(//div[contains(@class, 'ms-Callout')])[2]")
    private WebElement listeOptionMenu;

    @FindBy(xpath = "(//button[@role='menuitem'])[1]")
    private WebElement userListBtn;

    @FindBy(xpath = "(//button[@role='menuitemcheckbox'])[1]")
    private WebElement userList1Btn;

    @FindBy(xpath = "(//button[@role='menuitemcheckbox'])[2]")
    private WebElement userKompaktBtn;

    @FindBy(xpath = "(//button[@role='menuitem'])[2]")
    private WebElement userInfoBtn;

    @FindBy(xpath = "(//div[@class='ChevronDown'])[3]")
    private WebElement clickMenuBtn;

    @FindBy(xpath = "(//button[@role='menuitemcheckbox'])[2]")
    private WebElement clickKompakte;


    public List<WebElement> getList() {
        BrowserUtils.takeScreenshot("Kompakte");
        return list;
    }

    @FindBy(css = ".ms-List-cell")
    private List<WebElement> list;

    public void openBrowser(String url) {
        driver.get(url);
        BrowserUtils.waitFor(4);
    }

    public WebElement getBlueRibbonControlElement() {
//        BrowserUtils.waitForVisibility(blueRibbonControlElement,10);
        BrowserUtils.waitFor(5);
        return blueRibbonControlElement;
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

    public void writeSearchText(String searchText) {
        txtSearchbox.click();
        txtSearchbox.sendKeys(searchText);
    }

    public void clickRollenBtn() {
        BrowserUtils.waitFor(2);
        if (btnRollen.isEnabled()) {
            btnRollen.click();
            BrowserUtils.waitForVisibility(mainMenuBar, 4);
        }
    }

    public WebElement getBlueRibbon() {
        BrowserUtils.waitFor(3);
        return blueRibbon;
    }

    public WebElement getSideBar() {
        BrowserUtils.waitForVisibility(sideBar, 3);
        return sideBar;
    }

    /*
        To click on the list on the right side of the blue ribbon on the top.
     */
    public WebElement getListeOptionMenu() {
        BrowserUtils.waitFor(5);
        return listeOptionMenu;
    }

    /*public WebElement getClickKompakte() {
        BrowserUtils.waitForVisibility(clickKompakte, 4);
        clickKompakte.click();
        return clickKompakte;
    }

     */
    public WebElement getClickMenuBtn() {
        BrowserUtils.waitFor(2);
        clickMenuBtn.click();
        return clickMenuBtn;
    }

    public WebElement getUserListBtn() {
        BrowserUtils.waitFor(2);
        userListBtn.click();
        return userListBtn;
    }

    public WebElement getUserList1Btn() {
        BrowserUtils.waitFor(2);
        userList1Btn.click();
        return userList1Btn;
    }

    public WebElement getUserKompaktBtn() {
        BrowserUtils.waitFor(2);
        userKompaktBtn.click();
        return userKompaktBtn;
    }

    public WebElement getUserInfoBtn() {
        BrowserUtils.waitFor(2);
        userInfoBtn.click();
        return userInfoBtn;
    }

    /**
     * User click Fullscreen button
     */
    @Step("User clicks Full Screen Button")
    public void user_Fullscreen_Button() {
        BrowserUtils.waitFor(2);
        btnFullScreen.click();
    }

    public WebElement getClickKompakte() {
        BrowserUtils.waitForVisibility(clickKompakte, 4);
        clickKompakte.click();
        return clickKompakte;
    }

    @FindBy(xpath = "//div[@class='ms-List-cell']")
    private List<WebElement> rollenName;

    /*public List<WebElement> getRollenName() {
        //BrowserUtils.takeScreenshot("Kompakte");
        //System.out.println("RollenName print" + list.size());
        //return rollenName;

     */

    public List<String> getRollenName() {
        List<String> rollenName = new ArrayList<>();
        List<WebElement> rollenNameElements = driver.findElements(By.xpath("//div[@class='ms-List-cell']"));

        // Tüm başlıkları al ve listeye ekle
        for (WebElement titleElement : rollenNameElements) {
            rollenName.add(titleElement.getText());
        }
        System.out.println("RollenNamen:");
        for (String title : rollenName) {
            System.out.println(title);
        }
        int totalTitles = rollenName.size();
        System.out.println("Total_Rollen_Namen : " + totalTitles);

        return rollenName;
    }

    @FindBy(xpath = "//div[@role='columnheader']")
    private WebElement btnDropdownMenu;

    @FindBy(xpath = "//span[contains(text(),'Aufsteigend sortieren')]")
    private List<WebElement> aufsteigendSortieren;

    @FindBy(xpath = "(//span[contains(text(),'Absteigend sortieren')])")
    private List<WebElement> absteigendSortieren;

    @FindBy(xpath = "//div[@data-automationid='ListCell']")
    private List<WebElement> menuListe;


    public WebElement getDropdownMenu() {
        BrowserUtils.waitFor(2);
        btnDropdownMenu.click();

        return btnDropdownMenu;
    }
    public List<String> getAufsteigendSortieren() {

        List<String> aufsteig = new ArrayList<>();
        for (WebElement aufsteigElement : aufsteigendSortieren) {
            aufsteig.add(aufsteigElement.getText());
        }


        return aufsteig;
    }



    public List<String> getAbsteigendSortieren() {

        List<String> aufsteig = new ArrayList<>();
        for (WebElement absteigElement : absteigendSortieren) {
            aufsteig.add(absteigElement.getText());
        }

        return aufsteig;
    }



}











