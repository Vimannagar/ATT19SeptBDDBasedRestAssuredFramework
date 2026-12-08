package com.spotify.tests;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import org.hamcrest.Matchers;

import com.spotify.pojo.Playlist;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utility.DateAndTimeProvider;
import utility.SpecBuilder_v2;

public class CreatePlaylistAPI {
	RequestSpecification reqs;
	Response res;
	static String playlistID;
	
	@Given("create playlist api payload")
	public void create_playlist_api_payload() throws IOException, InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
	   
		Playlist reqPlaylist = new Playlist();
		reqPlaylist.setName("pojo based playlist- 4th dec");
		reqPlaylist.setDescription("This is a test automation playlist");
		reqPlaylist.setPublic(false);
		
		
		reqs = given(SpecBuilder_v2.reqSpec())
		
		.body(reqPlaylist);
		
		
		
		
		
	}
	@When("user calls with POST http request for create playlist")
	public void user_calls_with_post_http_request_for_create_playlist() {
	    res = reqs.when()
	    
	    .post("me/playlists");
		
		
		
		
	}
	@Then("API call executed with status code {int}")
	public void api_call_executed_with_status_code(Integer int1) {
	  
		Playlist responsePlaylistObject = res.as(Playlist.class);
		
		String nameValue = responsePlaylistObject.getName();
		
		res.then()
	   
	   .body("name", Matchers.equalTo(nameValue))
	   
	   .spec(SpecBuilder_v2.resSpec(int1))
	   
	   .extract()
	   
	   .response();
		
		playlistID = responsePlaylistObject.getId();
	}
	
	
	@Given("GET playlist api payload")
	public void get_playlist_api_payload() throws IOException, InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
	    reqs = given(SpecBuilder_v2.reqSpec())
	    .pathParam("pId", playlistID);
	    
	}
	@When("user calls with GET http request")
	public void user_calls_with_get_http_request() {
		res = reqs.when()
	    
	    .get("playlists/{pId}");
	}
	@Then("API call executes with status code {int}")
	public void api_call_executes_with_status_code(Integer int1) {
	   res.then()
	   
	   .spec(SpecBuilder_v2.resSpec(int1));
	}
	
	@Given("update playlist api payload")
	public void update_playlist_api_payload() throws IOException, InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
		
		Playlist reqPlaylistUpdateCall = new Playlist();
		reqPlaylistUpdateCall.setName("Dec 04 playlist updated_at_"+DateAndTimeProvider.getCurrentDateAndTimeValue());
		reqPlaylistUpdateCall.setDescription("This is a updation of name playlist");
		reqPlaylistUpdateCall.setPublic(false);
		
		reqs = given(SpecBuilder_v2.reqSpec())
		
		.body(reqPlaylistUpdateCall)
		
		.pathParam("ppId", playlistID);
		

	}
	@When("user calls with PUT http request")
	public void user_calls_with_put_http_request() {
		res = reqs.when()
		.put("playlists/{ppId}");
		
	}
	@Then("API call should executes with status code {int}")
	public void api_call_should_executes_with_status_code(Integer int1) {
	    res.then()
	    
	    .statusCode(int1);
	   
	}
	
	



}
