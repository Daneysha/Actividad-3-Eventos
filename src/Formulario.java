import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class Formulario extends JFrame {
    private JTextField txtNombre;
    private JButton btnSaludar;
    private JButton btnLimpiar;
    private JCheckBox chkMayusculas;
    private JComboBox<String> cbIdioma;
    private JLabel lblSaludo;
    private JLabel lblResultado;

    private Map<String, String> saludos;
    private Map<String, Color> coloresIdioma;

    public Formulario() {
        inicializarSaludos();
        inicializarColores();
        inicializarComponentes();
        configurarEventos();
    }

    private void inicializarSaludos() {
        saludos = new HashMap<>();
        saludos.put("Español", "¡Hola");
        saludos.put("Inglés", "Hello");
        saludos.put("Francés", "Bonjour");
        saludos.put("Japonés", "Konnichiwa");
    }

    private void inicializarColores() {
        coloresIdioma = new HashMap<>();
        coloresIdioma.put("Español", Color.BLUE);
        coloresIdioma.put("Inglés", Color.RED);
        coloresIdioma.put("Francés", Color.MAGENTA);
        coloresIdioma.put("Japonés", Color.BLACK);
    }

    private void inicializarComponentes() {
        setTitle("Aplicación de Saludos - Extensión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0;
        c.gridy = 0;
        add(new JLabel("Nombre:"), c);

        c.gridx = 1;
        c.gridy = 0;
        c.gridwidth = 2;
        txtNombre = new JTextField(20);
        add(txtNombre, c);

        c.gridwidth = 1; // Reset gridwidth

        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 3;
        chkMayusculas = new JCheckBox("Saludo en mayúsculas");
        add(chkMayusculas, c);

        c.gridwidth = 1;

        c.gridx = 0;
        c.gridy = 2;
        add(new JLabel("Idioma:"), c);

        c.gridx = 1;
        c.gridy = 2;
        c.gridwidth = 2;
        String[] idiomas = {"Español", "Inglés", "Francés", "Japonés"};
        cbIdioma = new JComboBox<>(idiomas);
        add(cbIdioma, c);

        c.gridwidth = 1;

        c.gridx = 0;
        c.gridy = 3;
        btnSaludar = new JButton("Saludar");
        add(btnSaludar, c);

        c.gridx = 1;
        c.gridy = 3;
        btnLimpiar = new JButton("Limpiar");
        add(btnLimpiar, c);

        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 3;
        lblSaludo = new JLabel("Saludo:");
        lblSaludo.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblSaludo, c);

        c.gridx = 0;
        c.gridy = 5;
        c.gridwidth = 3;
        lblResultado = new JLabel("");
        lblResultado.setFont(new Font("Arial", Font.PLAIN, 16));
        lblResultado.setHorizontalAlignment(SwingConstants.CENTER);
        lblResultado.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        lblResultado.setOpaque(true);
        lblResultado.setBackground(Color.WHITE);
        lblResultado.setPreferredSize(new Dimension(300, 40));
        add(lblResultado, c);

        pack();
        setLocationRelativeTo(null);
    }

    private void configurarEventos() {
        // Evento para el botón Saludar
        btnSaludar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saludar();
            }
        });

        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarCampos();
            }
        });

        cbIdioma.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    cambiarColorTexto();
                }
            }
        });

        txtNombre.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saludar();
            }
        });
    }

    private void saludar() {
        String nombre = txtNombre.getText().trim();
        String idiomaSeleccionado = (String) cbIdioma.getSelectedItem();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, ingresa un nombre", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String saludoBase = saludos.get(idiomaSeleccionado);
        String saludoCompleto = saludoBase + " " + nombre + "!";

        if (chkMayusculas.isSelected()) {
            saludoCompleto = saludoCompleto.toUpperCase();
        }

        lblResultado.setText(saludoCompleto);
        cambiarColorTexto();
    }

    private void cambiarColorTexto() {
        String idiomaSeleccionado = (String) cbIdioma.getSelectedItem();
        Color color = coloresIdioma.get(idiomaSeleccionado);
        lblResultado.setForeground(color);

        // Actualizar también el texto del saludo según el idioma
        String idioma = (String) cbIdioma.getSelectedItem();
        lblSaludo.setText("Saludo en " + idioma + ":");
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        lblResultado.setText("");
        chkMayusculas.setSelected(false);
        cbIdioma.setSelectedIndex(0);
        cambiarColorTexto();
        txtNombre.requestFocus();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Formulario().setVisible(true);
            }
        });
    }
}