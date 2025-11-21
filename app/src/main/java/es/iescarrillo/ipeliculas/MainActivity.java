package es.iescarrillo.ipeliculas;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private PeliculaAdapter adapter;
    private List<Pelicula> peliculas;

    /**
     * Metodo que se ejecuta cuando se crea la actividad
     * Inicializa el RecyclerView, el adaptador y las peliculas
     *
     * @param savedInstanceState El estado guardado de la actividad, si lo hay
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("CARTELERA DE CINE");
        }
        recyclerView = findViewById(R.id.recyclerProducts);
        // Crea una lista de películas
        peliculas = new ArrayList<>();
        peliculas.add(new Pelicula("Avatar", "Ciencia ficción", "James Cameron", new Date(109, 11, 18), R.drawable.avatar, 4, "Ambientada en Pandora, donde los humanos buscan extraer un mineral valioso mientras Jake Sully, un ex-marine parapléjico, participa en el programa Avatar para controlar un cuerpo Na'vi y comprender a la población local.", "Jake Sully, un exmarine parapléjico enviado al exuberante mundo de Pandora, se enfrenta a un extraordinario descubrimiento cuando entra en contacto con los Na'vi, una civilización profundamente conectada con su tierra. A través de su avatar, Jake aprende a valorar su cultura, su espiritualidad y su relación con la naturaleza mientras se ve dividido entre su deber militar y el nuevo sentido de pertenencia que encuentra. El conflicto entre humanos invasores y nativos desencadena un enfrentamiento que obligará a Jake a decidir quién quiere ser realmente y qué está dispuesto a sacrificar para proteger Pandora."));
        peliculas.add(new Pelicula("Titanic", "Drama", "James Cameron", new Date(97, 11, 19), R.drawable.titanic, 3, "Relata el viaje inaugural del Titanic, un barco considerado insumergible, mientras Rose y Jack viven una relación marcada por diferencias sociales y una tragedia inminente que cambiará sus vidas.", "A bordo del lujoso RMS Titanic, Rose, una joven atrapada en un compromiso que detesta, encuentra en Jack una puerta hacia la libertad y la autenticidad. Su relación crece en medio del choque entre clases sociales, creando un vínculo emocional tan intenso como prohibido. Cuando el barco colisiona con un iceberg, la tragedia transforma su historia de amor en una lucha desesperada por sobrevivir, revelando el coraje, la injusticia y la fragilidad humana ante un destino inevitable."));
        peliculas.add(new Pelicula("The Lord of the Rings: The Fellowship of the Ring", "Fantasía", "Peter Jackson", new Date(101, 11, 19), R.drawable.anillo, 2, "Presenta un mundo donde un antiguo anillo amenaza con sumirlo todo en oscuridad, mientras Frodo, un hobbit común, se embarca en una misión peligrosa para destruirlo y proteger la Tierra Media.", "Frodo Bolsón hereda el Anillo Único sin comprender el peso devastador que conlleva. Cuando descubre su verdadera naturaleza, se une a una comunidad formada por hobbits, humanos, un elfo, un enano y un mago para emprender un viaje que cambiará el destino de la Tierra Media. Enfrentando criaturas siniestras, paisajes peligrosos y la tentación del propio Anillo, la Comunidad del Anillo deberá mantener su unión frente a amenazas físicas y espirituales que buscan destruirlos."));
        peliculas.add(new Pelicula("The Dark Knight", "Acción", "Christopher Nolan", new Date(108, 6, 18), R.drawable.batman, 4, "Retrata la lucha de Batman por salvar Gotham cuando aparece un enemigo impredecible; el Joker desafía las reglas morales del héroe y siembra caos con métodos que ponen en jaque a toda la ciudad.", "Batman, junto al fiscal Harvey Dent y el comisionado Gordon, intenta desmantelar el crimen organizado de Gotham, pero la aparición del Joker, un criminal impredecible que disfruta del caos, desata una cadena de atentados psicológicos y morales. El enfrentamiento obliga a Batman a cuestionar los límites de su propia ética, mientras la ciudad entera se sumerge en una espiral de miedo. La batalla entre orden y anarquía alcanza un clímax en el que cada decisión tiene un costo devastador."));
        peliculas.add(new Pelicula("Coco", "Animación", "Lee Unkrich", new Date(117, 10, 22), R.drawable.coco, 5, "Cuenta la historia de Miguel, un niño con pasión por la música en una familia que la prohíbe, y cómo un viaje accidental al Mundo de los Muertos lo impulsa a descubrir verdades ocultas sobre su linaje.", "Miguel, un niño enamorado de la música pese a la estricta prohibición de su familia, se ve transportado accidentalmente al vibrante Mundo de los Muertos durante el Día de Muertos. Allí, acompañado por Héctor, emprende una aventura emocional donde descubre secretos familiares, traiciones enterradas y la importancia de recordar a los que ya no están. Su viaje transforma su visión de la música, la familia y la identidad, revelando que el amor perdura más allá de la muerte."));
        peliculas.add(new Pelicula("Dune", "Ciencia ficción", "Denis Villeneuve", new Date(121, 9, 22), R.drawable.dune, 5, "Ambientada en el árido planeta Arrakis, donde las grandes casas compiten por el control de la especia, mientras Paul Atreides descubre su destino en un conflicto que podría cambiar el equilibrio del universo.", "Paul Atreides, heredero de la Casa Atreides, es arrojado a un destino monumental cuando su familia es traicionada tras asumir el dominio del peligroso planeta Arrakis, única fuente de la especia que controla el comercio y la supervivencia del imperio. Perseguido y obligado a sobrevivir entre los Fremen, Paul comienza a comprender que sus visiones proféticas podrían convertirlo en el centro de un conflicto religioso y político capaz de alterar el universo entero."));
        peliculas.add(new Pelicula("Jurassic Park", "Aventura", "Steven Spielberg", new Date(93, 5, 11), R.drawable.park, 2, "Narra la visita a un parque donde dinosaurios clonados viven entre humanos, pero la seguridad falla y los visitantes deben sobrevivir mientras las criaturas se liberan y el caos envuelve la isla.", "Un parque temático revolucionario creado con tecnología capaz de clonar dinosaurios se convierte en un escenario de terror cuando un fallo en los sistemas de seguridad permite que los depredadores escapen. Expertos, visitantes y trabajadores deben enfrentarse a criaturas prehistóricas en un entorno salvaje donde la ciencia, la ambición humana y la naturaleza colisionan con consecuencias catastróficas. La supervivencia se convierte en la única prioridad."));
        peliculas.add(new Pelicula("Inglourious Basterds", "Bélica", "Quentin Tarantino", new Date(109, 7, 21), R.drawable.inglourious, 1, "Se desarrolla en una Europa ocupada durante la guerra, donde un comando estadounidense especializado en misiones brutales se cruza con el plan personal de una joven judía decidida a vengar la muerte de su familia.", "En plena Segunda Guerra Mundial, un escuadrón de soldados estadounidenses conocido como 'Los Bastardos' ejecuta una estrategia violenta para sembrar miedo entre las fuerzas nazis. Paralelamente, Shosanna, la superviviente de una masacre familiar, dirige un cine en París y planea una venganza cuidadosamente elaborada. Ambos caminos convergen en una operación explosiva destinada a cambiar el curso de la historia mediante fuego, ingenio y brutalidad."));
        peliculas.add(new Pelicula("Wall-E", "Animación", "Andrew Stanton", new Date(108, 5, 27), R.drawable.wall, 4, "Sigue a un pequeño robot que limpia un planeta Tierra abandonado, cuya rutina cambia al encontrar una prueba de vida y conocer a EVE, iniciando un viaje que podría restaurar la humanidad.", "Wall-E, el último robot funcional en una Tierra convertida en vertedero, pasa sus días compactando basura y admirando restos de la civilización perdida. Su rutina cambia cuando encuentra una planta, una prueba de vida crucial que lo lleva a conocer a EVE, un robot explorador avanzado. Juntos emprenden un viaje espacial que revela el abandono humano, su dependencia tecnológica y la posibilidad de reconstruir el planeta desde cero."));
        peliculas.add(new Pelicula("Mad Max: Fury Road", "Acción", "George Miller", new Date(115, 4, 15), R.drawable.mad, 0, "Situada en un desierto postapocalíptico dominado por tiranos, donde Max se une a Furiosa en una huida desesperada que desencadena una persecución frenética mientras liberan a un grupo de mujeres oprimidas.", "En un mundo devastado por guerras y escasez, Max Rockatansky es capturado por los esbirros de Immortan Joe, un tirano que controla el agua y esclaviza a la población. Tras escapar, une fuerzas con la Imperator Furiosa, quien traiciona al tirano para liberar a un grupo de mujeres sometidas. Juntos emprenden una carrera frenética a través del desierto, enfrentándose a hordas de enemigos en vehículos infernales mientras buscan un lugar donde renacer la esperanza."));

        // Configuramos el adaptador con las peliculas y lo asociamos al RecyclerView
        adapter = new PeliculaAdapter(this, peliculas);
        recyclerView.setAdapter(adapter);
        recyclerView.scheduleLayoutAnimation(); // Con esto agregamos una animacion al RecyclerView
    }


    /**
     * Infla el menu de opciones de la actividad
     *
     * @param menu El menu que se va a inflar
     * @return true si el menu se inflo correctamente, false si ha habido un fallo
     */
    public boolean onCreateOptionsMenu(Menu menu){
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }

    /**
     * Maneja el click en los elementos del menu
     *
     * @param item El item que se ha seleccionado
     * @return true si la acción fue manejada
     */
    public boolean onOptionsItemSelected(MenuItem item) {
        // Si el item que se selecciona tiene el id menu
        if(item.getItemId() == R.id.menu){
            // Crea un intent para abrir la actividad AcercaDe
            Intent intent = new Intent(this, AcercaDe.class);
            startActivity(intent);
            return true;
        } else {
            return super.onOptionsItemSelected(item);
        }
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