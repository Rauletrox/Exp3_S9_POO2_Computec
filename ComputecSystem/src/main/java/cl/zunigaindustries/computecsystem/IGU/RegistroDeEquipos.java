
package cl.zunigaindustries.computecsystem.IGU;

import cl.zunigaindustries.computecsystem.logica.Equipo;
import cl.zunigaindustries.computecsystem.persistencia.EquipoDAO;
import java.awt.Color;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;


public class RegistroDeEquipos extends javax.swing.JFrame {

    
    public RegistroDeEquipos() {
        initComponents();
        
        // --- CÓDIGO PARA CARGAR Y ESCALAR EL ICONO (IMÁGEN) ---
        
        // La ruta debe ser relativa a la raíz del classpath (src/main/resources) y debe empezar con '/'
        // Asegúrate de que tu imagen esté en: src/main/resources/images/logo_zuniga_industries.png
        String imagePath = "/Logo_Computec.png"; 

        // 1. Cargar la imagen de forma segura
        URL imageUrl = getClass().getResource(imagePath);

        if (imageUrl != null) {
            // El recurso se encontró
            ImageIcon originalIcon = new ImageIcon(imageUrl);

            // 2. Escalar la imagen para que encaje en el JLabel (jLabel1)
            // Es mejor obtener el tamaño del JLabel *después* de que se ha visualizado (pero esto es una solución común para IGU)
            // Si el ícono no se muestra, intenta establecer el tamaño del JLabel manualmente o usa un 'ComponentListener'.
            
            // Usamos un valor fijo si 'jLabel1' aún no tiene tamaño, o usamos el tamaño real si ya está definido.
            int labelWidth = jLabel1.getWidth() > 0 ? jLabel1.getWidth() : 200; // 200 es un ejemplo de tamaño predeterminado
            int labelHeight = jLabel1.getHeight() > 0 ? jLabel1.getHeight() : 100; // 100 es un ejemplo de tamaño predeterminado

            Image scaledImage = originalIcon.getImage().getScaledInstance(labelWidth, labelHeight, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);

            // 3. Establecer la imagen en el JLabel
            jLabel1.setIcon(scaledIcon);
        } else {
            // Imprimir un error si el recurso no se encuentra para facilitar la depuración
            System.err.println("❌ ERROR: No se pudo encontrar el recurso de imagen: " + imagePath);
            // Opcionalmente, puedes establecer un texto en el JLabel para indicar el error
            jLabel1.setText("Logo no encontrado");
        }
        // --- FIN DEL CÓDIGO PARA CARGAR IMÁGEN ---
        // ✅ CONFIGURAR LISTENER PARA CAMBIOS EN EL COMBOBOX
        configurarListenerTipoEquipo();
        
        // ✅ ESTADO INICIAL DE CAMPOS
        actualizarCamposSegunTipo();
        
        
        // Conectar botones
        btnGuardar.addActionListener(e -> guardarEquipo());
        btnLimpiar.addActionListener(e -> limpiarCampos());
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        cmbTipoEquipo = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtDescripcionModelo = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtCPU = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtValorEquipo = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        cmbDiscoDuro = new javax.swing.JComboBox<>();
        cmbRAM = new javax.swing.JComboBox<>();
        txtStock = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel11 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtFuenteDePoder = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        chbSi = new javax.swing.JCheckBox();
        txtPantalla = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txtPuertosUSB = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(23, 23, 28));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("REGISTRO DE EQUIPOS");

        jLabel1.setText("Logo de Computec");

        cmbTipoEquipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-", "desktop", "laptop" }));
        cmbTipoEquipo.setToolTipText("Indique el equipo que desea registrar");
        cmbTipoEquipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbTipoEquipoActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("PARA DESKTOP");

        jLabel4.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Descripción del Modelo");

        txtDescripcionModelo.setToolTipText("Ingrese la potencia de la fuente de poder");

        jLabel5.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("CPU");

        txtCPU.setToolTipText("Indicar CPU Ej: Intel i9, M1, Razen 3");

        jLabel6.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("RAM(GB)");

        jLabel7.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Disco duro");

        jLabel8.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Valor del Equipo");

        txtValorEquipo.setToolTipText("Indique el valor en pesos Chilenos");

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        jButton3.setText("Volver al Manú Principal");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        cmbDiscoDuro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-", "128GB", "256GB", "512GB", "1TB", "2TB" }));
        cmbDiscoDuro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDiscoDuroActionPerformed(evt);
            }
        });

        cmbRAM.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-", "4GB", "8GB", "16GB", "32GB" }));

        jLabel10.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Stock");

        jLabel11.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Tipo de equipo");
        jLabel11.setToolTipText("Seleccione un tipo de equipo primero");

        jLabel9.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("PARA LAPTOPS");

        jLabel12.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Potencia de la fuente de poder");
        jLabel12.setToolTipText("Campo solo para desktops");

        jLabel13.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Tamaño de pantalla (Pulgadas)");
        jLabel13.setToolTipText("Campo solo para laptops");

        jLabel14.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("¿Pantalla Touch?");
        jLabel14.setToolTipText("Campo solo para laptops");

        chbSi.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        chbSi.setForeground(new java.awt.Color(255, 255, 255));
        chbSi.setText("SI");

        jLabel15.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("N° puertos USB");
        jLabel15.setToolTipText("Campo solo para laptops");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbTipoEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(19, 19, 19))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtCPU, javax.swing.GroupLayout.DEFAULT_SIZE, 70, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtDescripcionModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbRAM, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(278, 278, 278)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(224, 224, 224)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 323, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbDiscoDuro, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtStock, javax.swing.GroupLayout.DEFAULT_SIZE, 79, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtValorEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(153, 153, 153))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSeparator2)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addComponent(jLabel3)
                        .addGap(335, 335, 335)
                        .addComponent(jLabel9))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnGuardar)
                            .addComponent(jLabel12))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(29, 29, 29)
                                .addComponent(btnLimpiar)
                                .addGap(38, 38, 38)
                                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtFuenteDePoder, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(83, 83, 83)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel14)
                                        .addGap(18, 18, 18)
                                        .addComponent(chbSi))
                                    .addComponent(jLabel13))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtPantalla))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtPuertosUSB, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 873, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(51, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(jLabel2)
                .addGap(31, 31, 31)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel5)
                        .addComponent(jLabel6)
                        .addComponent(jLabel7)
                        .addComponent(jLabel10)
                        .addComponent(jLabel8)
                        .addComponent(jLabel11)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCPU, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDescripcionModelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbTipoEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbRAM, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbDiscoDuro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtValorEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(jLabel13)
                    .addComponent(txtFuenteDePoder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPantalla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(chbSi)
                    .addComponent(jLabel15)
                    .addComponent(txtPuertosUSB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnLimpiar)
                    .addComponent(jButton3))
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 930, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        MainMenu pantalla = new MainMenu();
        pantalla.setVisible(true);
        pantalla.setLocationRelativeTo(null);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void cmbTipoEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipoEquipoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbTipoEquipoActionPerformed

    private void cmbDiscoDuroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDiscoDuroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbDiscoDuroActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        guardarEquipo();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JCheckBox chbSi;
    private javax.swing.JComboBox<String> cmbDiscoDuro;
    private javax.swing.JComboBox<String> cmbRAM;
    private javax.swing.JComboBox<String> cmbTipoEquipo;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTextField txtCPU;
    private javax.swing.JTextField txtDescripcionModelo;
    private javax.swing.JTextField txtFuenteDePoder;
    private javax.swing.JTextField txtPantalla;
    private javax.swing.JTextField txtPuertosUSB;
    private javax.swing.JTextField txtStock;
    private javax.swing.JTextField txtValorEquipo;
    // End of variables declaration//GEN-END:variables

    private void guardarEquipo() {
    // Validar tipo de equipo
        String tipoSeleccionado = (String) cmbTipoEquipo.getSelectedItem();
        if (tipoSeleccionado.equals("-")) {
            JOptionPane.showMessageDialog(this, "❌ Debe seleccionar un tipo de equipo");
            return;
        }
        
        // Validar campos obligatorios comunes
        if (txtCPU.getText().isEmpty() || txtDescripcionModelo.getText().isEmpty() || 
            txtStock.getText().isEmpty() || txtValorEquipo.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "❌ Todos los campos obligatorios deben estar completos");
            return;
        }
        
        // Crear objeto Equipo
        Equipo equipo = new Equipo();
        
        // Configurar tipo de equipo
        if (tipoSeleccionado.equals("laptop")) {
            equipo.setTipo_equipo("LAPTOP");
        } else if (tipoSeleccionado.equals("desktop")) {
            equipo.setTipo_equipo("DESKTOP");
        }
        
        // Campos comunes
        equipo.setDescripcion_modelo(txtDescripcionModelo.getText());
        equipo.setCpu(txtCPU.getText());
        
        // RAM - convertir de String a int
        String ramStr = (String) cmbRAM.getSelectedItem();
        try {
            int ram = Integer.parseInt(ramStr.replace("GB", ""));
            equipo.setRam_gb(ram);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "❌ Formato de RAM inválido");
            return;
        }
        
        // Disco duro
        String discoDuro = (String) cmbDiscoDuro.getSelectedItem();
        equipo.setDisco_duro(discoDuro);
        
        // Stock
        try {
            int stock = Integer.parseInt(txtStock.getText());
            equipo.setStock(stock);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "❌ Stock debe ser un número entero");
            return;
        }
        
        // Precio
        try {
            double precio = Double.parseDouble(txtValorEquipo.getText());
            equipo.setPrecio(precio);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "❌ Precio debe ser un número válido");
            return;
        }
        
        // Campos específicos según el tipo
        if (equipo.getTipo_equipo().equals("DESKTOP")) {
            // Validar campos de desktop
            if (txtFuenteDePoder.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "❌ La fuente de poder es obligatoria para desktop");
                return;
            }
            
            equipo.setPotencia_fuente(txtFuenteDePoder.getText());
            // Por defecto, usar "OTHER" como factor de forma
            equipo.setFactor_forma("OTHER");
            
            // ✅ LIMPIAR CAMPOS DE LAPTOP (por seguridad)
            equipo.setTamano_pantalla(0);
            equipo.setEs_touch(false);
            equipo.setCantidad_puertos_usb(0);
            
        } else if (equipo.getTipo_equipo().equals("LAPTOP")) {
            // Validar campos de laptop
            if (txtPantalla.getText().isEmpty() || txtPuertosUSB.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "❌ Todos los campos de laptop son obligatorios");
                return;
            }
            
            // Tamaño de pantalla
            try {
                double pantalla = Double.parseDouble(txtPantalla.getText());
                equipo.setTamano_pantalla(pantalla);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "❌ Tamaño de pantalla debe ser un número válido");
                return;
            }
            
            // Es touch
            equipo.setEs_touch(chbSi.isSelected());
            
            // Puertos USB
            try {
                int puertosUSB = Integer.parseInt(txtPuertosUSB.getText());
                equipo.setCantidad_puertos_usb(puertosUSB);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "❌ Puertos USB debe ser un número entero");
                return;
            }
            // ✅ LIMPIAR CAMPOS DE DESKTOP (por seguridad)
            equipo.setPotencia_fuente("");
            equipo.setFactor_forma("");
        }
        
        // Guardar en la base de datos
        EquipoDAO equipoDAO = new EquipoDAO();
        boolean guardado = equipoDAO.guardarEquipo(equipo);
        
        if (guardado) {
            JOptionPane.showMessageDialog(this, "✅ Equipo guardado correctamente");
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "❌ Error al guardar el equipo");
        }
    }

        private void limpiarCampos() {
            cmbTipoEquipo.setSelectedIndex(0);
            txtCPU.setText("");
            txtDescripcionModelo.setText("");
            cmbRAM.setSelectedIndex(0);
            cmbDiscoDuro.setSelectedIndex(0);
            txtStock.setText("");
            txtValorEquipo.setText("");
            txtFuenteDePoder.setText("");
            txtPantalla.setText("");
            chbSi.setSelected(false);
            txtPuertosUSB.setText("");
            
            // ✅ ACTUALIZAR ESTADO DE CAMPOS DESPUÉS DE LIMPIAR
            actualizarCamposSegunTipo();
        }

    private void configurarListenerTipoEquipo() {
       cmbTipoEquipo.addActionListener(e -> actualizarCamposSegunTipo());
    }
    
    
    // ✅ MÉTODO PARA ACTUALIZAR CAMPOS SEGÚN EL TIPO SELECCIONADO
    private void actualizarCamposSegunTipo() {
      String tipoSeleccionado = (String) cmbTipoEquipo.getSelectedItem();
    
    if (tipoSeleccionado == null) return;
    
    switch (tipoSeleccionado) {
            case "desktop":
                // ✅ HABILITAR campos de Desktop
                txtFuenteDePoder.setEnabled(true);
                txtFuenteDePoder.setBackground(Color.WHITE);

                // ✅ DESHABILITAR campos de Laptop
                txtPantalla.setEnabled(false);
                txtPantalla.setBackground(Color.LIGHT_GRAY);
                txtPantalla.setText("");

                chbSi.setEnabled(false);
                chbSi.setSelected(false);

                txtPuertosUSB.setEnabled(false);
                txtPuertosUSB.setBackground(Color.LIGHT_GRAY);
                txtPuertosUSB.setText("");
                break;

            case "laptop":
                // ✅ DESHABILITAR campos de Desktop
                txtFuenteDePoder.setEnabled(false);
                txtFuenteDePoder.setBackground(Color.LIGHT_GRAY);
                txtFuenteDePoder.setText("");

                // ✅ HABILITAR campos de Laptop
                txtPantalla.setEnabled(true);
                txtPantalla.setBackground(Color.WHITE);

                chbSi.setEnabled(true);

                txtPuertosUSB.setEnabled(true);
                txtPuertosUSB.setBackground(Color.WHITE);
                break;

            default: // Caso "-"
                // ✅ DESHABILITAR todos los campos específicos
                txtFuenteDePoder.setEnabled(false);
                txtFuenteDePoder.setBackground(Color.LIGHT_GRAY);
                txtFuenteDePoder.setText("");

                txtPantalla.setEnabled(false);
                txtPantalla.setBackground(Color.LIGHT_GRAY);
                txtPantalla.setText("");

                chbSi.setEnabled(false);
                chbSi.setSelected(false);

                txtPuertosUSB.setEnabled(false);
                txtPuertosUSB.setBackground(Color.LIGHT_GRAY);
                txtPuertosUSB.setText("");
                break;
        }
    }
}

