package basics.parsingjsonresponse;

import io.restassured.path.json.JsonPath;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public class ParsingJsonResponse
{    JSONObject getJsonResponse() {

        File myfile = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\learners.json");
        FileReader fileReader = null;
        System.out.println("File path: " + myfile);
        try {
            fileReader = new FileReader(myfile);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

        JSONTokener jsonTokener = new JSONTokener(fileReader);
        JSONObject jsonResponse = new JSONObject(jsonTokener);
        return jsonResponse;
        }

        @Test
        void testlearnersDetailsValidation() {
            String response = getJsonResponse().toString();
            JsonPath jsonPath = new JsonPath(response);
            System.out.println(jsonPath);
            System.out.println(jsonPath.getClass());
            String name = jsonPath.getString("learners[1].name");
            String location = jsonPath.getString("learners[1].location");
            long phone = jsonPath.getLong("learners[1].phone");
            String course1 = jsonPath.getString("learners[1].courses[1]");
            String course2 = jsonPath.getString("learners[1].courses[0]");
            assertThat(name,is("John"));
            assertThat(location,is("Germany"));
            Assert.assertEquals(name,"John");
            assertThat(phone,is(9988123477L));
            assertThat(course1,is("java"));
            assertThat(course2,is("C"));
        }
}
