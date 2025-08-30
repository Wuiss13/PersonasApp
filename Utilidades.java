import java.io.*;
import java.util.ArrayList;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class Utilidades {

    private static final String RUTA = "personas.json";

    public static void guardarLista(ArrayList<Persona> lista) {
        try (Writer writer = new FileWriter(RUTA)) {
            Gson gson = new Gson();
            gson.toJson(lista, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Persona> cargarLista() {
        try (Reader reader = new FileReader(RUTA)) {
            Gson gson = new Gson();
            return gson.fromJson(reader, new TypeToken<ArrayList<Persona>>(){}.getType());
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }
}
