package resources;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class UtilsReuseablemethods {
		public static RequestSpecification req;
	
	
		public RequestSpecification requestspecifications() throws IOException
		{
			if(req==null)
			{
			PrintStream logs=new PrintStream(new FileOutputStream("Logging.txt"));  //Used for adding logs file 
			
			 req =new RequestSpecBuilder().setBaseUri(GetGlobalValues("baseURI")).addQueryParam("key", "qaclick123")
			 .addFilter(RequestLoggingFilter.logRequestTo(logs))   //Request Logging 
			 .addFilter(ResponseLoggingFilter.logResponseTo(logs))  //Response logging 
			.setContentType(ContentType.JSON).build();  
			 return req;
			}
			return req;
		}
		
		public static String GetGlobalValues(String key) throws IOException
		{
			Properties prop=new Properties();
			FileInputStream  fis= new FileInputStream("C:\\Users\\Bilal\\eclipse-workspace\\APIAutomationFramework\\src\\test\\java\\resources\\global.properties");
			prop.load(fis);
			return prop.getProperty(key);
			
		}
		
		public String getJsonPath(Response response, String key)
		{
			String responseString=response.asString();
			JsonPath js= new JsonPath(responseString);
			return js.get(key).toString();
		}
}
