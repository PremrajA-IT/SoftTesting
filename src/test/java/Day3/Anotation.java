package Day3;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Anotation {
@Test(groups ="testbygroup" )
public void personalLoan(){
	System.out.println("Personal loan dept");
}
@BeforeTest
public void Prerequisete() {
	System.out.println("requirement");
}
@AfterTest
public void Close() {
	System.out.println("close the brower");
}
@BeforeSuite
public void befSuite() {
	System.out.println("Before suite execton");
}
@AfterSuite
public void aftSuite() {
	System.out.println("after suite executed");
}
}
