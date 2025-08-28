package com.WebDriverDemos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class D46_HandlingSlider {

	public static void main(String[] args) {
		WebDriver driver= new EdgeDriver();
		driver.get("https://jqueryui.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.linkText("Slider")).click();

		//Current slider is in frame- we need to switch the frame
		driver.switchTo().frame(driver.findElement(By.xpath("//*[@id=\"content\"]/iframe")));

		//now locate the slider to slide
		WebElement slider =driver.findElement(By.id("slider"));
		
		Point Sliderloc= slider.getLocation();//give the x & Y axis of the slider 
		
		int xAxix=Sliderloc.x;
		int YAxix = Sliderloc.y;
		
		//now through Mouse we have to drag and drop by sliding - need Actions class for Mouse action
		Actions act=new Actions(driver);
		
		act.dragAndDropBy(slider, xAxix + 10, YAxix).perform();

	}

}
