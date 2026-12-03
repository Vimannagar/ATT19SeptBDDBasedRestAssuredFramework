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
			
			
			.header("Authorization", "Bearer BQCx1arR1YOFc_LHYBH7nYj2puRVKiwnzClrqx-K55agAXp2BTtD9RFZtAHLnNidhQSjS-NYUSmijTWkG2RaYWfCdygC6gpHkLE7phKyJwk3sOGqlRHnlQ9VIfk8SR2Yv4P91W9Az5oMaTQ3iKdMqZxE_SUrG9Z6VungsPXCeRC8f3crdzo2EHmiW_SN8Iq7QUY_VjVeMCRPz_7Nt0EbXpQPVxJgmPsbJEzYaKyJXqS2WKIw-O7XR_nU_fUi13MBwiETq4iJLOd3FxKjz9M-Xgx7X33lv_dNno-Pr71aZBy6yG7E9scdQlBPlwPAkmElnSYY_sixSfkz0Uc")
			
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
