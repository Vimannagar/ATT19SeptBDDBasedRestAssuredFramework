package utility;

import authmanager.TokenGenerator;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilder_v2 {
	
	public static RequestSpecification reqSpec() {
	return new RequestSpecBuilder()

				.addHeader("Content-Type", "application/json")

				.addHeader("Authorization", "Bearer "+TokenGenerator.getToken())

				.setBaseUri("https://api.spotify.com")

				.setBasePath("v1")

				.log(LogDetail.ALL)

				.build();

		
	}

	
	public static ResponseSpecification resSpec()
	{
		return new ResponseSpecBuilder()

		.expectContentType("application/json")

		.expectStatusCode(200)

		.log(LogDetail.ALL)
		
		.build();

	}
}
