package OAuth2_Demo;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static io.restassured.RestAssured.*;

public class GetAccessToken {
    public static void main(String[] args) throws InterruptedException {

        // get code
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://accounts.google.com/o/oauth2/v2/auth?scope=https://www.googleapis.com/auth/userinfo.email&auth_url=https://accounts.google.com/o/oauth2/v2/auth&client_id=692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com&response_type=code&redirect_uri=https://rahulshettyacademy.com/getCourse.php");
//        driver.findElement(By.xpath("//input[@type='email']")).sendKeys("prathamesh.ausekar1@gmail.com");
//        WebElement nextbutton = driver.findElement(By.xpath("//span[text()='Next']"));
//        nextbutton.click();
//        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("googleprathm1234");
//        nextbutton.click();
//        Thread.sleep(3000);
        String url = "https://rahulshettyacademy.com/getCourse.php?code=4%2F0AVGzR1BwoaJNnOiUngtQuf8z7aGLu9zl8LYDphg6zabz26gl-R0E9vbZ-Kdb25gc9jNVjw&scope=email+https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.email+openid&authuser=0&prompt=none";//driver.getCurrentUrl();
        String partURL = url.split("code=")[1];
        String code = partURL.split("&scope")[0];
        System.out.println("Code : " + code);

        // get access token
        Response token_res = given().urlEncodingEnabled(false)
                .queryParams("code", code)
                .queryParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .queryParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
                .queryParams("redirect_uri", "https://rahulshettyacademy.com/getCourse.php")
                .queryParams("grant_type", "authorization_code")
                .when().post("https://www.googleapis.com/oauth2/v4/token");
        System.out.println("response token: " + token_res.asString());
        JsonPath jp = new JsonPath(token_res.asString());

        // get course list
        String acc_token = jp.getString("access_token");
        System.out.println("Token: " + acc_token);
        Response res = given().queryParam("access_token", acc_token)
                .when()
                .get("https://rahulshettyacademy.com/getCourse.php");
        System.out.println("status code: " + res.statusCode());
        System.out.println("response: " + res.asString());
    }
}
