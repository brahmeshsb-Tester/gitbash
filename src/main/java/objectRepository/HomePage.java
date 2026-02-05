package objectRepository;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    @FindBy(linkText = "Organizations")
    private WebElement organizationLink;

    @FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
    private WebElement adminImg;

    @FindBy(linkText = "Sign Out")
    private WebElement signOutLink;
    
    @FindBy(linkText = "Contacts")
    private WebElement contactsLink;
    
    @FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
    private WebElement adminImg2;
    
    @FindBy(linkText = "Sign Out")
    private WebElement signOutLink2;
    
    
    
    public HomePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void clickOrganizationLink() {
        organizationLink.click();
    }
    
    public void clickContactsLink() {
        contactsLink.click();
    }
    
    
    public void logout() {
        adminImg.click();
        signOutLink.click();
    }
    public void logout2() {
    	adminImg2.click();
    	signOutLink2.click();
    }
}

