import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<Persona> listaPersonas = Utilidades.cargarLista();

        JFrame menu = new JFrame("Sistema de Personas");
        menu.setSize(300, 200);
        menu.setLayout(new GridLayout(3, 1));

        JButton btnAdmin = new JButton("Ingresar como Admin");
        JButton btnCliente = new JButton("Ingresar como Cliente");
        JButton btnSalir = new JButton("Salir");

        menu.add(btnAdmin);
        menu.add(btnCliente);
        menu.add(btnSalir);

        btnAdmin.addActionListener(e -> new AdminGUI(listaPersonas));
        btnCliente.addActionListener(e -> new ClienteGUI(listaPersonas));
        btnSalir.addActionListener(e -> {
            Utilidades.guardarLista(listaPersonas);
            System.exit(0);
        });

        menu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menu.setVisible(true);
    }
}
