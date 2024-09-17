package CommonMethods.pages;

import CommonMethods.pagefactory.Base;
import CommonMethods.utils.BrowserUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static CommonMethods.pagefactory.Annotations.driver;

public class Miscellaneous extends Base {
    public void openBrowser(String url) {
        driver.get(url);
        BrowserUtils.waitFor(2);
    }

    @FindBy(xpath = "//i[@data-icon-name='Ascending']")
    private WebElement ascendingButton;
    public void getAscendingButton() {
        BrowserUtils.waitFor(2);
        ascendingButton.click();
    }
    @FindBy(xpath = "//i[@data-icon-name='GroupedList']")
    private WebElement navigationButton;
    public void getNavigationButton() {
        BrowserUtils.waitFor(2);
        navigationButton.click();
    }
    @FindBy(css = ".ms-ContextualMenu-list")
    private WebElement browseNavigationPanel;
    public WebElement getBrowseNavigationPanel() {
        BrowserUtils.waitFor(2);
        System.out.println("Navigation panel appears");
        return browseNavigationPanel;
    }

    @FindBy(xpath = "//span[contains(text(),'Bereiche')]")
    private WebElement clickBereiche;

    public void clickBereicheModul(){
        BrowserUtils.waitFor(2);
        clickBereiche.click();
    }

    @FindBy(xpath = "//span[contains(text(),'Alphabetisch')]")
    private WebElement clickAlphabetisch;
    public void clickAlphabetischModul(){
        BrowserUtils.waitFor(2);
        clickAlphabetisch.click();
    }

    @FindBy(xpath = "//li[@role='listitem']")
    private List<WebElement> listOfBereiche;

    public void OrderOfBereiche(){
        // Pause for 2 seconds to ensure elements are loaded
        BrowserUtils.waitFor(2);

        // Initialize an empty list to hold the actual order of elements
        List<String> actualOrder = new ArrayList<>();

        // Iterate through each WebElement in the list and extract its text content
        for (WebElement element : listOfBereiche) {
            actualOrder.add(element.getText());
        }

        // Print the actual order of the elements
        System.out.println("Actual order: " + actualOrder);
    }

    @FindBy (css = ".toggleSizeButton")
    private WebElement toggleSizeButton;

    @FindBy(xpath = "//button[@title='Ausblenden']")
    private WebElement hiddenTextElement;
    @FindBy (xpath = "//i[@data-icon-name='GlobalNavButton']")
    private WebElement globalNavButton;
    @FindBy(xpath = "//button[@title='Anzeigen']")
    private WebElement anzeigenButton;

    public void hoverOverChevronButton(){
        BrowserUtils.waitFor(2);
        Actions actions = new Actions(driver);
        actions.moveToElement(toggleSizeButton).perform();

    }
    public void hoverOverChevronButtonClick(){
        BrowserUtils.waitFor(2);
        Actions actions = new Actions(driver);
        actions.click(toggleSizeButton).perform();
    }

    public String getToolTipText(){
        return hiddenTextElement.getAttribute("title");
    }
    public void hoverOverHamburgerButton(){
        BrowserUtils.waitFor(2);
        Actions actions = new Actions(driver);
        actions.moveToElement(globalNavButton).perform();
    }
    public void hoverOverHamburgerButtonClick(){
        BrowserUtils.waitFor(2);
        Actions actions = new Actions(driver);
        actions.click(globalNavButton).perform();
    }
    public String getAnzeigeText(){
        return anzeigenButton.getAttribute("title");
    }




    }





