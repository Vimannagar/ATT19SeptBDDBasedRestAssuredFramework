package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadProperty {

	public static String getPropertyData(String propToBeRead) throws IOException {
		String pathOfFile = System.getProperty("user.dir") + "\\src\\test\\resources\\Config\\config.properties";

		FileInputStream fis = new FileInputStream(pathOfFile);

		Properties prop = new Properties();

		prop.load(fis);

		String value = prop.getProperty(propToBeRead);

		System.out.println(value);

		return value;

	}

}
