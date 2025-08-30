import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class ClienteGUI extends JFrame {
    private JTextArea area;

    public ClienteGUI(ArrayList<Persona> lista) {
        setTitle("Módulo Cliente");
        setSize(450, 400);
        area = new JTextArea();
        area.setEditable(false);
        add(new JScrollPane(area), BorderLayout.CENTER);
        refrescarLista(lista);
        setVisible(true);
    }

    public void refrescarLista(ArrayList<Persona> lista) {
        area.setText("");
        if (lista.isEmpty()) area.setText("No hay personas registradas");
        else lista.forEach(p -> area.append(p.toString() + "\n-------------------\n"));
    }
}
