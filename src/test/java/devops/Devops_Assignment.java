package devops;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Devops_Assignment {

	public WebDriver driver;

	@Parameters("bname")
	@Test

	public void crossBrowserTesting(@Optional ("Chrome")String bname) throws MalformedURLException, InterruptedException {

	System.out.println("RemoteDriver connectivity is started");
	if(bname.equals("Chrome")) {
	ChromeOptions option = new ChromeOptions();
	driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), option);
	System.out.println("session created on Chrome");
	}
	else if(bname.equals("Firefox")) {
	FirefoxOptions option = new FirefoxOptions();
	driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), option);
	System.out.println("session created on Firefox");
	}
	else if(bname.equals("Edge")) {
	EdgeOptions option = new EdgeOptions();
	driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), option);
	System.out.println("session created on Edge");
	}
	System.out.println("RemoteDriver connectivity is completed");
	Thread.sleep(10000);
	driver.get("https://www.amazon.in/");
	Thread.sleep(6000);
	System.out.println(driver.getTitle());
	driver.quit();
	}
	}

