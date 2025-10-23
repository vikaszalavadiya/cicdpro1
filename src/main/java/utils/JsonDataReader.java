package utils;

import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class JsonDataReader {
	
	 public static List<HashMap<String, String>> getJsonData() throws IOException {
	        // Create FileReader for the given file
		 	///home/local/CORPORATE/vikas/eclipse-workspace/SeleniumPro2/src/test/java/testdata/loginData.json
	        FileReader reader = new FileReader("/home/local/CORPORATE/vikas/eclipse-workspace/SeleniumPro2/src/test/java/testdata/loginData.json");

	        // Convert JSON → Java List of HashMaps using Gson
	        List<HashMap<String, String>> data = new Gson().fromJson(reader, new TypeToken<List<HashMap<String, String>>>() {}.getType());

	        reader.close();
	        return data;
	    }
}
