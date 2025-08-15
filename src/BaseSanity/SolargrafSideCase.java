package BaseSanity;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SolargrafSideCase {
	@Test
	public void createMaterial() {
		System.out.println("Material Added");
		
	}
	@Test(dependsOnMethods= {"createMaterial"})
	public void createDesign() {
		System.out.println("Design Added");
		
	}
	@Test(enabled=false)
	public void createProject() {
		System.out.println("Project Added");
		
	}
	@BeforeMethod
	public void setUpDependecies() {
		System.out.println("This should be execueted before all test methods inside Solargra Side Cases");
		
	}
	
	/* @Test(dependsOnMethods={"method_name}) is way to define dependency of a case on other. In above case TestNG will 
	 * make sure method: createMaterial is added before createDesign
	 * @Test(enabled=false) - It Will help us skip one particular test case when test suite is executed 
	 * @Test(timeout=3000) -- This will make testNG waits for 3 second before failing the case
	 */

}
