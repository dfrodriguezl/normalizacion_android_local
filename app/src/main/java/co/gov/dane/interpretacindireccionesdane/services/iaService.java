package co.gov.dane.interpretacindireccionesdane.services;

import android.content.Context;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class iaService {

    private static final String BASE_URL = "https://geonormalizacion.dane.gov.co/normalizacion-ia/normalizar"; // Cambia por tu API
    private final RequestQueue requestQueue;

    public iaService(Context context) {
        requestQueue = Volley.newRequestQueue(context);
    }

    public interface IaCallback<T> {
        void onSuccess(T response);
        void onError(String errorMessage);
    }

    public <T> void sendPostRequest(Object body, Class<T> clazz, final IaCallback<T> callback) {
        GsonRequest<T> request = new GsonRequest<>(
                Request.Method.POST,
                BASE_URL,
                body,
                clazz,
                callback::onSuccess,
                error -> callback.onError(error.toString())
        );
        requestQueue.add(request);
    }
}
