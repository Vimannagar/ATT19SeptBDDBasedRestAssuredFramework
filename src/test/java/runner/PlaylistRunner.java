package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = {"src\\test\\resources\\spotifyfeature"},
		
		glue = {"steps"},
		
		plugin = {"pretty"}
		
		
		
		
		)





public class PlaylistRunner extends AbstractTestNGCucumberTests {

}
