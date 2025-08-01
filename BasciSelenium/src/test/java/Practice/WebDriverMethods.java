package Practice;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods {

	public static void main(String[] args) {
			//WebDriver methods are used for browser level actions
		WebDriver driver = new ChromeDriver();
		
		//method1- get()---->used launching an Application.
		driver.get("https://www.flipkart.com");
		
         //method2-get title--->fetches the current title of the webpage
		String title = driver.getTitle();
		System.out.println(title);
		
		//method3-get currentUrl--->fetches the current url of the webpage.
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		//method4- getpagesource--->Fetches the source code of the web page
		String page = driver.getPageSource();
		System.out.println(page);
		
		// method5:-manage()-max or min the screen
//		//Options opt = driver.manage();
//		//Window win = opt.window();
//		//win.maximize();
		
		//max the screen
		//driver.manage().window().maximize();
		
		//min the screen
		//driver.manage().window().minimize();
		
		//full screen
		//driver.manage().window().fullscreen();
		
		//get size
		//Dimension size = driver.manage().window().getSize();
		//System.out.println(size.getHeight());
		//System.out.println(size.getWidth());
		
		//set size
		//Dimension dimension = new Dimension(500,600);
		//driver.manage().window().setSize(dimension);
		
		Point position = driver.manage().window().getPosition();
		System.out.println(position.getX());
		System.out.println(position.getY());
		
		
		Point point= new Point(500,600);
		driver.manage().window().setPosition(point);
		
			
		
	}

}
