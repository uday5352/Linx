package com.linx.pages;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import java.nio.file.Paths;

public class PracticeFormPage {
    private Page page;
    private Locator firstName;
    private Locator lastName;
    private Locator email;
    private Locator genderMale;
    private Locator mobile;
    private Locator submit;
    private Locator subjects;
    private Locator hobbiesSports;
    private Locator uploadPicture;


    public PracticeFormPage(Page page) {
        this.page = page;
        this.firstName = page.locator("#firstName");
        this.lastName = page.locator("#lastName");
        this.email = page.locator("#userEmail");
        this.genderMale = page.locator("label[for='gender-radio-1']");
        this.mobile = page.locator("#userNumber");
        this.submit = page.locator("#submit");
        this.subjects = page.locator("#subjectsInput");
        this.hobbiesSports = page.locator("label[for='hobbies-checkbox-1']");
        this.uploadPicture = page.locator("#uploadPicture");
    }

    public void navigateToForm(String url) {
        page.navigate(url);
    }

    public void enterFirstName(String value) {
        firstName.fill(value);
    }

    public void enterLastName(String value) {
        lastName.fill(value);
    }

    public void enterEmail(String value) {
        email.fill(value);
    }

    public void selectMaleGender() {
        genderMale.click();
    }

    public void enterMobileNumber(String value) {
        mobile.fill(value);
    }

    public void submitForm() {
        submit.click();
    }
    public void subjects(String value)
    {
        subjects.fill(value);
        subjects.press("Enter");
    }
    public void hobbiesSports()
    {
        hobbiesSports.click();
    }
    public void uploadPicture(String filePath)
    {
        uploadPicture.setInputFiles(Paths.get(filePath));
    }
    
}
