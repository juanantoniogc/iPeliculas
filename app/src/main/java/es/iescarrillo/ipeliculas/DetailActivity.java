package es.iescarrillo.ipeliculas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;

public class DetailActivity extends AppCompatActivity {

    ImageView imgDetalle;
    TextView txtTitulo, txtGenero, txtDirector, txtFecha, txtDescripcion;
    ImageView estrella1, estrella2, estrella3, estrella4, estrella5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);  // Habilita el boton de retroceso en la ActionBar
        getSupportActionBar().setTitle("Detalles");  // Esto pone el titulo de la ActionBar

        // Inicializan los componentes de la interfaz
        imgDetalle = findViewById(R.id.img_film);
        txtTitulo = findViewById(R.id.title);
        txtGenero = findViewById(R.id.topic);
        txtDirector = findViewById(R.id.director);
        txtFecha = findViewById(R.id.date);
        txtDescripcion = findViewById(R.id.description);

        estrella1 = findViewById(R.id.star1);
        estrella2 = findViewById(R.id.star2);
        estrella3 = findViewById(R.id.star3);
        estrella4 = findViewById(R.id.star4);
        estrella5 = findViewById(R.id.star5);

        // Se obtiene la pelicula pasada a traves del Intent
        Pelicula p = (Pelicula) getIntent().getSerializableExtra("pelicula");

        // Se configuran los datos de la pelicula
        imgDetalle.setImageResource(p.getImagen());
        txtTitulo.setText(p.getTitulo());
        txtGenero.setText(p.getGenero());
        txtDirector.setText("Director: " + p.getDirector());

        // Se formatea la fecha para mostrarla bien
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        txtFecha.setText("Fecha de estreno: " + sdf.format(p.getFecha()));

        // Llamamos a la funcion que pone las estrellas segun la calificacion
        setEstrellas(p.getEstrellas());
        txtDescripcion.setText(p.getDescripcion());
    }

    /**
     * Establece las estrellas llenas o vacias según la calificacion
     *
     * @param rating Son las estrellas que tiene la pelicula
     *
     */
    private void setEstrellas(int rating) {
        ImageView[] estrellas = { estrella1, estrella2, estrella3, estrella4, estrella5 };

        // Aqui se asignan las estrellas llenas o vacias segun la calificacion
        for (int i = 0; i < estrellas.length; i++) {
            if (i < rating) {
                estrellas[i].setImageResource(R.drawable.estrellallena);  // Estrella llena
            } else {
                estrellas[i].setImageResource(R.drawable.estrellavacia);  // Estrella vacia
            }
        }
    }

    /**
     * Maneja el boton de volver del ActionBar
     *
     * @return devuelve true si se realizo correctamente la accion o false si ha habido un error
     */
    @Override
    public boolean onSupportNavigateUp() {
        // Accion cuando se presiona el boton de retroceso en la ActionBar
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
