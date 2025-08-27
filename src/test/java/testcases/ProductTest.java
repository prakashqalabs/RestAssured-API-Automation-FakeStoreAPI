package testcases;

import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import payloads.Payloads;
import pojo.Product;
import routes.Routes;
import utils.ConfigReader;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class  ProductTest extends BaseClass {

    RequestLoggingFilter requestLoggingFilter;
    ResponseLoggingFilter responseLoggingFilter;

    @Test
    void testGetAllProducts() {
        given()
                .when()
                .get(Routes.GET_ALL_PRODUCTS)
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .log().body();
    }

    @Test
    void testGetSingleProductById() {
//        int productId = ConfigReader.getIntValue("productId");
        int productId = ConfigReader.getIntValue("config.properties", "productId");
        given()
                .pathParam("id", productId)
                .when().get(Routes.GET_PRODUCT_BY_ID)
                .then()
                .statusCode(200)
                .log().body();
    }

    @Test
    void getProductWithLimit() {
//        int productLimit = ConfigReader.getIntValue("config.properties","productLimit");
//        System.out.println(productLimit);
        given()
                .pathParam("limit", 3)

                .when()
                .get(Routes.GET_PRODUCTS_WITH_LIMIT)

                .then()
                .statusCode(200)
                .log().body()
                .body("size()", equalTo(3));
    }

    @Test
    void testGetSortedProducts() {
        Response response = given()
                .pathParam("order", "desc")

                .when()
                .get(Routes.GET_PRODUCTS_SORTED)

                .then()
                .statusCode(200)
                .extract().response();

        List<Integer> productIds = response.jsonPath().getList("id", Integer.class);
        System.out.println(productIds);
        assertThat(isSortedProductsDescending(productIds), is(true));
    }

    @Test
    void testAllCategories() {
        given()
                .when()
                .get(Routes.GET_ALL_CATEGORIES)
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .log().body();

        System.out.println(Routes.GET_ALL_CATEGORIES);
    }

    @Test
    void testProductByCategory() {
        String category = ConfigReader.getStringValue("config.properties", "productCategory");
        System.out.println("category is : " + category);
        given()
                .pathParam("category", category)
                .when()
                .get(Routes.GET_PRODUCTS_BY_CATEGORY)
                .then()
                .statusCode(200)
                .body("category", everyItem(notNullValue()))
                .log().body()
                .body("category", everyItem(equalTo("electronics")));
    }

    @Test
    void testAddNewProduct() {
        Product newProduct = Payloads.productPayload();
        int productId = given()
                .contentType(ContentType.JSON)
                .body(newProduct)
                .when()
                .post(Routes.CREATE_PRODUCT)
                .then()
                .log().body()
                .statusCode(201)
                .body("id", notNullValue())
                .body("title", equalTo(newProduct.getTitle()))
                .extract().jsonPath().getInt("id");
        System.out.println(productId);
    }

    @Test
    void testUpdateProduct() {
        int productId = ConfigReader.getIntValue("config.properties", "productId");
        Product updateProduct = Payloads.productPayload();
        given()
                .contentType(ContentType.JSON)
                .body(updateProduct)
                .pathParam("id", productId)

                .when()
                .put(Routes.UPDATE_PRODUCT)

                .then()
                .log().body()
                .statusCode(200)
                .body("title", equalTo(updateProduct.getTitle()));
        System.out.println(productId);
    }

    @Test
    void testDeleteProduct(){
        int productId = ConfigReader.getIntValue("config.properties", "productId");
        given()
                .pathParam("id", productId)

                .when()
                .delete(Routes.DELETE_PRODUCT)

                .then()
                .statusCode(200);
        String filePath = "./src/test/resources/testdata/product.csv";
        System.out.println(filePath);


    }
}
