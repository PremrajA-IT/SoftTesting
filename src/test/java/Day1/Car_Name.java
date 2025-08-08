package Day1;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Car_Name{
   @Parameters({"url"})
	@Test
	public void car(String urlName) {
	System.out.println(urlName);
}
   @Parameters({"url","pass"})
	@Test
	public void truck(String urlName, String truckpass) {
	System.out.println(truckpass);
}
}
