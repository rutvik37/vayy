package com.example;

import com.microsoft.playwright.*;

public class App 
{
    public static void main( String[] args ) throws InterruptedException 
    {
        
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false));

            
            BrowserContext context = browser.newContext();
            Page page = context.newPage();
            page.navigate("https://dev.vayyapp.com/");

            
            Thread.sleep(2000);
            browser.close();
    }
}
}

