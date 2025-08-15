package BaseSanity;

import org.testng.annotations.BeforeSuite;


public class BaseCases {

	@BeforeSuite
	public void Setup() {
		System.out.println("Before Suite method shopuld execute at first");
		
	}
}

/* BeforeSuite - based on testng.xml file configuration this will method will execute before all test method inside suite clause
 * BeforeTest - based on testng.xml file configuration this will method will execute before all test method inside Test clause
 * BeforeMethod - This method will execute before every test methods inside a Test class where different tests are defined
 * AfterMethod - This method will execute after every test methods inside a Test class where different tests are defined
 * BeforeClass - This methods will execute before executing any method in a class
 * 
 * 
 * Order of test methods execution depends upon alphabetic order

 */