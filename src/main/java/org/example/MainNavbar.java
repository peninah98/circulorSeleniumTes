package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainNavbar {



    private  WebDriver driver;
    private By linkbutton = new By.ByLinkText("Request a Demo");

    MainNavbar(WebDriver driver) {
        this.driver = driver;
    }

    public void testRequest(WebDriver driver){
        driver.get(driver.getCurrentUrl());
    }

}
