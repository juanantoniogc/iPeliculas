package es.iescarrillo.ipeliculas;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AcercaDe extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_acerca_de);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Habilita el boton de retroceso en la ActionBar

    }
    /**
     * Maneja el boton de volver del ActionBar
     *
     * @return devuelve true si se realizo correctamente la accion o false si ha habido un error
     */
    public boolean onSupportNavigateUp() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        return true;
    }


    /**
     * Se ejecuta justo antes de que la actividad sea visible
     */
    @Override
    protected void onStart() {

        super.onStart();
    }

    /**
     * Se ejecuta cuando la actividad esta visible y el usuario puede interactuar
     */
    @Override
    protected void onResume() {

        super.onResume();
    }

    /**
     * Se ejecuta cuando otra actividad gana el foco
     */
    @Override
    protected void onPause() {

        super.onPause();
    }

    /**
     * Se ejecuta cuando la actividad deja de ser visible
     */
    @Override
    protected void onStop() {

        super.onStop();
    }

    /**
     * Se ejecuta despues de onStop si la actividad vuelve a primer plano
     */
    @Override
    protected void onRestart() {

        super.onRestart();
    }

    /**
     * Se ejecuta justo antes de que la actividad sea destruida
     */
    @Override
    protected void onDestroy() {

        super.onDestroy();
    }
}
