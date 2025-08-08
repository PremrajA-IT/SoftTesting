package Day1;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginPass {

	@DataProvider
public Object[][] getData() {
		Object[][] data=new Object[3][2];
		data[0][0]="username";
		data[0][1]="password";
		
		data[1][0]="secusername";
		data[1][1]="secpassword";	
		
		data[2][0]="thrdusername";
		data[2][1]="thrdpassword";
		return data;			
}
@Test(dataProvider="getData")
public void Usercredintial(String userName,String pass) {
	System.out.println(userName);
	System.out.println(pass);
	
}
}
