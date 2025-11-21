package es.iescarrillo.ipeliculas;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class PeliculaAdapter extends RecyclerView.Adapter<PeliculaAdapter.PeliculaViewHolder> {

    private List<Pelicula> listaPeliculas;
    private Context context;
    /**
     * Constructor del adaptador, se pasa el contexto y la lista de peliculas
     *
     * @param context El contexto de la actividad
     * @param listaPeliculas La lista de objetos Pelicula que se mostrara en el RecyclerView
     */
    public PeliculaAdapter(Context context, List<Pelicula> listaPeliculas) {
        this.context = context;
        this.listaPeliculas = listaPeliculas;
    }

    public static class PeliculaViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPelicula, estrella1, estrella2, estrella3, estrella4, estrella5;
        TextView titulo, genero, breveDescripcion;

        /**
         * Constructor para inicializar las vistas del ViewHolder
         *
         * @param itemView La vista del item individual en el RecyclerView
         */
        public PeliculaViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPelicula = itemView.findViewById(R.id.img_film);
            titulo = itemView.findViewById(R.id.text_title);
            genero = itemView.findViewById(R.id.text_topic);
            breveDescripcion = itemView.findViewById(R.id.text_small_description);
            estrella1 = itemView.findViewById(R.id.star1);
            estrella2 = itemView.findViewById(R.id.star2);
            estrella3 = itemView.findViewById(R.id.star3);
            estrella4 = itemView.findViewById(R.id.star4);
            estrella5 = itemView.findViewById(R.id.star5);
        }
    }

    /**
     * Crea el ViewHolder para cada item del RecyclerView
     *
     * @param parent El contenedor del RecyclerView
     * @param viewType El tipo de vista
     * @return El ViewHolder que contiene las vistas del item
     */
    @NonNull
    @Override
    public PeliculaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Rellena el layout de un item de pelicula y lo pasa al ViewHolder
        View view = LayoutInflater.from(context).inflate(R.layout.item_pelicula, parent, false);
        return new PeliculaViewHolder(view);
    }

    /**
     * Asocia los datos de la pelicula a las vistas en el ViewHolder
     *
     * @param holder El ViewHolder donde se mostraran los datos
     * @param position La posicion de la pelicula dentro de la lista
     */
    @Override
    public void onBindViewHolder(@NonNull PeliculaViewHolder holder, int position) {
        // Obtiene la pelicula en la posicion correspondiente
        Pelicula pelicula = listaPeliculas.get(position);

        // Establece los datos en las vistas
        holder.titulo.setText(pelicula.getTitulo());
        holder.genero.setText(pelicula.getGenero());
        holder.breveDescripcion.setText(pelicula.getDescripcionCorta());

        // Usamos Glide para cargar la imagen de la pelocula
        Glide.with(holder.itemView.getContext())
                .load(pelicula.getImagen())
                .into(holder.imgPelicula);

        // Establece las estrellas segun la calificación de la pelicula
        // Las estrellas las he hecho con view, ya que pense una forma para que el usuario pueda calificar las peliculas de forma interactiva
        // Usando un onClick
        int rating = pelicula.getEstrellas();  // Obtenemos las estrellas de la pelicula
        setEstrellas(holder, rating);

        // Ejecuta la animacion solo la primera vez que el item aparece
        if (holder.itemView.getAnimation() == null) {
            Animation animation = AnimationUtils.loadAnimation(context, R.anim.item_fade_in);
            holder.itemView.startAnimation(animation);
        }

        // Establecemos el comportamiento al hacer clic en un item
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("pelicula", pelicula);  // Pasamos la pelicula a la siguiente actividad
            context.startActivity(intent);  // Iniciamos la actividad
        });
    }

    /**
     * Establece las estrellas llenas o vacias dependiendo de la calificación de la pelicula
     *
     * @param holder El ViewHolder que contiene las vistas de las estrellas
     * @param rating La calificacion de la pelicula
     */
    private void setEstrellas(PeliculaViewHolder holder, int rating) {
        // Creamos un array de las 5 estrellas
        ImageView[] estrellas = {holder.estrella1,holder.estrella2,holder.estrella3,holder.estrella4,holder.estrella5
        };

        // Recorremos todas las estrellas y  ponemos el estilo si estan llenas o vacias segun la calificacion
        for (int i = 0; i < estrellas.length; i++) {
            if (i < rating) {
                estrellas[i].setImageResource(R.drawable.estrellallena);  // Estrella llena
            } else {
                estrellas[i].setImageResource(R.drawable.estrellavacia);  // Estrella vacía
            }
        }
    }

    /**
     * Devuelve el numero total de items en la lista
     *
     * @return El número total de peliculas en la lista
     */
    @Override
    public int getItemCount() {
        return listaPeliculas.size();
    }
}
