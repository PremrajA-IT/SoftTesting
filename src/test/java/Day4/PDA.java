package Day4;

import org.testng.annotations.Test;

public class PDA extends DMA {
	@Test
	public void inherit() {
		PPA pa=new PPA(3);
		System.out.println(pa.increment());	
	//	testRun();
	}
}
