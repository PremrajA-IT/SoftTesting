package Actions;



import org.openqa.selenium.Proxy;
import org.openqa.selenium.chrome.ChromeOptions;

public class ProxyTest {

	public static void main(String[] args) {
		ChromeOptions options=new ChromeOptions();
		Proxy px=new Proxy();
		px.setHttpProxy("192.168.100.58");
		options.setCapability("Proxy", px);
		
	}

}
