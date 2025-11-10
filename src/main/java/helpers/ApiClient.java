package helpers;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.Map;

public class ApiClient {

    public static final String BASE_URL = "https://restful-booker.herokuapp.com";

    private static RequestSpecification baseRequest(){
        return RestAssured.given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .accept("application/json");
    }

    public static Response postRequest(String endpoint, Object body, Map<String, Object> queryParams){
        RequestSpecification request = baseRequest();
        if(queryParams != null){
            request.queryParams(queryParams);
        }
        if(body != null){
            request.body(body);
        }
        return request.post(endpoint);
    }

    public static Response getRequest(String endpoint){
        RequestSpecification request = baseRequest();
        return request.get(endpoint);
    }

    public static Response putRequest(String endpoint, Object body, Map<String, Object> headers){
        RequestSpecification request = baseRequest();
        if(headers != null){
            request.headers(headers);
        }
        if(body != null){
            request.body(body);
        }
        return request.put(endpoint);
    }

    public static Response deleteRequest(String endpoint, Map<String, Object> headers){
        RequestSpecification request = baseRequest();
        if(headers != null){
            request.headers(headers);
        }
        return request.delete(endpoint);
    }

}