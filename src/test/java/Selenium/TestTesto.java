package Selenium;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;

import static junit.framework.TestCase.assertEquals;

public class TestTesto {
    @Test
    public void findCategoriesText() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/");
        List<String> expected = List.of(
                "Books",
                "Computers",
                "Electronics",
                "Apparel & Shoes",
                "Digital downloads",
                "Jewelry",
                "Gift Cards");

        List<WebElement> categories = driver.findElements(By.cssSelector(".block-category-navigation a"));
        List<String> actual = new ArrayList<>();
        for (WebElement element : categories) {
            actual.add(element.getText());
            System.out.println(element.getText());
        }

        assertEquals(expected,actual);
    }
}
