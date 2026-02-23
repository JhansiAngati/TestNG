package testCases;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

import dec31.AppUtil1;

public class SecondTestNG extends AppUtil1 {
	@Test
	public void Addition()
	{
		driver.findElement(By.name("display")).sendKeys("34567");
		driver.findElement(By.xpath("(//input[@id='btn'])[6]")).click();
		driver.findElement(By.name("display")).sendKeys("4567");
		driver.findElement(By.xpath("(//input[@id='btn'])[20]")).click();
		String addres = driver.findElement(By.name("display")).getAttribute("value");
		Reporter.log(addres+"   "+"Execting Addition Test",true);
	}
	@Test
	public void Division()
	{
		driver.findElement(By.name("display")).sendKeys("5767");
		driver.findElement(By.xpath("(//input[@id='btn'])[21]")).click();
		driver.findElement(By.name("display")).sendKeys("23");
		driver.findElement(By.xpath("(//input[@id='btn'])[20]")).click();
		String divres = driver.findElement(By.name("display")).getAttribute("value");
		Reporter.log(divres+"   "+"Execting Division Test",true);
	}
	@Test
	public void Multiplication()
	{
		driver.findElement(By.name("display")).sendKeys("6565");
		driver.findElement(By.xpath("(//input[@id='btn'])[16]")).click();
		driver.findElement(By.name("display")).sendKeys("656");
		driver.findElement(By.xpath("(//input[@id='btn'])[20]")).click();
		String mulres = driver.findElement(By.name("display")).getAttribute("value");
		Reporter.log(mulres+"   "+"Execting Division Test",true);
	}
	

}
