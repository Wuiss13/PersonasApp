import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;

public class AdminGUI extends JFrame {
    private ArrayList<Persona> lista;

    public AdminGUI(ArrayList<Persona> lista) {
        this.lista = lista;

        setTitle("Módulo Admin");
        setSize(450, 350);
        setLayout(new GridLayout(4, 1));

        JButton btnAgregar = new JButton("Agregar Persona");
        JButton btnEditar = new JButton("Editar Persona");
        JButton btnEliminar = new JButton("Eliminar Persona");
        JButton btnSalir = new JButton("Salir");

        add(btnAgregar);
        add(btnEditar);
        add(btnEliminar);
        add(btnSalir);

        btnAgregar.addActionListener(e -> agregarPersona());
        btnEditar.addActionListener(e -> editarPersona());
        btnEliminar.addActionListener(e -> eliminarPersona());
        btnSalir.addActionListener(e -> dispose());

        setVisible(true);
    }

    private void agregarPersona() {
        Persona p = mostrarFormulario(null);
        if (p != null) {
            lista.add(p);
            JOptionPane.showMessageDialog(this, "Persona agregada ✅");
        }
    }

    private void editarPersona() {
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay personas registradas");
            return;
        }
        String[] nombres = lista.stream().map(Persona::getIdNombre).toArray(String[]::new);
        String seleccion = (String) JOptionPane.showInputDialog(this, "Selecciona persona:", "Editar",
                JOptionPane.PLAIN_MESSAGE, null, nombres, nombres[0]);
        if (seleccion != null) {
            int id = Integer.parseInt(seleccion.split(" - ")[0]);
            Persona persona = lista.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
            Persona actualizado = mostrarFormulario(persona);
            if (actualizado != null) {
                lista.remove(persona);
                lista.add(actualizado);
                JOptionPane.showMessageDialog(this, "Persona editada ✅");
            }
        }
    }

    private void eliminarPersona() {
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay personas registradas");
            return;
        }
        String[] nombres = lista.stream().map(Persona::getIdNombre).toArray(String[]::new);
        String seleccion = (String) JOptionPane.showInputDialog(this, "Selecciona persona a eliminar:", "Eliminar",
                JOptionPane.PLAIN_MESSAGE, null, nombres, nombres[0]);
        if (seleccion != null) {
            int id = Integer.parseInt(seleccion.split(" - ")[0]);
            lista.removeIf(p -> p.getId() == id);
            JOptionPane.showMessageDialog(this, "Persona eliminada ✅");
        }
    }

    private Persona mostrarFormulario(Persona persona) {
        JTextField txtNombre = new JTextField(persona != null ? persona.getNombre() : "");
        JTextField txtApellidoP = new JTextField(persona != null ? persona.getApellidoP() : "");
        JTextField txtApellidoM = new JTextField(persona != null ? persona.getApellidoM() : "");
        JTextField txtDireccion = new JTextField(persona != null ? persona.getDireccion() : "");
        JTextField txtEdad = new JTextField(persona != null ? String.valueOf(persona.getEdad()) : "");

        JButton btnFoto = new JButton("Seleccionar Foto (.jpg)");
        JButton btnCV = new JButton("Seleccionar CV (.pdf)");

        JLabel lblFoto = new JLabel(persona != null ? new File(persona.getFotoPath()).getName() : "Sin seleccionar");
        JLabel lblCV = new JLabel(persona != null ? new File(persona.getCvPath()).getName() : "Sin seleccionar");

        final String[] fotoPath = { persona != null ? persona.getFotoPath() : "" };
        final String[] cvPath = { persona != null ? persona.getCvPath() : "" };

        btnFoto.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                File f = fc.getSelectedFile();
                if (f.getName().toLowerCase().endsWith(".jpg") || f.getName().toLowerCase().endsWith(".jpeg")) {
                    fotoPath[0] = f.getAbsolutePath();
                    lblFoto.setText(f.getName());
                } else JOptionPane.showMessageDialog(this, "Debe seleccionar un archivo JPG");
            }
        });

        btnCV.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                File f = fc.getSelectedFile();
                if (f.getName().toLowerCase().endsWith(".pdf")) {
                    cvPath[0] = f.getAbsolutePath();
                    lblCV.setText(f.getName());
                } else JOptionPane.showMessageDialog(this, "Debe seleccionar un archivo PDF");
            }
        });

        JPanel panel = new JPanel(new GridLayout(8, 2));
        panel.add(new JLabel("Nombre:")); panel.add(txtNombre);
        panel.add(new JLabel("Apellido Paterno:")); panel.add(txtApellidoP);
        panel.add(new JLabel("Apellido Materno:")); panel.add(txtApellidoM);
        panel.add(new JLabel("Dirección:")); panel.add(txtDireccion);
        panel.add(new JLabel("Edad:")); panel.add(txtEdad);
        panel.add(btnFoto); panel.add(lblFoto);
        panel.add(btnCV); panel.add(lblCV);

        int result = JOptionPane.showConfirmDialog(this, panel, persona != null ? "Editar Persona" : "Agregar Persona", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            if (!txtNombre.getText().matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) { JOptionPane.showMessageDialog(this, "Nombre inválido"); return null; }
            if (!txtApellidoP.getText().matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) { JOptionPane.showMessageDialog(this, "Apellido Paterno inválido"); return null; }
            if (!txtApellidoM.getText().matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) { JOptionPane.showMessageDialog(this, "Apellido Materno inválido"); return null; }
            if (txtDireccion.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this, "Dirección vacía"); return null; }

            int edad;
            try { edad = Integer.parseInt(txtEdad.getText()); if (edad <= 0 || edad > 120) throw new NumberFormatException(); }
            catch(NumberFormatException e) { JOptionPane.showMessageDialog(this, "Edad inválida"); return null; }

            if (fotoPath[0].isEmpty() || cvPath[0].isEmpty()) { JOptionPane.showMessageDialog(this, "Debe seleccionar foto y CV"); return null; }

            return new Persona(txtNombre.getText(), txtApellidoP.getText(), txtApellidoM.getText(), txtDireccion.getText(), edad, fotoPath[0], cvPath[0]);
        }
        return null;
    }
}
