package amazon;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Basic_Navigations {
	
	public static String searchBar = "//input[@role='searchbox']";
	public static String submitBtn = "//input[@type='submit']";
	public static String brandHP = "//span[text()='Brands']/parent::div/following::ul//span[text()='HP']";
	public static String hpLaptops = "//div[@data-cel-widget='search_result_1']/following::div//a//img[contains(@alt,'HP')]";
	public static String firstLaptop = "(//div[@data-cel-widget='search_result_1']/following::div//a//img[contains(@alt,'HP')])[1]";
	public static String addToCart = "(//input[@id='add-to-cart-button'])[2]";
	public static String goToCart = "//a[@id='nav-cart']";
	public static String shopCartHdr = "//h2[contains(text(),'Shopping Cart')]";
	public static String deleteBtn = "//span[contains(@class,'trash')]";
	public static String removeMsg = "(//span[contains(@id,'removed-msg')])[1]";
	static boolean fnStatus = false;
	
	public static void main(String[] args) throws InterruptedException {

			// Launch Amazon website in chrome browser
			WebDriver driver = new ChromeDriver();
			driver.get("https://amazon.in");
			driver.manage().window().maximize();
			Thread.sleep(3000);

			// Get Title
			System.out.println("Title of the page: " + driver.getTitle());

			// Search Bar
			fnStatus = driver.findElement(By.xpath(searchBar)).isDisplayed();
			if (fnStatus) {
				driver.findElement(By.xpath(searchBar)).click();
				driver.findElement(By.xpath(searchBar)).sendKeys("Laptops");
				driver.findElement(By.xpath(submitBtn)).click();
				System.out.println("Search result entered as Laptops");
			}
			
			// Print title of the Search result page
			System.out.println("Title of the search result page: " + driver.getTitle());
			
			// Select HP brand
			driver.findElement(By.xpath(brandHP)).click();
			System.out.println("Brand - HP selected successfully");
			Thread.sleep(3000);
			
			// Get the total HP laptops
			int laptops = driver.findElements(By.xpath(hpLaptops)).size();
			System.out.println(laptops+" HP laptops displayed");
			
			// Click first laptop
			driver.findElement(By.xpath(firstLaptop)).click();
			System.out.println("Selected the first displayed laptop");
			Thread.sleep(3000);
			
			// Switch to new window and click Add to Cart
			String parentWin = driver.getWindowHandle();
			
			Set<String> allWins = driver.getWindowHandles();
			for(String win : allWins) {
				if(!win.matches(parentWin)) {
					driver.switchTo().window(win);
					Thread.sleep(2000);
					System.out.println("Switched to the New window successfully");
				}
			}
			
			driver.findElement(By.xpath(addToCart)).click();
			System.out.println("Add to Cart clicked successfully");
			
			// Go to Cart and remove the item
			driver.findElement(By.xpath(goToCart)).click();
			
			if (driver.findElement(By.xpath(shopCartHdr)).isDisplayed()) {
				System.out.println("Navigated successfully to the Cart");
				
				driver.findElement(By.xpath(deleteBtn)).click();
				System.out.println("Removed the item successfully from the Cart");
			}
			
			// verify the removed msg
			if (driver.findElement(By.xpath(removeMsg)).isDisplayed())
				System.out.println("Removed message displayed successfully");
			
			// close window
			driver.close();
			driver.quit();
	}

}
