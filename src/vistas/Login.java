package vistas;

import vistas.MenuPrincipal;
import dao.UsuariosDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import sistemaventacelulares.Estilos;
import modelo.Usuarios;


public class Login extends javax.swing.JFrame {

    public Login() {
        initComponents();
        setLocationRelativeTo(null);
        // Pintamos el panel principal con el color oscuro del nuevo diseño
    panelFondo.setBackground(Estilos.COLOR_FONDO_OSCURO);

    // Pintamos el botón de un color morado moderno
    btnIngresar.setBackground(Estilos.COLOR_MORADO);
    btnIngresar.setForeground(java.awt.Color.WHITE); // Letras blancas
    btnIngresar.setFont(Estilos.FUENTE_BOTON); // Letra moderna
    lblUsuario.setForeground(java.awt.Color.WHITE);
    lblPassword.setForeground(java.awt.Color.WHITE);
    lblTitulo.setForeground(Estilos.COLOR_MORADO);
    lblSubtitulo.setForeground(java.awt.Color.LIGHT_GRAY);
    txtUsuario.setBorder(javax.swing.BorderFactory.createLineBorder(Estilos.COLOR_MORADO));
    txtPassword.setBorder(javax.swing.BorderFactory.createLineBorder(Estilos.COLOR_MORADO));
    }

    @SuppressWarnings("unchecked")
   // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelFondo = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        btnIngresar = new javax.swing.JButton();
        lblOlvidePass = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema de Venta de Celulares - Login");
        setResizable(false);

        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("📱 CelularShop");

        lblSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitulo.setText("Sistema de Venta de Celulares");

        lblUsuario.setText("Usuario:");

        txtUsuario.setToolTipText("Ingrese su usuario");

        lblPassword.setText("Contraseña:");

        txtPassword.setToolTipText("Ingrese su contraseña");

        btnIngresar.setText("INGRESAR");
        btnIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarActionPerformed(evt);
            }
        });

        lblOlvidePass.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblOlvidePass.setText("¿Olvidaste tu contraseña?");

        org.jdesktop.layout.GroupLayout panelFondoLayout = new org.jdesktop.layout.GroupLayout(panelFondo);
        panelFondo.setLayout(panelFondoLayout);
        panelFondoLayout.setHorizontalGroup(
            panelFondoLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(panelFondoLayout.createSequentialGroup()
                .addContainerGap()
                .add(panelFondoLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(lblTitulo, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .add(lblSubtitulo, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .add(lblUsuario, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 300, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(txtUsuario, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 300, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(lblPassword, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 300, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(txtPassword, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 300, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(btnIngresar, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 300, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(lblOlvidePass, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 300, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        panelFondoLayout.setVerticalGroup(
            panelFondoLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(panelFondoLayout.createSequentialGroup()
                .addContainerGap()
                .add(lblTitulo)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(lblSubtitulo)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(lblUsuario)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(txtUsuario, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 35, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(lblPassword)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(txtPassword, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 35, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(btnIngresar, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 40, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(lblOlvidePass)
                .addContainerGap(org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        org.jdesktop.layout.GroupLayout layout = new org.jdesktop.layout.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(layout.createSequentialGroup()
                .addContainerGap()
                .add(panelFondo, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(layout.createSequentialGroup()
                .addContainerGap()
                .add(panelFondo, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarActionPerformed
      // 1. Obtenemos los datos de las cajas
String usuario = txtUsuario.getText();
String pass = String.valueOf(txtPassword.getPassword());

if (!usuario.equals("") && !pass.equals("")) {
    UsuariosDao dao = new UsuariosDao();
    // 2. Consultamos si existe en la BD
    Usuarios usr = dao.loguear(usuario, pass);
    
    if (usr.getUsuario() != null && usr.getPassword() != null) {
        // 3. Si existe, abrimos el Menú y le pasamos el usuario 'usr'
        MenuPrincipal menu = new MenuPrincipal(usr);
        menu.setVisible(true);
        this.dispose(); // Cerramos el Login
    } else {
        JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrecta");
    }
} else {
    JOptionPane.showMessageDialog(null, "Ingrese sus credenciales");
}
    }//GEN-LAST:event_btnIngresarActionPerformed

    public static void main(String args[]) {
    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) { // Esto es lo que da el estilo moderno
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (Exception ex) {
        // Si hay error, carga el tema por defecto
    }
    
    java.awt.EventQueue.invokeLater(() -> {
        new Login().setVisible(true);
    });

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIngresar;
    private javax.swing.JLabel lblOlvidePass;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JPanel panelFondo;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
