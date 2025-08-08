package Day4;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DMA {
	@BeforeMethod
	public void beforeRun() {
		System.out.println("before method");
	}		
	@Test
	public void testRun() {
		System.out.println("Hello i am parent");				
	}
}
