package com.WebDriverDemos;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class D24_A14_HandlingDropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");

		//day
		WebElement daylst=driver.findElement(By.className("day"));

		Select day=new Select(daylst);

		day.selectByVisibleText("09");

		//System.out.println("selected days are :"+ day.getFirstSelectedOption().getText());

		//List<WebElement> dlst=day.getOptions();
		/*int i=0;
		for(WebElement d:daylst)
		{
			System.out.println(i +": "+ d.getText());
			i++;
		}*/
		day.selectByVisibleText("09");
		//System.out.println("selected day date is :"+day.getFirstSelectedOption().getText());
		String Dte = day.getFirstSelectedOption().getText();

		//Month 
		WebElement Monthlst=driver.findElement(By.className("month"));
		Select Month =new Select(Monthlst);
		Month.selectByContainsVisibleText("DEC");
		String Mnth = Month.getFirstSelectedOption().getText();
		//System.out.println("selected Month is :"+Month.getFirstSelectedOption().getText());
		
		//Year 
		WebElement YrLst= driver.findElement(By.className("year"));
		Select Year= new Select(YrLst);
		Year.selectByVisibleText("1986");
		String Yr=Year.getFirstSelectedOption().getText();
		
		System.out.println("My Birth Date is: " + Dte +" "+ Mnth+" " +Yr);
	}

}
