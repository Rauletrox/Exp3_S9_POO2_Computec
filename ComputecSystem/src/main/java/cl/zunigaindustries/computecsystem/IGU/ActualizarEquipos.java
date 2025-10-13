
package cl.zunigaindustries.computecsystem.IGU;

import cl.zunigaindustries.computecsystem.logica.Equipo;
import cl.zunigaindustries.computecsystem.persistencia.EquipoDAO;
import java.awt.Color;
import javax.swing.JOptionPane;


public class ActualizarEquipos extends javax.swing.JFrame {

    private Equipo equipoActual;
     private ListaDeEquipos listaDeEquipos; // Referencia a la ventana lista
    
    
    public ActualizarEquipos(Equipo equipo, ListaDeEquipos listaDeEquipos) {
        initComponents();
        this.equipoActual = equipo;
        this.listaDeEquipos = listaDeEquipos;
        
        // ✅ CONFIGURAR LISTENER PARA CAMBIOS EN EL COMBOBOX
        configurarListenerTipoEquipo();
        
        // ✅ CARGAR DATOS DEL EQUIPO EN LOS CAMPOS
        cargarDatosEquipo();
        
        // ✅ CONECTAR BOTONES
        btnActualizar.addActionListener(e -> actualizarEquipo());
    }


    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        cmbTipoEquipo = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        txtCPU = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtDescripcionModelo = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cmbRAM = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        cmbDiscoDuro = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        txtStock = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtValorEquipo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txtFuenteDePoder = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtPantalla = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        chbSi = new javax.swing.JCheckBox();
        jLabel15 = new javax.swing.JLabel();
        txtPuertosUSB = new javax.swing.JTextField();
        btnActualizar = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        btnVolverListaVenta = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(23, 24, 28));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("ACTUALIZAR REGISTRO DE EQUIPOS");

        jLabel11.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Tipo de equipo");
        jLabel11.setToolTipText("Seleccione un tipo de equipo primero");

        cmbTipoEquipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-", "desktop", "laptop" }));
        cmbTipoEquipo.setToolTipText("Indique el equipo que desea registrar");
        cmbTipoEquipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbTipoEquipoActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("CPU");

        txtCPU.setToolTipText("Indicar CPU Ej: Intel i9, M1, Razen 3");

        jLabel4.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Descripción del Modelo");

        txtDescripcionModelo.setToolTipText("Ingrese la potencia de la fuente de poder");

        jLabel6.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("RAM(GB)");

        cmbRAM.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-", "4GB", "8GB", "16GB", "32GB" }));

        jLabel7.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Disco duro");

        cmbDiscoDuro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-", "128GB", "256GB", "512GB", "1TB", "2TB" }));
        cmbDiscoDuro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDiscoDuroActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Stock");

        jLabel8.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Valor del Equipo");

        txtValorEquipo.setToolTipText("Indique el valor en pesos Chilenos");

        jLabel3.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("PARA DESKTOP");

        jLabel12.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Potencia de la fuente de poder");
        jLabel12.setToolTipText("Campo solo para desktops");

        jLabel9.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("PARA LAPTOPS");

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

        btnActualizar.setText("Guardar Cambios");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnVolverListaVenta.setText("Volver a la Lista de Equipos");
        btnVolverListaVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverListaVentaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(155, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(btnActualizar)
                        .addGap(136, 136, 136)
                        .addComponent(btnVolverListaVenta)
                        .addGap(289, 289, 289))))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addContainerGap()
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addGap(71, 71, 71)
                                    .addComponent(jLabel3)
                                    .addGap(335, 335, 335)
                                    .addComponent(jLabel9))
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel12)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(txtFuenteDePoder, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(83, 83, 83)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                            .addComponent(jLabel14)
                                            .addGap(18, 18, 18)
                                            .addComponent(chbSi))
                                        .addComponent(jLabel13))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(txtPantalla))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(txtPuertosUSB, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 873, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(22, 22, 22))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(cmbTipoEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel11))
                            .addGap(19, 19, Short.MAX_VALUE)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txtCPU, javax.swing.GroupLayout.DEFAULT_SIZE, 70, Short.MAX_VALUE)
                                .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtDescripcionModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbRAM, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(6, 6, 6)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbDiscoDuro, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtStock, javax.swing.GroupLayout.DEFAULT_SIZE, 79, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtValorEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addContainerGap()))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(95, 95, 95)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 213, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVolverListaVenta)
                    .addComponent(btnActualizar))
                .addGap(87, 87, 87))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(82, 82, 82)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(68, 68, 68)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel10)
                            .addComponent(jLabel8)
                            .addComponent(jLabel11)))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtCPU, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtDescripcionModelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbTipoEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbRAM, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbDiscoDuro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtValorEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(25, 25, 25)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel3)
                        .addComponent(jLabel9))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel12)
                        .addComponent(jLabel13)
                        .addComponent(txtFuenteDePoder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtPantalla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel14)
                        .addComponent(chbSi)
                        .addComponent(jLabel15)
                        .addComponent(txtPuertosUSB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addContainerGap(135, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbTipoEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipoEquipoActionPerformed
        actualizarCamposSegunTipo();
    }//GEN-LAST:event_cmbTipoEquipoActionPerformed

    private void cmbDiscoDuroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDiscoDuroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbDiscoDuroActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        actualizarEquipo();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnVolverListaVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverListaVentaActionPerformed
        volverALista();
    }//GEN-LAST:event_btnVolverListaVentaActionPerformed

   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnVolverListaVenta;
    private javax.swing.JCheckBox chbSi;
    private javax.swing.JComboBox<String> cmbDiscoDuro;
    private javax.swing.JComboBox<String> cmbRAM;
    private javax.swing.JComboBox<String> cmbTipoEquipo;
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
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextField txtCPU;
    private javax.swing.JTextField txtDescripcionModelo;
    private javax.swing.JTextField txtFuenteDePoder;
    private javax.swing.JTextField txtPantalla;
    private javax.swing.JTextField txtPuertosUSB;
    private javax.swing.JTextField txtStock;
    private javax.swing.JTextField txtValorEquipo;
    // End of variables declaration//GEN-END:variables

    private void configurarListenerTipoEquipo() {
      cmbTipoEquipo.addActionListener(e -> actualizarCamposSegunTipo());
    }

    private void cargarDatosEquipo() {
        System.out.println("🔍 Iniciando carga de datos del equipo...");
        System.out.println("🔍 equipoActual es null? " + (equipoActual == null));
    
        if (equipoActual != null) {
            System.out.println("✅ Cargando datos del equipo: " + equipoActual.getDescripcion_modelo());
            
        // Cargar campos comunes
        String tipoEquipo = equipoActual.getTipo_equipo();
        System.out.println("🔍 Tipo de equipo: " + tipoEquipo);
        
        // ✅ CORREGIR: Convertir a minúsculas para que coincida con el ComboBox
        if (tipoEquipo != null) {
            cmbTipoEquipo.setSelectedItem(tipoEquipo.toLowerCase());
        }
        
        txtDescripcionModelo.setText(equipoActual.getDescripcion_modelo());
        txtCPU.setText(equipoActual.getCpu());
        
        // Cargar RAM (buscar el valor en el combo)
        int ram = equipoActual.getRam_gb();
        System.out.println("🔍 RAM del equipo: " + ram + "GB");
        
        boolean ramEncontrada = false;
        for (int i = 0; i < cmbRAM.getItemCount(); i++) {
            String itemRAM = cmbRAM.getItemAt(i);
            // ✅ CORREGIR: Comparar solo el número (eliminar "GB")
            if (!itemRAM.equals("-") && Integer.parseInt(itemRAM.replace("GB", "").trim()) == ram) {
                cmbRAM.setSelectedIndex(i);
                System.out.println("✅ RAM seleccionada: " + itemRAM);
                ramEncontrada = true;
                break;
            }
        }
        
        if (!ramEncontrada) {
            System.out.println("⚠️ No se encontró la RAM " + ram + " en el ComboBox");
            cmbRAM.setSelectedIndex(0); // Seleccionar el primer item por defecto
        }
        
        // Cargar Disco Duro
        String discoDuro = equipoActual.getDisco_duro();
        System.out.println("🔍 Disco duro del equipo: " + discoDuro);
        
        boolean discoEncontrado = false;
        for (int i = 0; i < cmbDiscoDuro.getItemCount(); i++) {
            if (cmbDiscoDuro.getItemAt(i).equals(discoDuro)) {
                cmbDiscoDuro.setSelectedIndex(i);
                System.out.println("✅ Disco duro seleccionado: " + discoDuro);
                discoEncontrado = true;
                break;
            }
        }
        
        if (!discoEncontrado) {
            System.out.println("⚠️ No se encontró el disco duro " + discoDuro + " en el ComboBox");
            cmbDiscoDuro.setSelectedIndex(0); // Seleccionar el primer item por defecto
        }
        
        txtStock.setText(String.valueOf(equipoActual.getStock()));
        txtValorEquipo.setText(String.valueOf(equipoActual.getPrecio()));
        
        // Cargar campos específicos según el tipo
        if ("DESKTOP".equalsIgnoreCase(tipoEquipo)) {
            System.out.println("🔍 Cargando datos de DESKTOP");
            txtFuenteDePoder.setText(equipoActual.getPotencia_fuente());
            System.out.println("✅ Fuente de poder: " + equipoActual.getPotencia_fuente());
        } else if ("LAPTOP".equalsIgnoreCase(tipoEquipo)) {
            System.out.println("🔍 Cargando datos de LAPTOP");
            txtPantalla.setText(String.valueOf(equipoActual.getTamano_pantalla()));
            chbSi.setSelected(equipoActual.isEs_touch());
            txtPuertosUSB.setText(String.valueOf(equipoActual.getCantidad_puertos_usb()));
            System.out.println("✅ Pantalla: " + equipoActual.getTamano_pantalla());
            System.out.println("✅ Touch: " + equipoActual.isEs_touch());
            System.out.println("✅ Puertos USB: " + equipoActual.getCantidad_puertos_usb());
        }
        
        // Actualizar estado de campos según tipo
        actualizarCamposSegunTipo();
        
    } else {
        System.out.println("❌ equipoActual es null - no se pueden cargar datos");
        JOptionPane.showMessageDialog(this, "❌ Error: No se recibieron datos del equipo");
    }

    }

    private void actualizarEquipo() {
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
        
        // Actualizar objeto Equipo
        equipoActual.setTipo_equipo(tipoSeleccionado.toUpperCase()); // ✅ Convertir a mayúsculas para BD
        equipoActual.setDescripcion_modelo(txtDescripcionModelo.getText());
        equipoActual.setCpu(txtCPU.getText());
        
        // Validar que se haya seleccionado RAM
        String ramStr = (String) cmbRAM.getSelectedItem();
        if (ramStr.equals("-")) {
            JOptionPane.showMessageDialog(this, "❌ Debe seleccionar una cantidad de RAM");
            return;
        }
        
        // ✅ CORREGIDO: RAM - Extraer solo el número (eliminar "GB")
        try {
            // Remover "GB" y convertir a número
            ramStr = ramStr.replace("GB", "").trim();
            int ram = Integer.parseInt(ramStr);
            equipoActual.setRam_gb(ram);
            System.out.println("✅ RAM convertida: " + ram + " GB");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "❌ Formato de RAM inválido: " + ramStr);
            return;
        }
        
        // Validar que se haya seleccionado Disco Duro
        String discoDuro = (String) cmbDiscoDuro.getSelectedItem();
        if (discoDuro.equals("-")) {
            JOptionPane.showMessageDialog(this, "❌ Debe seleccionar un tipo de disco duro");
            return;
        }
        // Disco duro
        equipoActual.setDisco_duro(discoDuro);
        
        
        // Stock
        try {
            int stock = Integer.parseInt(txtStock.getText());
            equipoActual.setStock(stock);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "❌ Stock debe ser un número entero");
            return;
        }
        
        // Precio
        try {
            double precio = Double.parseDouble(txtValorEquipo.getText());
            equipoActual.setPrecio(precio);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "❌ Precio debe ser un número válido");
            return;
        }
        
        // Campos específicos según el tipo
        if (equipoActual.getTipo_equipo().equals("DESKTOP")) {
            // Validar campos de desktop
            if (txtFuenteDePoder.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "❌ La fuente de poder es obligatoria para desktop");
                return;
            }
            
            equipoActual.setPotencia_fuente(txtFuenteDePoder.getText());
            equipoActual.setFactor_forma("OTHER");
            
            // Limpiar campos de laptop
            equipoActual.setTamano_pantalla(0);
            equipoActual.setEs_touch(false);
            equipoActual.setCantidad_puertos_usb(0);
            
        } else if (equipoActual.getTipo_equipo().equals("LAPTOP")) {
            // Validar campos de laptop
            if (txtPantalla.getText().isEmpty() || txtPuertosUSB.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "❌ Todos los campos de laptop son obligatorios");
                return;
            }
            
            // Tamaño de pantalla
            try {
                double pantalla = Double.parseDouble(txtPantalla.getText());
                equipoActual.setTamano_pantalla(pantalla);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "❌ Tamaño de pantalla debe ser un número válido");
                return;
            }
            
            // Es touch
            equipoActual.setEs_touch(chbSi.isSelected());
            
            // Puertos USB
            try {
                int puertosUSB = Integer.parseInt(txtPuertosUSB.getText());
                equipoActual.setCantidad_puertos_usb(puertosUSB);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "❌ Puertos USB debe ser un número entero");
                return;
            }
            
            // Limpiar campos de desktop
            equipoActual.setPotencia_fuente("");
            equipoActual.setFactor_forma("");
        }
        
        // Actualizar en la base de datos
        EquipoDAO equipoDAO = new EquipoDAO();
        boolean actualizado = equipoDAO.actualizarEquipo(equipoActual);
        
        if (actualizado) {
            JOptionPane.showMessageDialog(this, "✅ Equipo actualizado correctamente");
            volverALista();
            // ✅ REFRESCAR LA TABLA ANTES DE CERRAR
            if (listaDeEquipos != null) {
                listaDeEquipos.refrescarTabla();
            }
            // Cerrar esta ventana
            this.dispose();
            
        } else {
            JOptionPane.showMessageDialog(this, "❌ Error al actualizar el equipo");
        }
    
    }

    private void actualizarCamposSegunTipo() {
     String tipoSeleccionado = (String) cmbTipoEquipo.getSelectedItem();
    System.out.println("🔍 Actualizando campos para tipo: " + tipoSeleccionado);
    
    if (tipoSeleccionado == null) return;
    
    // ✅ CORREGIR: Usar equals con minúsculas
    if ("desktop".equals(tipoSeleccionado)) {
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
        
    } else if ("laptop".equals(tipoSeleccionado)) {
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
        
    } else { // Caso "-"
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
    }
}

    private void volverALista() {
    // ✅ CORREGIDO: Usar la referencia existente en lugar de crear nueva instancia
        if (listaDeEquipos != null) {
            listaDeEquipos.refrescarTabla(); // Refrescar los datos
            listaDeEquipos.setVisible(true); // Hacer visible la ventana existente
        }
        this.dispose(); // Solo cerrar esta ventana
    }
    
    
}
