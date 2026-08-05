package config;

import java.util.Properties;

import java.io.FileInputStream;
import java.io.IOException;

public class ConfigReader {

	public static Properties properties;

	static {
		try {
			FileInputStream file = new FileInputStream("src/test/resources/config/config.properties");

			properties = new Properties();
			properties.load(file);

		} catch (IOException e) {

			throw new RuntimeException("Unable to load configuration file");
		}
	}

	public static String readProperty(String key) {

		return properties.getProperty(key);
	}

	public static String getEnvironmentURL() {

		String environment = readProperty("environment");

		return readProperty(environment + "url");
	}

}
