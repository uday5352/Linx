package com.linx;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;

public class FirstPlaywright 
{

public static void main(String[] args)
 {
    try (Playwright playwright = Playwright.create())
     {
        Browser browser = playwright.chromium().launch();
        System.out.println("Browser launched successfully!");
        Page page = browser.newPage();
        page.navigate("https://demoqa.com/automation-practice-form");
        String title=page.title();
        System.out.println("Page title: " + title);
        page.locator("#firstName").fill("Uday");
        String firstNameValue = page.locator("#firstName").inputValue();
        System.out.println("First Name entered: " + firstNameValue);
        browser.close();
    } catch (Exception e) 
    {
        System.err.println("Error launching browser: " + e.getMessage());
    }
}}


