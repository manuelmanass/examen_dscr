package es.unavarra.tlm.examen;

import android.util.Log;

import androidx.annotation.Nullable;

import com.codepath.asynchttpclient.callback.TextHttpResponseHandler;

import okhttp3.Headers;

public class GoogleResponseHandler extends TextHttpResponseHandler {

    private final MainActivity activity;

    public GoogleResponseHandler(MainActivity activity) {
        this.activity = activity;
    }

    @Override
    public void onSuccess(int httpCode, Headers headers, String body) {
        activity.mostrarResultado(body);
    }

    @Override
    public void onFailure(int httpCode, @Nullable Headers headers, String body, Throwable throwable) {
        Log.e("Google", "Error HTTP " + httpCode + ": " + body, throwable);
        String detalle = (throwable != null) ? throwable.toString() : "";
        activity.mostrarError(httpCode, detalle, body);
    }
}
