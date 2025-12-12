package testNGpkg;

import org.testng.annotations.Test;

public class DependsOnMethodspgm {
	
//	@Test(enabled=false)
//	public void reg() {
//		System.out.println("Reg Method");
//	}
	
	@Test
	public void reg() {
		System.out.println("Reg Method");
	}
	
	@Test(dependsOnMethods="reg")
	public void log() {
		System.out.println("Log Method");
	}
	
	@Test(dependsOnMethods={"reg","log"})
	public void home() {
		System.out.println("Home Method");
	}
}
