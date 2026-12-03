package authmanager;

import java.time.Instant;
import java.util.HashMap;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class TokenGenerator {
	
	static String accessToken;
	static Instant expiry_time;
	
	public static String getToken()
	{
		if(accessToken == null || Instant.now().isAfter(expiry_time))
				{
			Response resp = renewToken();
			
			JsonPath jp = resp.jsonPath();
			
			accessToken	= jp.getString("access_token");
			
			int expiryTimeInSeconds = jp.getInt("expires_in");
			
			expiry_time = Instant.now().plusSeconds(expiryTimeInSeconds-300);
			
				}
		else
		{
			System.out.println("Token is good to use");
		}
		
		return accessToken;
	}
	
	
	
	
	
	
	public static Response renewToken()
	{
		HashMap<String , String> param = new HashMap<String, String>();
		param.put("grant_type", "refresh_token");
		param.put("refresh_token", "ref_token");
		param.put("client_id", "client_id");
		param.put("client_secret", "client_secret");
		
		baseURI = "https://accounts.spotify.com";
		
	Response resp = given()
		
		.header("Content-Type", "application/x-www-form-urlencoded")
		
		.formParams(param)
		
		.log().all()
		
		.when()
		
		.post("api/token")
		
		.then()
		
		.log().all()
		
		.extract()
		
		.response();
	
	
	int stsCode = resp.statusCode();
	
	
	if(stsCode != 200)
	{
		throw new RuntimeException("Token generation API call failed !!!");
	}
	
	
	
	return resp;
		
		
		
	}
	
	public static void main(String[] args) {
		renewToken();
	}

}
