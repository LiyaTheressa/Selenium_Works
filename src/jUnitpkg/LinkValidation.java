package jUnitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.junit.Test;

public class LinkValidation {
	
	String url="https://www.google.com/";
	
	@Test
	public void linkTest() throws Exception {
		URI ob=new URI(url);                                              // to verify if the text is in link format
		URL link=ob.toURL();                                              //convert URI to URL (used to open connections)
		HttpURLConnection con=(HttpURLConnection)link.openConnection();   //used to send request and get response
		
		//HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		
		int respcode=con.getResponseCode();
		
		System.out.println("Response Code: "+respcode);
		
	}

}
