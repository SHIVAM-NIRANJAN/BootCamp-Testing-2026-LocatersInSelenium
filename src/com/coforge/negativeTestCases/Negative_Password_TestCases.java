/*Test case 2: Negative username test
Open page
Type username incorrectUser into Username field
Type password Password123 into Password field
Push Submit button
Verify error message is displayed
Verify error message text is Your username is invalid!*/

package com.coforge.negativeTestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Negative_Password_TestCases {
	@Test
	public void IDTest() {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("Password");
		driver.findElement(By.xpath("//button[@id='submit']")).click();
		String expectedurl1 = "https://practicetestautomation.com/practice-test-login/";
		String actualurl = driver.getCurrentUrl();

		if (actualurl.equals(expectedurl1)) {
			System.out.println("You enetered the wrong Password Buddy ...!");

		} else {
			System.out.println("Url not matched : TestScript Failed  .......!");

		}
		driver.quit();

	}
}

