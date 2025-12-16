package pt.ipleiria.estg.dei.coworkipleiria;

import android.content.Context;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;

import java.util.Queue;

//Meu singleton, vai que dá.
public class ApiManager {
    private static ApiManager instance;
    private RequestQueue requestQueue;
    private static final String BASE_URL = "http://192.168.1.78:8080/cowork/frontend/web/api"; //Aqui eu chamo a api mãe.hahahaha

    public static String authToken = null;
    public static String username = "";

    private ApiManager(Context context) {
        requestQueue = Volley.newRequestQueue(context.getApplicationContext());
    }

    public static synchronized ApiManager getInstance(Context context) {
        if (instance == null) {
            instance = new ApiManager(context.getApplicationContext());
        }
        return instance;
    }

    public RequestQueue getRequestQueue() {
        return requestQueue;
    }

    public <T> void addToRequestQueue(Request<T> req) {
        getRequestQueue().add(req);
    }

    public static String getBaseUrl() {
        return BASE_URL;
    }

    public boolean isLoggedIn() {
        return authToken != null;
    }

    public static void logout() {
        authToken = null;
        username = "";
    }
}
