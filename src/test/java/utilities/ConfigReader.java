package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

	Properties prop;

	public ConfigReader() throws Exception {
		prop = new Properties();
		FileInputStream f = new FileInputStream("src/test/resources/config/config.peroperties");
		prop.load(f);
	}

	public String getBrowser() {
		return prop.getProperty("browser");

	}

	public String getURL() {
		return prop.getProperty("url");

	}
}
