package BaseSanity;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class InstallerSideCases {
	/*
	 * DataProvider is like pytest.mark.parameterization in pytest. It help us execute single test case on range of 
	 * data. In below example test 'LoginAsInstaller' is executed on three different set of data 
	 * */
	
	@Test(groups={"Smoke"}, dataProvider="getData")
	public void LoginAsInstaller(String user_name, String password) {
		System.out.println(user_name);
		System.out.println(password);
	}
	@Test
	public void createApplication() {
		Assert.assertEquals("Application", "Application");
	}
	
	@DataProvider
	public Object getData() {
		Object [][] data = new Object[3][2];
		//1st user
		data[0][0] = "first_user";
		data[0][1] = "passowrd1";
		
		//2nd user
		data[1][0] = "second_user";
		data[1][1] = "passowrd2";
		
		//3rd user
		data[2][0] = "third user";
		data[2][1] = "passowrd3";
		
		return data;
		
	}

}
