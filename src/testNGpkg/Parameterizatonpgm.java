package testNGpkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterizatonpgm {
	
	@Parameters("s")
	
	@Test
	public void test1(String a) {                 //parameter s is taken to a
		System.out.println("Test 1 method");
		System.out.println(a);
	}

}
