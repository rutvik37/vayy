package com.example;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class App {
    public static void main(String[] args) throws InterruptedException {

        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false));

            BrowserContext context = browser.newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true));
            Page page = context.newPage();
            page.navigate("https://dev.vayyapp.com/");

            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Sign Up")).click();
            page.getByPlaceholder("Mobile Number").fill("78452541526");
            page.getByPlaceholder("Email Address").fill("abcdww@gmail.com");
            page.getByPlaceholder("Password", new Page.GetByPlaceholderOptions().setExact(true)).fill("Rutvik@5555");
            page.getByPlaceholder("Confirm Password").fill("Rutvik@5555");
            page.getByLabel("I have read and understood").check();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign Up")).click();
            page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Email Verification")).click();
            page.getByPlaceholder("●").first().fill("1");
            page.getByPlaceholder("●").nth(1).fill("2");
            page.getByPlaceholder("●").nth(2).fill("3");
            page.getByPlaceholder("●").nth(3).fill("5");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Verify & Continue")).click();
            Thread.sleep(2000);
            page.getByPlaceholder("●").nth(3).click();
            page.getByPlaceholder("●").nth(3).press("ArrowRight");
            page.getByPlaceholder("●").nth(3).fill("");
            page.getByPlaceholder("●").nth(2).fill("");
            page.getByPlaceholder("●").nth(1).fill("");
            page.getByPlaceholder("●").first().fill("");

            // test comment

            Thread.sleep(2000);
            browser.close();
        }
    }
}
