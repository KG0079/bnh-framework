package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

public class JsonReader {

	private static JsonNode jsonData;

	static {
		try {

			ObjectMapper mapper = new ObjectMapper();

			jsonData = mapper.readTree(new File("src/test/resources/testdata/testdata.json"));
		} catch (Exception e) {
			throw new RuntimeException("Unable to read JSON file");
		}

	}

	public static String getValue(String key) {

		return jsonData.get(key).asText();
	}
}