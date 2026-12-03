package com.spotify.tests;

import org.testng.annotations.Test;

import com.spotify.pojo.Playlist;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GETPlaylistDetails {
	
	@Test
	public void getPlaylistDetails()
	{
		RestAssured.baseURI = "https://api.spotify.com/v1";
		
	Response resp = RestAssured.given()
			
			
			.header("Authorization", "Bearer token")
			
			.log().all()
			
			.when()
			
			.get("playlists/5bt5wC5fybmDpkVBxyz7DZ")
			
			.then()
			
			.log().all()
			
			.extract()
			
			.response();
	
	Playlist playlistObj = resp.as(Playlist.class);
	
	
	String playlistId = playlistObj.getId();
	
	System.out.println("Playlist id is :"+playlistId);

}
}
