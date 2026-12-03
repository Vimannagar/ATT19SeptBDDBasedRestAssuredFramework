package authmanager;

import java.time.Instant;

public class TimeCalculator {
	
	
	public static void main(String[] args) {
		
		Instant timeNow = Instant.now();
		
		System.out.println("token created");
		
		System.out.println("Creation time of token is : "+timeNow);
		
		Instant expiryTime = timeNow.plusSeconds(3600);
		
		System.out.println("Expiry time of token is : "+expiryTime);
	}

}
