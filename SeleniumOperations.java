package sit707_week1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * SIT333 Task 1.2P
 * Selenium drives chromium browser.
 */
public class SeleniumOperations {

	public static void sleep(int sec) {
		try {
			Thread.sleep(sec * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void open_chrome_and_close() {

		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();

		System.out.println("Driver info: " + driver);

		sleep(5);

		driver.close();
	}

	public static void open_chrome_maximize_close() {

		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();

		System.out.println("Driver info: " + driver);

		sleep(5);

		driver.manage().window().maximize();

		sleep(5);

		driver.close();
	}

	public static void load_web_page_close() {

		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();

		System.out.println("Driver info: " + driver);

		sleep(5);

		driver.get("https://selenium.dev");

		sleep(5);

		driver.close();
	}

	public static void open_chrome_loadpage_resize_close() {

		System.out.println("Hello from 225139583, Abhay Gholiya");

		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();

		System.out.println("Driver info: " + driver);

		sleep(2);

		System.out.println("Opening Google page.");
		driver.get("https://www.google.com");

		System.out.println("Changing browser size to 640x480.");
		driver.manage().window().setSize(new Dimension(640, 480));
		sleep(2);

		System.out.println("Changing browser size to 1280x960.");
		driver.manage().window().setSize(new Dimension(1280, 960));
		sleep(2);

		System.out.println("Waiting so screenshot can be taken.");
		sleep(10);

		System.out.println("Closing browser.");
		driver.quit();
	}
}