package com.Assignments;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A25_Rediif_Table {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.rediff.com/");

		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		//click on Money
		wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Money"))).click();

		//2.click on More Gainers
		JavascriptExecutor js=(JavascriptExecutor)driver;

		js.executeScript("window.scrollBy(0,600)", " ");//scroll down 

		Thread.sleep(5000);
		wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("More Gainers"))).click();

		js.executeScript("window.scrollBy(0,800)", " ");//scroll down 

		//display the header
		List<WebElement>Tbhdr=driver.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/thead/tr"));

		for(WebElement th:Tbhdr)
		{
			System.out.println("Title of all Headers are :" + th.getText());
		}

		//Display Total no of rows
		List<WebElement> rows=driver.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr"));

		System.out.println("Total no of rows are : "+ rows.size());

		//Display any row randomly
		Random ran= new Random();

		int i=ran.nextInt(rows.size());

		System.out.println("Random row item is:" + driver.findElement(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr[" + (i+1) + "]")).getText());

		//Display list of all the companies (Company name only)
		List <WebElement>CompanyNames=driver.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr/td[1]"));
		System.out.println("Company Names are :");
		for(WebElement Compnm:CompanyNames)
		{
			System.out.println(Compnm.getText());
		}

		//Read all current price and display the highest price.
		List<WebElement>Currentprc=driver.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr/td[4]"));
		List<Double> prices = new ArrayList<>();
        for (WebElement priceElement : Currentprc) {
            String priceText = priceElement.getText().replace(",", "").trim();
            if (!priceText.isEmpty()) {
                prices.add(Double.parseDouble(priceText));
            }
        }

         Collections.sort(prices);
        double highestPrice = prices.get(prices.size() - 1);
        System.out.println("Highest Current Price: " + highestPrice);

		
		/*String []arr =new String[Currentprc.size()];//Array Declaration 

		int j=0;
		for(WebElement cp:Currentprc)
		{

			//add the current price into array 
			arr[j]=cp.getText();
			j++;
		}

		Arrays.sort(arr);//sort the array
		//Read the highest Price
		System.out.println("Highest Current Price is :"+ arr[Currentprc.size()-1]);
		*/
		driver.close();

	}
}

