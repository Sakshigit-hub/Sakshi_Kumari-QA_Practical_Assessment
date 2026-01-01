package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AppointmentPage {
	@FindBy(xpath = "//select[@name='service']")
    private WebElement serviceDropdown;

    @FindBy(xpath = "//input[@name='date']")
    private WebElement dateField;

    @FindBy(xpath = "//input[@name='time']")
    private WebElement timeField;

    @FindBy(xpath = "//button[text()='Book Appointment']")
    private WebElement bookAppointmentButton;

    @FindBy(xpath = "//div[contains(text(),'successfully booked')]")
    private WebElement confirmationMessage;


    public AppointmentPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void bookAppointment(String service, String date, String time) {
        serviceDropdown.sendKeys(service);
        dateField.sendKeys(date);
        timeField.sendKeys(time);
        bookAppointmentButton.click();
    }

    public String getConfirmationMessage() {
        return confirmationMessage.getText();
    }

}
