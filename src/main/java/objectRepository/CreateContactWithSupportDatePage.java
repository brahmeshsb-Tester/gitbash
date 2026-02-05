package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContactWithSupportDatePage {
	
	@FindBy (linkText="Contacts")
	private WebElement contactLink;
	
	@FindBy(xpath="//img[@title='Create Contact...']")
	private WebElement createcontactBtn;

    @FindBy(name = "lastname")
    private WebElement lastNameTF;

    @FindBy(name = "support_start_date")
    private WebElement startDateTF;
    
    @FindBy(name="support_end_date")
    private WebElement stopDateTF;

    @FindBy(xpath = "//input[@title='Save [Alt+S]']")
    private WebElement saveBtn;

    public CreateContactWithSupportDatePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void createContact(String lastName, String date) {
        lastNameTF.sendKeys(lastName);
        startDateTF.clear();
        startDateTF.sendKeys(date);
        saveBtn.click();
    }
}
