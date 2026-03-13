import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private JTextField txtCliente;
    private JTextField txtDestino;
    private JTextArea txtDetalle;
    private JTextArea txtResultado;
    private JComboBox<String> cbTipo;
    private JComboBox<String> cbCanal;

    public VentanaPrincipal() {
        setTitle("Sistema de Notificaciones - Gimnasio");
        setSize(780, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel principal = new JPanel(new BorderLayout(10, 10));
        principal.setBorder(new EmptyBorder(15, 15, 15, 15));
        principal.setBackground(new Color(245, 247, 250));

        JLabel titulo = new JLabel("Sistema de Notificaciones del Gimnasio", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(41, 53, 65));
        principal.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(1, 2, 15, 15));
        centro.setOpaque(false);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createTitledBorder("Datos de envío"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        formulario.add(new JLabel("Cliente:"), gbc);
        gbc.gridx = 1;
        txtCliente = new JTextField(20);
        formulario.add(txtCliente, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formulario.add(new JLabel("Destino:"), gbc);
        gbc.gridx = 1;
        txtDestino = new JTextField(20);
        formulario.add(txtDestino, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formulario.add(new JLabel("Tipo:"), gbc);
        gbc.gridx = 1;
        cbTipo = new JComboBox<>(new String[]{"Recordatorio", "Promoción"});
        formulario.add(cbTipo, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formulario.add(new JLabel("Canal:"), gbc);
        gbc.gridx = 1;
        cbCanal = new JComboBox<>(new String[]{"Email", "WhatsApp"});
        formulario.add(cbCanal, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.anchor = GridBagConstraints.NORTH;
        formulario.add(new JLabel("Detalle:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;

        txtDetalle = new JTextArea(6, 20);
        txtDetalle.setLineWrap(true);
        txtDetalle.setWrapStyleWord(true);
        formulario.add(new JScrollPane(txtDetalle), gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelBotones.setOpaque(false);

        JButton btnEnviar = new JButton("Enviar");
        JButton btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnEnviar);
        panelBotones.add(btnLimpiar);
        formulario.add(panelBotones, gbc);

        JPanel salida = new JPanel(new BorderLayout());
        salida.setBackground(Color.WHITE);
        salida.setBorder(BorderFactory.createTitledBorder("Resultado"));

        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);
        salida.add(new JScrollPane(txtResultado), BorderLayout.CENTER);

        centro.add(formulario);
        centro.add(salida);

        principal.add(centro, BorderLayout.CENTER);
        setContentPane(principal);

        btnEnviar.addActionListener(e -> enviarNotificacion());
        btnLimpiar.addActionListener(e -> limpiarCampos());
    }

    private void enviarNotificacion() {
        CanalEnvio canal;

        if (cbCanal.getSelectedItem().equals("Email")) {
            canal = new EmailAdapter();
        } else {
            canal = new WhatsAppAdapter();
        }

        Notificacion notificacion;

        if (cbTipo.getSelectedItem().equals("Recordatorio")) {
            notificacion = new NotificacionRecordatorio(canal);
        } else {
            notificacion = new NotificacionPromocion(canal);
        }

        String resultado = notificacion.procesarEnvio(
                txtCliente.getText(),
                txtDestino.getText(),
                txtDetalle.getText()
        );

        txtResultado.append("Tipo: " + notificacion.getTipo() + "\n");
        txtResultado.append("Canal: " + canal.getNombreCanal() + "\n");
        txtResultado.append(resultado + "\n");
        txtResultado.append("--------------------------------------------------\n");
    }

    private void limpiarCampos() {
        txtCliente.setText("");
        txtDestino.setText("");
        txtDetalle.setText("");
        txtResultado.setText("");
        cbTipo.setSelectedIndex(0);
        cbCanal.setSelectedIndex(0);
    }
}
