package testcases;

import io.restassured.RestAssured;
//import io.restassured.filter.log.RequestLoggingFilter;
//import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.testng.annotations.BeforeClass;
import routes.Routes;
import utils.ConfigReader;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.List;

public class BaseClass {

    ConfigReader configReader;
    RequestLoggingFilter requestLoggingFilter;
    ResponseLoggingFilter responseLoggingFilter;

    @BeforeClass
    public void setup() throws FileNotFoundException {
        RestAssured.baseURI = Routes.BASE_URL;
        configReader = new ConfigReader();

//        setup filters for Logging
        FileOutputStream fos = new FileOutputStream("./logs/test_logging.log");
        PrintStream log = new PrintStream(fos, true);
        requestLoggingFilter = new RequestLoggingFilter(log);
        responseLoggingFilter = new ResponseLoggingFilter(log);
        RestAssured.filters(requestLoggingFilter, responseLoggingFilter);
    }

    //    Helper method for Descending productIDs
    boolean isSortedProductsDescending(List<Integer> productIds) {
        for (int i = 0; i < productIds.size()-1; i++) {
            if (productIds.get(i)<productIds.get(i+1)) {
                return false;
            }
        }
        return true;
    }

    //    Helper method for Descending productIDs
//    boolean isSortedProductsDescending(List<Integer> productIds){
//        for (int i = productIds.size()-1; i> 0; i--) {
//            if (productIds.get(i) < productIds.get(i+1)) {
//                return false;
//            }
//        }
//        return true;
//    }

    //    Helper method for Ascending productIDs
    boolean isSortedProductsAscending(List<Integer> productIds) {
        for (int i = 0; i < productIds.size()-1; i++) {
            if (productIds.get(i) > productIds.get(i+1)) {
                return false;
            }
        }
        return true;
    }



}