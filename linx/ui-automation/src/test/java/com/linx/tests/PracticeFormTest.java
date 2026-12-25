package com.linx.tests;

import com.linx.base.BaseTest;
import com.linx.pages.PracticeFormPage;
import com.linx.utils.TestDataReader;
import com.linx.utils.ConfigReader;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.Assert;
import org.testng.Reporter;

import java.util.Map;
import java.io.IOException;
import java.nio.file.Paths;

public class PracticeFormTest extends BaseTest {

    @DataProvider(name = "formData")
    public Object[][] getFormData() throws IOException {

        return TestDataReader.readTestData(
            "src/test/resources/testdata/formData.json"
        );
    }

    @Test(dataProvider = "formData")
    public void verifyFormSubmission(Map<String, String> data) {

        String testCaseId = data.get("testCaseId");

        logger.info("Executing test case: " + testCaseId);
        Reporter.log("Executing test case: " + testCaseId);

        PracticeFormPage formPage = new PracticeFormPage(page);

        formPage.navigateToForm(
            ConfigReader.getProperty("baseUrl")
        );

        logger.info("Entering student details");

        formPage.enterFirstName(data.get("firstName"));
        formPage.enterLastName(data.get("lastName"));
        formPage.enterEmail(data.get("email"));
        formPage.selectGender(data.get("gender"));
        formPage.enterMobileNumber(data.get("mobile"));

        if (!data.get("subject").isEmpty()) {
            formPage.subjects(data.get("subject"));
        }

        formPage.selectHobby(data.get("hobby"));

        if (!data.get("picture").isEmpty()) {
            formPage.uploadPicture(data.get("picture"));
        }

        logger.info("Submitting registration form");

        formPage.submitForm();

        if ("SUCCESS".equals(data.get("expectedResult"))) {

            logger.info("Validating successful submission");

            Assert.assertEquals(
    formPage.getConfirmationMessage(),
    "Thanks for submitting the form",
    testCaseId + ": Form submission failed"
);

           

            Assert.assertEquals(
                formPage.getSubmittedValue("Student Name"),
                data.get("firstName") + " " + data.get("lastName"),
                testCaseId + ": Student name mismatch"
            );

            Assert.assertEquals(
                formPage.getSubmittedValue("Student Email"),
                data.get("email"),
                testCaseId + ": Email mismatch"
            );

            Assert.assertEquals(
                formPage.getSubmittedValue("Gender"),
                data.get("gender"),
                testCaseId + ": Gender mismatch"
            );

            Assert.assertEquals(
                formPage.getSubmittedValue("Mobile"),
                data.get("mobile"),
                testCaseId + ": Mobile number mismatch"
            );

            Assert.assertEquals(
                formPage.getSubmittedValue("Subjects"),
                data.get("subject"),
                testCaseId + ": Subject mismatch"
            );

            Assert.assertEquals(
                formPage.getSubmittedValue("Hobbies"),
                data.get("hobby"),
                testCaseId + ": Hobby mismatch"
            );

            String expectedPicture = data.get("picture").isEmpty()
                ? ""
                : Paths.get(data.get("picture"))
                    .getFileName().toString();

            Assert.assertEquals(
                formPage.getSubmittedValue("Picture"),
                expectedPicture,
                testCaseId + ": Picture mismatch"
            );

            logger.info("All submitted details verified");

        } else if ("FAILURE".equals(data.get("expectedResult"))) {

            String invalidField = data.get("invalidField");

            logger.info("Validating invalid field: " + invalidField);

            Assert.assertTrue(
                formPage.isFieldInvalid(invalidField),
                testCaseId + ": Field should be invalid"
            );

            Assert.assertFalse(
                formPage.isConfirmationDisplayed(),
                testCaseId + ": Form should not submit"
            );

            formPage.verifyRedBorder(invalidField);

            logger.info("Negative validation successful");

        } else {

            Assert.fail(
                testCaseId + ": Unknown expected result"
            );
        }

        logger.info("Test case passed: " + testCaseId);
        Reporter.log("Test case passed: " + testCaseId);
    }
}