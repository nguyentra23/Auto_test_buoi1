package org.example;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            // vào trang login
            driver.get("https://serenity-bdd.github.io/ ");
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            driver.quit();
        }


    }
}
