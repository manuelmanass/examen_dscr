package es.unavarra.tlm.examen;

import android.view.View;

public class GoogleClickListener implements View.OnClickListener {

    private final MainActivity activity;

    public GoogleClickListener(MainActivity activity) {
        this.activity = activity;
    }

    @Override
    public void onClick(View view) {
        activity.cargarGoogle();
    }
}
