package authmanager;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.HashMap;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import utility.CryptoUtils;
import utility.ReadProperty;

import static io.restassured.RestAssured.*;

public class TokenGenerator {
	
	static String accessToken;
	static Instant expiry_time;
	
	public static String getToken() throws IOException, InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException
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
	
	
	
	
	
	
	public static Response renewToken() throws IOException, InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException
	{
		String en_refresh_token = ReadProperty.getPropertyData("refresh_token");
		String en_client_id = ReadProperty.getPropertyData("client_id");
		String en_client_secret = ReadProperty.getPropertyData("client_secret");
		
		String refreshToken = CryptoUtils.decryptData(en_refresh_token);
		
		System.out.println(refreshToken);
		
		String client_id = CryptoUtils.decryptData(en_client_id);
		
		System.out.println(client_id);
		
		String client_secret = CryptoUtils.decryptData(en_client_secret);
		
		System.out.println(client_secret);
		
		
		HashMap<String , String> param = new HashMap<String, String>();
		param.put("grant_type", "refresh_token");
		param.put("refresh_token", refreshToken);
		param.put("client_id",   client_id);
		param.put("client_secret",  client_secret);
		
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
	
	public static void main(String[] args) throws IOException, InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
		renewToken();
	}

}
