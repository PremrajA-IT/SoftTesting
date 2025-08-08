package Day1;

import org.testng.annotations.Test;

public class Test_Car{
	
	@Test(dependsOnMethods ={"petrol"})
	public void carDrive() {
		System.out.println("Travelling from kashmir to Kanyakumari");
	}
@Test(enabled=false)
	public void carHeatEngine() {
		System.out.println("Engine is heating due to overload");
	}
}
