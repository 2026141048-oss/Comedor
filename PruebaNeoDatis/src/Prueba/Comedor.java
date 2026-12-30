package Prueba;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import org.neodatis.odb.ODB;
import org.neodatis.odb.ODBFactory;
import org.neodatis.odb.Objects;
/*
 *COMEDOR UNIVERSITARIO 
 *Controlador de registros ocupados por los estudiantes,
 *de desayuno, almuerzo y cena con una eliminacion manual de los registros
 *
 *@author Marvin Paucar Castro
 *@version 2.0
 */
public class Comedor extends JFrame {

    private static final String BD = "comedor.odb";
    private JTextField txtCodigo, txtNombre;
    private JComboBox<String> cboTurno;
    private DefaultTableModel modeloTabla;
    private JTable tabla;

    public Comedor() {
        setTitle("Comedor Universitario - NeoDatis");
        setSize(600, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. PANEL SUPERIOR (Cajas de texto y botones)
        JPanel panelArriba = new JPanel(new GridLayout(4, 2, 8, 8));
        panelArriba.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        txtCodigo = new JTextField();
        txtNombre = new JTextField();
        cboTurno = new JComboBox<>(new String[]{"Desayuno", "Almuerzo", "Cena"});

        JButton btnGuardar = new JButton("Registrar Ración");
        JButton btnEliminar = new JButton("Eliminar Seleccionado");

        panelArriba.add(new JLabel("Código Universitario:"));
        panelArriba.add(txtCodigo);
        panelArriba.add(new JLabel("Nombre del Estudiante:"));
        panelArriba.add(txtNombre);
        panelArriba.add(new JLabel("Turno:"));
        panelArriba.add(cboTurno);
        panelArriba.add(btnGuardar);
        panelArriba.add(btnEliminar);

        // 2. TABLA CENTRAL (JTable)
        modeloTabla = new DefaultTableModel(new String[]{"Código", "Estudiante", "Turno"}, 0);
        tabla = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tabla);

        add(panelArriba, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // 3. ACCIONES DE LOS BOTONES
        btnGuardar.addActionListener(e -> guardar());
        btnEliminar.addActionListener(e -> eliminar());

        // Cargar datos al iniciar
        cargarTabla();
    }

    private void guardar() {
        String cod = txtCodigo.getText().trim();
        String nom = txtNombre.getText().trim();
        String turno = cboTurno.getSelectedItem().toString();

        if (cod.isEmpty() || nom.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe el código y el nombre.");
            return;
        }

        ODB odb = ODBFactory.open(BD);
        try {
            // Validar que no coma dos veces en el mismo turno
            Objects<Atencion> lista = odb.getObjects(Atencion.class);
            while (lista.hasNext()) {
                Atencion a = lista.next();
                if (a.getCodigo().equals(cod) && a.getTurno().equals(turno)) {
                    JOptionPane.showMessageDialog(this, "Este alumno ya recibió su " + turno);
                    return;
                }
            }

            // Guardar en NeoDatis
            odb.store(new Atencion(cod, nom, turno));
            txtCodigo.setText("");
            txtNombre.setText("");
        } finally {
            odb.close();
        }
        cargarTabla();
    }

    private void eliminar() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una fila de la tabla primero.");
            return;
        }

        String codSeleccionado = modeloTabla.getValueAt(fila, 0).toString();
        String turnoSeleccionado = modeloTabla.getValueAt(fila, 2).toString();

        ODB odb = ODBFactory.open(BD);
        try {
            Objects<Atencion> lista = odb.getObjects(Atencion.class);
            while (lista.hasNext()) {
                Atencion a = lista.next();
                if (a.getCodigo().equals(codSeleccionado) && a.getTurno().equals(turnoSeleccionado)) {
                    odb.delete(a);
                    break;
                }
            }
        } finally {
            odb.close();
        }
        cargarTabla();
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0); // Limpia la tabla
        ODB odb = ODBFactory.open(BD);
        try {
            Objects<Atencion> lista = odb.getObjects(Atencion.class);
            while (lista.hasNext()) {
                Atencion a = lista.next();
                modeloTabla.addRow(new Object[]{a.getCodigo(), a.getEstudiante(), a.getTurno()});
            }
        } finally {
            odb.close();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Comedor().setVisible(true));
    }
}