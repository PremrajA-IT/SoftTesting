package Actions;
import java.util.ArrayList;

import org.testng.annotations.Test;
public class Test1_alphabetA {
	@Test
	public void regular() {
	ArrayList<String> names=new ArrayList<String>();
	names.add("Prem");
	names.add("Raj");
	names.add("Aru");
	names.add("Pune");
	
	for(int i=0;i<=names.size();i++) {
		if(names.get(i).startsWith("P"))
		{
			System.out.println(i);
		}		
	}

}}
