package utils;

import java.util.UUID;

public class RandomDataUtil {
	
	
	public static String randomEmail() {
		return UUID.randomUUID().toString().substring(0,8)+"@test.com";
	}
	
	
	public static String randomString() {
		
		return UUID.randomUUID().toString().substring(0,8);
	}
	
	public static int randomNumber() {
		return (int)(Math.random()*10000);
	}
	

}
