package testcase.RestAssuredTesting;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import com.google.gson.JsonObject;

@Test
public class waysToCreatePostRequestBody {
	int studentid;
	String strid;
//   //  post request body using hashmap
//    public void testPostUsingHashMap() {
//        Map<String, Object> data = new HashMap<>();
//        data.put("name", "Suchi ss");
//        data.put("location", "ahmdabad");
//        //data.put("phoneno", "8866738101");
//
//        String courses[] = {"c", "c++"};
//        data.put("courses", courses); // Adding the "courses" array to the request body
//
//        studentid= given()
//            .contentType("application/json")
//            .body(data)
//            .when()
//            .post("http://localhost:3000/students")
//            .jsonPath()
//			.getInt("id");
//         strid=Integer.toString(studentid);
//        given()
//        .when()
//        .get("http://localhost:3000/students/" + strid)
//        .then()
//        .statusCode(200) // Check if the record is successfully created and retrievable
//        .body("name", equalTo("Suchi ss"))
//        .body("courses[0]", equalTo("c"))
//        .header("Content-Type", "application/json")
//        .log().all();
//    }

//    // post request body using org.json library
//    public void testPostUsingHashMap() {
//       JSONObject jdata = new JSONObject();
//       jdata.put("name", "Suchi P");
//       jdata.put("location", "NY");
//       String coursesar[] = {"c", "c++"};
//     jdata.put("courses", coursesar); // Adding the "courses" array to the request body
//     strid=  given()
//            .contentType("application/json")
//            .body(jdata.toString())
//            .when()
//            .post("http://localhost:3000/students")
//            .jsonPath()
//			.getString("id");
//
//        given()
//        .when()
//        .get("http://localhost:3000/students/" + strid)
//        .then()
//        .statusCode(200) // Check if the record is successfully created and retrievable
//        .body("name", equalTo("Suchi P"))
//        .body("courses[0]", equalTo("c"))
//        .header("Content-Type", "application/json")
//        .log().all();
//    }

//// using POJO
//public void testPostUsingHashMap() {
//	
//	POJO_PostRequests data= new POJO_PostRequests();
//	data.setName("Suchi P");
//	data.setLocation("NY");
// String courses[] = {"c", "c++"};
// data.setCouserses( courses); // Adding the "courses" array to the request body
//strid=  given()
//      .contentType("application/json")
//      .body(data)
//      .when()
//      .post("http://localhost:3000/students")
//      .jsonPath()
//		.getString("id");
//
//  given()
//  .when()
//  .get("http://localhost:3000/students/" + strid)
//  .then()
//  .statusCode(200) // Check if the record is successfully created and retrievable
//  .body("name", equalTo("Suchi P"))
//  .body("courses[0]", equalTo("c"))
//  .header("Content-Type", "application/json")
//  .log().all();
//}

//using external json file
	public void testPostUsingHashMap() throws FileNotFoundException {

		File f = new File(".\\body.json");
		FileReader fr = new FileReader(f);
		JSONTokener jt = new JSONTokener(fr);
		JSONObject data = new JSONObject(jt);
		
		// Adding the "courses" array to the request body
		strid = given().contentType("application/json")
				.body(data.toString()).when().post("http://localhost:3000/students")
				.jsonPath().getString("id");

		given().when().get("http://localhost:3000/students/" + strid).then().statusCode(200) // Check if the record is
																								// successfully created
																								// and retrievable
				.body("name", equalTo("PR")).body("courses[0]", equalTo("Lawson1"))
				.header("Content-Type", "application/json").log().all();
	}

	@Test(priority = 2)
	public void deleteRequest() {
		given().when().delete("http://localhost:3000/students/" + strid).then().statusCode(200);
	}
}
