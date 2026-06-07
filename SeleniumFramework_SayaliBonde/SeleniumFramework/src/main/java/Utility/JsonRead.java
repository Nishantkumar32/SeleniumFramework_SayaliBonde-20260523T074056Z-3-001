package Utility;

import java.io.IOException;
import java.text.ParseException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

 
public class JsonRead {

	@SuppressWarnings("unchecked")
	
	public static void readJsonData(String filepath) throws org.json.simple.parser.ParseException {
		
		 //JSON parser object to parse read file
       JSONParser jsonParser = new JSONParser();
        
       try (FileReader reader = new FileReader(filepath))
       {
           //Read JSON file
           Object obj = jsonParser.parse(reader);

           JSONArray sList = (JSONArray) obj;
           System.out.println(sList);
            
         
       } catch (FileNotFoundException e) {
           e.printStackTrace();
       } catch (IOException e) {
           e.printStackTrace();
       }
   }
	/*
	 * public static void main(String[] args) throws IOException,
	 * org.json.simple.parser.ParseException { readJsonData(".//employees.json"); }
	 */
	
	/*
	 * @SuppressWarnings("unchecked") public static void writeJsonData(String path)
	 * {
	 * 
	 * JSONObject employeeDetails = new JSONObject();
	 * employeeDetails.put("firstName", "Lokesh"); employeeDetails.put("lastName",
	 * "Gupta"); employeeDetails.put("website", "howtodoinjava.com");
	 * 
	 * JSONObject employeeObject = new JSONObject(); employeeObject.put("employee",
	 * employeeDetails);
	 * 
	 * //Add employees to list JSONArray employeeList = new JSONArray();
	 * employeeList.add(employeeObject);
	 * 
	 * 
	 * //Write JSON file try (FileWriter file = new FileWriter(path)) { //We can
	 * write any JSONArray or JSONObject instance to the file
	 * file.write(employeeList.toJSONString()); file.flush();
	 * 
	 * } catch (IOException e) { e.printStackTrace(); }
	 * 
	 * }
	 */
	
	
	
 
	
}
