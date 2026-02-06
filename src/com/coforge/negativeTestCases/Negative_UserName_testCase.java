/*Test case 3: Negative password test
Open page
Type username student into Username field
Type password incorrectPassword into Password field
Push Submit button
Verify error message is displayed
Verify error message text is Your password is invalid!*/

package com.coforge.negativeTestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Negative_UserName_testCase {
	@Test
	public void IDTest() {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.id("username")).sendKeys("student2");
		driver.findElement(By.name("password")).sendKeys("Password123");
		driver.findElement(By.xpath("//button[@id='submit']")).click();

		String expectedurl1 = "https://practicetestautomation.com/practice-test-login/";
		String actualurl = driver.getCurrentUrl();

		if (actualurl.equals(expectedurl1)) {
			System.out.println("You enetered the wrong Username Buddy ...!");

		} else {
			System.out.println("Url not matched : TestScript Failed  .......!");

		}
		driver.quit();

	}

}
