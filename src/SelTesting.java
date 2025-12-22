import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class SelTesting {
	//static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		//String curr_pop="//*[text()=' World Population ']/following-sibling::div/button[1]/div[1]/div[@class='text-lg lg:text-base flex items-center font-semibold lg:w-[145px] lg:justify-end lg:shrink-0']";
		ChromeOptions option=new ChromeOptions();
		WebDriver driver = new ChromeDriver(option);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.manage().window().maximize();
		String firstpage="https://www.facebook.com";
		String secondpage="https://www.amazon.in/";
		driver.get(firstpage);
		driver.get(secondpage);

		Actions action= new Actions(driver);

		WebElement element1=driver.findElement(By.xpath("//input[(@id='twotabsearchtextbox')]"));
		//		driver.get("https://www.worldometers.info/");
		//		Actions action= new Actions(driver);
		//
		//		while(true)
		//		{
		//			List<WebElement> list=driver.findElements(By.xpath("//*[text()=' World Population ']/following-sibling::div/button[1]/div[1]/div[@class='text-lg lg:text-base flex items-center font-semibold lg:w-[145px] lg:justify-end lg:shrink-0']"));
		//			for(WebElement a:list)
		//			{
		//				System.out.println((a.getText()));
		//			}
		//		}   

		action.click(element1).sendKeys("Test").clickAndHold().build().perform();
		action.contextClick(element1).build().perform();
		action.keyDown(Keys.SHIFT).sendKeys(element1, "Test").build().perform();

		Set<String> handle=driver.getWindowHandles();
		Iterator<String> it=handle.iterator();

		
			String tabName1=it.next();
			String tabName2=it.next();
			
			driver.switchTo().window(tabName1);

			
		//	 driver.close();





	}



}
