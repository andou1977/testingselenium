package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.List;

public class Testingnow {
    WebDriver mywebdriver=new FirefoxDriver() ;
    List<WebElement> h=mywebdriver.findElements(By.className("inventory_item_name"));

    @Test
    void sendvalue(){
        mywebdriver.get("https://www.saucedemo.com/");


        mywebdriver.findElement(By.id("user-name")).sendKeys("standard_user");
        mywebdriver.findElement(By.id("password")).sendKeys("secret_sauce");

        String tryit= mywebdriver.findElement(By.id("user-name")).getAttribute("value");

        Assertions.assertEquals("standard_user",tryit);

        mywebdriver.findElement(By.id("login-button")).click();

        Assertions.assertTrue(mywebdriver.getCurrentUrl().contains("https://www.saucedemo.com/inventory.html"));

        List<WebElement> ko=mywebdriver.findElements(By.className("inventory_item_name"));
        for(WebElement myelement : ko){
            System.out.println(myelement.getText());
        }
gre();
        boolean fr=bgr();
        Assertions.assertTrue(fr);


}
boolean gre(){
    List<WebElement> ko=mywebdriver.findElements(By.className("inventory_item_name"));
    for(WebElement myelement : ko){
       if(myelement.getText().contains("Sauce Labs Fleece Jacket")){
           return true;
       }
    }
    return false;
}


boolean bgr(){
    mywebdriver.get("C:\\Users\\GENIUS\\IdeaProjects\\testing\\src\\main\\resources\\index.html");
    List<WebElement> hj=mywebdriver.findElements(By.xpath("//table/tbody/tr[1]/td[2]"));
    for (WebElement ko:hj){
        if(ko.getText().contains("$199.99")){
            return true;
        }
    }
    return false;
}






}
