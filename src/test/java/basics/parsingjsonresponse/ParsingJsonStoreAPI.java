package basics.parsingjsonresponse;

import io.restassured.path.json.JsonPath;
import io.restassured.response.ResponseBody;
import org.apache.logging.log4j.core.net.Priority;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.*;

public class ParsingJsonStoreAPI {
    int bookcount = 0;

    @Test(priority = 1)
    void testStoreApi() {
        ResponseBody responseBody = given().
                when().get("http://localhost:3000/store").
                then().
                statusCode(200).extract().response().body();
        JsonPath jsonPath = new JsonPath(responseBody.asString());
//        Get the size of json Array
        bookcount = jsonPath.getInt("book.size()");

//        validate atleast 1 book should be available in store
        assertThat(bookcount, greaterThan(0));
        boolean status = false;
//        Print all the titles of book in store
        for (int i = 0; i < bookcount; i++) {
//           String bookTitle = jsonPath.getString("book["+i+"].title");
//            System.out.println(bookTitle);

            String bookTitle = jsonPath.getString("book[" + i + "].title");
            if (bookTitle.equals("The Lord of the Rings")) {
                status = true;
                break;
            }
        }
        assertThat(status, is(true));
    }
//
//        for(int i=0;i<bookcount;i++){
//            String bookTitle = jsonPath.getString("book["+i+"].title");
//            System.out.println(bookTitle);
//            if(bookTitle.equals("The Lord of the Rings")){
//                System.out.println(jsonPath.getString("book["+i+"].author"));
//                break;
//            }

    @Test(priority = 2)
    void testTotalPriceOfStore() {
//        validate the total price inbook array of diff json objects of json array
        ResponseBody responseBody = given().
                when().get("http://localhost:3000/store").
                then().
                statusCode(200).extract().response().body();
        JsonPath jsonPath = new JsonPath(responseBody.asString());
        double totalprice = 0;
        for (int i = 0; i < bookcount; i++) {
            double bookPrice = jsonPath.getDouble("book[" + i + "].price");
            totalprice = totalprice + bookPrice;
        }
        System.out.println(totalprice);
        assertThat(totalprice, is(53.92));
    }
}
