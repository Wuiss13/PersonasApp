import java.io.Serializable;

public class Persona implements Serializable {
    private static int contador = 1;
    private int id;
    private String nombre, apellidoP, apellidoM, direccion;
    private int edad;
    private String fotoPath;
    private String cvPath;

    public Persona(String nombre, String apellidoP, String apellidoM, String direccion, int edad, String fotoPath, String cvPath) {
        this.id = contador++;
        this.nombre = nombre;
        this.apellidoP = apellidoP;
        this.apellidoM = apellidoM;
        this.direccion = direccion;
        this.edad = edad;
        this.fotoPath = fotoPath;
        this.cvPath = cvPath;
    }

    // Getters y setters
    public int getId() { return id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidoP() { return apellidoP; }
    public void setApellidoP(String apellidoP) { this.apellidoP = apellidoP; }

    public String getApellidoM() { return apellidoM; }
    public void setApellidoM(String apellidoM) { this.apellidoM = apellidoM; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getFotoPath() { return fotoPath; }
    public void setFotoPath(String fotoPath) { this.fotoPath = fotoPath; }

    public String getCvPath() { return cvPath; }
    public void setCvPath(String cvPath) { this.cvPath = cvPath; }

    @Override
    public String toString() {
        return "ID: " + id +
               "\nNombre: " + nombre + " " + apellidoP + " " + apellidoM +
               "\nEdad: " + edad +
               "\nDirección: " + direccion +
               "\nFoto: " + fotoPath +
               "\nCV: " + cvPath;
    }
}
