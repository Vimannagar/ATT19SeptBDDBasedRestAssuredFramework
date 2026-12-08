package com.spotify.tests;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import org.hamcrest.Matchers;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utility.SpecBuilder_v2;

public class SearchSteps {

	RequestSpecification reqs;
	Response resp;
	String songNameValue;
	@Given("GET search song payload is available")
	public void getPayloadReady(DataTable dataTable) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException, IOException
	{
		List<Map<String, String>> data = dataTable.asMaps();
		
		Map<String, String> firstLine = data.get(0);
		
		 songNameValue = firstLine.get("songname");
		
		String typeValue = firstLine.get("type");
		
		String artistValue = firstLine.get("artist");
		
		String yearValue	= firstLine.get("year");
		
	 reqs = given(SpecBuilder_v2.reqSpec())
		
		.queryParams("q", songNameValue, "type", typeValue, "year", yearValue);
		
	}
	
	
	@When("user calls with GET request")
	public void executeRequest()
	{
	 resp = reqs.when()
		.get("search");
	}
	
	@Then("API executes with status code as {int}")
	public void validateRequest(Integer int1)
	{
		resp.then()
		.spec(SpecBuilder_v2.resSpec(int1))
		.body(Matchers.containsString(songNameValue));
		
	}
}
