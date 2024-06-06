package CommonMethods.pages;

import CommonMethods.pagefactory.Base;
import CommonMethods.utils.BrowserUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import static CommonMethods.pagefactory.Annotations.driver;

public class Organizationseinheiten extends Base {

    @FindBy(css = "#SearchBox17")
    private WebElement txtSearchbox;
    @FindBy(css = ".highlighted.highlighted-211")
    private WebElement btnOrganisationsEinheiten;
    @FindBy(css = "#commandBarContainer")
    private WebElement mainMenuBar;
    @FindBy(css = "#rowf4655d95-13b1-4096-a5a2-100fb8c42e4b")
    private WebElement BonneaOETree;
    @FindBy(css = ".mainContent")
    private WebElement listOfOE;
    @FindBy(css = "#rowe9ea090a-878f-47d0-b0e4-80a5f46e525b")
    private WebElement subdivisionAbteilung;

    public void clickSubdivisionAbteilung(){
        BrowserUtils.waitFor(2);
        subdivisionAbteilung.click();
    }
    public void clickBonneaOETree(){
        BrowserUtils.waitFor(3);
        BonneaOETree.click();
    }
    public WebElement getListOfOE() {
        BrowserUtils.waitFor(2);
        System.out.println(listOfOE.getText());
        return listOfOE;
    }
    public void openBrowser(String url) {
        driver.get(url);
        BrowserUtils.waitFor(4);
    }

    public void writeSearchText(String searchText) {
        txtSearchbox.click();
        txtSearchbox.sendKeys(searchText);
    }
    public void clickOE_Btn() {
        BrowserUtils.waitFor(2);
        if (btnOrganisationsEinheiten.isEnabled()) {
            btnOrganisationsEinheiten.click();
            BrowserUtils.waitForVisibility(mainMenuBar, 5);
        }
    }
}
