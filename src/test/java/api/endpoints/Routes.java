package api.endpoints;


/*swagger url-https://petstore.swagger.io
 * create user(POST) - https://petstore.swagger.io/v2/user
 * get user(GET)-https://petstore.swagger.io/v2/user/{username}
 * update user(PUT)-https://petstore.swagger.io/v2/user/{username}
 * delete user(DELETE)-https://petstore.swagger.io/v2/user/{username}
 */
import java.util.ResourceBundle;

public class Routes {

    static ResourceBundle routes = ResourceBundle.getBundle("routes");

    public static String base_url = routes.getString("base_url");

    public static String post_url = routes.getString("post_url");
    public static String get_url = routes.getString("get_url");
    public static String update_url = routes.getString("update_url");
    public static String delete_url = routes.getString("delete_url");
}

	
	//Store Module
	 
	 
	 //Pet Module
	 
	 

