package com.linx.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PracticeFormPage {

    private Page page;
    private Locator firstName;
    private Locator lastName;
    private Locator email;
    private Locator mobile;
    private Locator submit;
    private Locator subjects;
    private Locator uploadPicture;
    private Locator confirmationMessage;

    public PracticeFormPage(Page page) {

        this.page = page;
        this.firstName = page.locator("#firstName");
        this.lastName = page.locator("#lastName");
        this.email = page.locator("#userEmail");
        this.mobile = page.locator("#userNumber");
        this.submit = page.locator("#submit");
        this.subjects = page.locator("#subjectsInput");
        this.uploadPicture = page.locator("#uploadPicture");
        this.confirmationMessage =
            page.locator("#example-modal-sizes-title-lg");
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

    public void enterMobileNumber(String value) {
        mobile.fill(value);
    }

    public void selectGender(String gender) {

        switch (gender.toLowerCase()) {

            case "male":
                page.locator("label[for='gender-radio-1']").click();
                break;

            case "female":
                page.locator("label[for='gender-radio-2']").click();
                break;

            case "other":
                page.locator("label[for='gender-radio-3']").click();
                break;

            case "":
                break;

            default:
                throw new IllegalArgumentException(
                    "Invalid gender: " + gender
                );
        }
    }

    public void subjects(String value) {
        subjects.fill(value);
        subjects.press("Enter");
    }

    public void selectHobby(String hobby) {

        switch (hobby.toLowerCase()) {

            case "sports":
                page.locator("label[for='hobbies-checkbox-1']").click();
                break;

            case "reading":
                page.locator("label[for='hobbies-checkbox-2']").click();
                break;

            case "music":
                page.locator("label[for='hobbies-checkbox-3']").click();
                break;

            case "":
                break;

            default:
                throw new IllegalArgumentException(
                    "Invalid hobby: " + hobby
                );
        }
    }

    public void uploadPicture(String filePath) {
        uploadPicture.setInputFiles(Paths.get(filePath));
    }

    public void submitForm() {
        submit.click();
    }

    public String getConfirmationMessage() {
        return confirmationMessage.innerText();
    }

    public boolean isConfirmationDisplayed() {
        return confirmationMessage.isVisible();
    }

    private Locator getFieldLocator(String fieldName) {

        switch (fieldName) {

            case "firstName":
                return firstName;

            case "lastName":
                return lastName;

            case "email":
                return email;

            case "mobile":
                return mobile;

            default:
                throw new IllegalArgumentException(
                    "Unknown field: " + fieldName
                );
        }
    }

    public boolean isFieldInvalid(String fieldName) {

        return Boolean.TRUE.equals(
            getFieldLocator(fieldName).evaluate(
                "element => !element.validity.valid"
            )
        );
    }

    public void verifyRedBorder(String fieldName) {

        assertThat(getFieldLocator(fieldName)).hasCSS(
            "border-color", "rgb(220, 53, 69)"
        );
    }

    public String getSubmittedValue(String fieldName) {

    return page.locator(".modal-body table tbody tr")
        .filter(new Locator.FilterOptions()
            .setHas(page.getByText(
                fieldName,
                new Page.GetByTextOptions().setExact(true)
            )))
        .locator("td")
        .nth(1)
        .innerText();
}
}