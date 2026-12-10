package es.unavarra.tlm.examen;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.codepath.asynchttpclient.AsyncHttpClient;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button google = (Button) findViewById(R.id.btn_google);
        google.setOnClickListener(new GoogleClickListener(this));
    }

    public void cargarGoogle() {
        TextView resultado = (TextView) findViewById(R.id.txt_resultado);
        resultado.setText(R.string.cargando);

        AsyncHttpClient client = new AsyncHttpClient();
        client.get(Config.URL_GOOGLE, new GoogleResponseHandler(this));
    }

    public void mostrarResultado(String body) {
        TextView resultado = (TextView) findViewById(R.id.txt_resultado);
        resultado.setText(body);
    }

    public void mostrarError(int httpCode, String detalle, String body) {
        TextView resultado = (TextView) findViewById(R.id.txt_resultado);
        resultado.setText(getString(R.string.error_http, httpCode, detalle, body));
    }
}
