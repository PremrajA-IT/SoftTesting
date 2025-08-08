package Actions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;
public class StreamFilter {
	//@Test
	public void StreamFlt() {
	ArrayList<String> names=new ArrayList<String>();
	names.add("prem");
	names.add("raj");
	names.add("aru");
	names.add("pune");
	
	Long c=names.stream().filter(s->s.startsWith("a")).count();
	System.out.println(c);
}
	@Test
	
	public void strmMap() {
		
		
		Stream.of("prem", "rajm", "aru").filter(s->s.endsWith("m")).map(s->s.toUpperCase())
		.forEach(s->System.out.println(s));
		
		List<String> lst1=Arrays.asList("ram", "sham", "don");
		lst1.stream().filter(s->s.startsWith("r")).sorted().map(s->s.toUpperCase())
		.forEach(s->System.out.println(s));
		List <String> city=new ArrayList<String>();
		city.add("mumbai");
		city.add("delhi");
		Stream <String> newcity=Stream.concat(city.stream(), city.stream());
		newcity.sorted().forEach(s->System.out.println(s));
		boolean flag=city.stream().anyMatch(s->s.equalsIgnoreCase("delhi"));
		System.out.println(flag);
		Assert.assertTrue(flag);
		
	}
}