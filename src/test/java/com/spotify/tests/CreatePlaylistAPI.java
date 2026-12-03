package com.spotify.tests;

import com.spotify.pojo.Playlist;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utility.SpecBuilder_v2;

import static io.restassured.RestAssured.*;

import org.hamcrest.Matchers;
public class CreatePlaylistAPI {
	RequestSpecification reqs;
	Response res;
	String playlistID;
	
	@Given("create playlist api payload")
	public void create_playlist_api_payload() {
	   
		Playlist reqPlaylist = new Playlist();
		reqPlaylist.setName("pojo based playlist-2nd dec");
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
	   
	   .spec(SpecBuilder_v2.resSpec())
	   
	   .extract()
	   
	   .response();
		
		playlistID = responsePlaylistObject.getId();
	}
	
	
	@Given("GET playlist api payload")
	public void get_playlist_api_payload() {
	    reqs = given(SpecBuilder_v2.reqSpec())
	    .pathParam("pId", playlistID);
	    
	}
	@When("user calls with GET http request")
	public void user_calls_with_get_http_request() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Then("API call executes with status code {int}")
	public void api_call_executes_with_status_code(Integer int1) {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	
	@Given("update playlist api payload")
	public void update_playlist_api_payload() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@When("user calls with PUT http request")
	public void user_calls_with_put_http_request() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Then("API call should executes with status code {int}")
	public void api_call_should_executes_with_status_code(Integer int1) {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	
	



}
