package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RediffRegstnUtility_PageFactory {
	//write the logic for all your operations
	WebDriver driver;
	@FindBy(xpath = "//div[label='Full Name']/input[1]" ) WebElement FullName;
	@FindBy(css= "[id^='login']") WebElement Mailid;
	@FindBy(css= "[name^='pass']") WebElement Password;
	@FindBy(xpath="//*[@id=\"newpasswd1\"]") WebElement ConfirmPass;
	@FindBy(xpath= "//label[text()=\"Date of Birth\"]/following::select[1]")WebElement Day;
	@FindBy(xpath= "//label[text()=\"Date of Birth\"]/following::select[2]")WebElement Mnth;
	@FindBy(xpath= "//label[text()=\"Date of Birth\"]/following::select[3]")WebElement Yr;
	
	public RediffRegstnUtility_PageFactory(WebDriver d)

	{
		driver =d;
		PageFactory.initElements(driver,this);
	}
	public void setfname(String fn)
	{
		//driver.findElement(By.xpath("//div[label='Full Name']/input[1]")).sendKeys(fn);
		FullName.sendKeys(fn);
	}
	public void setmailid(String mail)
	{
		//driver.findElement(By.cssSelector("[id^='login']")).sendKeys(mail);
		Mailid.sendKeys(mail);
	}
	public void setpass(String pass)
	{
		//driver.findElement(By.cssSelector("[name^='pass']")).sendKeys(pass);
		Password.sendKeys(pass);
	}
	public void setcnfpass(String cpass)
	{
		//driver.findElement(By.xpath("//*[@id=\"newpasswd1\"]")).sendKeys(cpass);
		ConfirmPass.sendKeys(cpass);
	}
	public void setdob(String day,String Month,String Year)
	{
		/*new Select(driver.findElement(By.xpath("//label[text()=\"Date of Birth\"]/following::select[1]"))).selectByContainsVisibleText(day);
		new Select(driver.findElement(By.xpath("//label[text()=\"Date of Birth\"]/following::select[2]"))).selectByContainsVisibleText(Month);
		new Select(driver.findElement(By.xpath("//label[text()=\"Date of Birth\"]/following::select[3]"))).selectByContainsVisibleText(Year);
	*/
		new Select(Day).selectByContainsVisibleText(day);
		new Select(Mnth).selectByContainsVisibleText(Month);
		new Select(Yr).selectByContainsVisibleText(Year);
	}
}
