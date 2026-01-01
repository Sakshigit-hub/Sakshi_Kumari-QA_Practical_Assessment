package Appointment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generics.BaseClass;
import pom.AppointmentPage;
import pom.LoginPage;

public class BookAppointment extends BaseClass{
	WebDriver driver;
    LoginPage loginPage;
    AppointmentPage appointmentPage;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://Online-Appointment-Booking-System-app.com");
        loginPage = new LoginPage(driver);
        appointmentPage = new AppointmentPage(driver);
    }

    @Test
    public void verifyAppointmentBooking() {
        loginPage.login("testuser", "password123");
        appointmentPage.bookAppointment("Consultation", "2026-01-02", "10:00 AM");

        String actualMsg = appointmentPage.getConfirmationMessage();
        Assert.assertEquals(actualMsg, "Your appointment has been successfully booked!");
    }

    @AfterClass
    public void closeBrowser() {
		Reporter.log("closeBrowser",true);
		driver.quit();
	}
	
	
}
