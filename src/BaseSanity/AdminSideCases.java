package BaseSanity;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class AdminSideCases {
	/* @Test(groups={"method_name}) is way to define group for test cases. This group can be added under testng.xml file
	 * and it will make sure that test method with included is only executed. 
	 * @Parameters annotation help get environment variable defined in XML file. Refer testNG EnvvariableTestNG.xml
	 * @Optinal is also testNG annotation which is passing default "www.facebook.com" value to argument URL. Note that
	 * When this test class executed separately would failed without Optional value defined as it would have required 
	 * to fetch from testNG XML file  
	 */

	@Test(groups={"Smoke"})
	public void LoginAsAdmin() {
		System.out.println("Hello Admin");
	}
	@BeforeTest
	public void AdminSideSetup() {
		System.out.println("Before test method should execute at first before any cases");
	}
	@Parameters({"url", "user_name"})
	@Test
	public void hitApiEndpoints(@Optional("www.facebook.com")String URL, 
								@Optional("Chandra")String user_name) {
		System.out.println(URL);
		System.out.println(user_name);
		
	}
	
	
}
