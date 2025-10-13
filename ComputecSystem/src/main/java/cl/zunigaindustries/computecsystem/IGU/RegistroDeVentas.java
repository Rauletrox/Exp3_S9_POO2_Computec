
package cl.zunigaindustries.computecsystem.IGU;

import cl.zunigaindustries.computecsystem.logica.Cliente;
import cl.zunigaindustries.computecsystem.logica.Equipo;
import cl.zunigaindustries.computecsystem.logica.Venta;
import cl.zunigaindustries.computecsystem.persistencia.ClienteDAO;
import cl.zunigaindustries.computecsystem.persistencia.EquipoDAO;
import cl.zunigaindustries.computecsystem.persistencia.VentaDAO;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class RegistroDeVentas extends javax.swing.JFrame {

    private Cliente clienteSeleccionado;
    private Equipo equipoSeleccionado;
    private double precioOriginal; // Para guardar el precio sin descuento
    
    public RegistroDeVentas() {
        initComponents();
        
        // ✅ INICIALIZAR
        clienteSeleccionado = null;
        equipoSeleccionado = null;
        
        // ✅ CARGAR EQUIPOS DISPONIBLES
        cargarEquiposDisponibles();
        
        // ✅ CONECTAR BOTONES
        btnBuscarCliente.addActionListener(e -> buscarCliente());
        btnRegistroVenta.addActionListener(e -> registrarVenta());
        
        // ✅ INICIALIZAR COMBOBOX DE DESCUENTO
        inicializarComboDescuento();
        
        // ✅ AGREGAR MOUSE LISTENER A LA TABLA (ESTO FALTA)
        tablaEquipos.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            tablaEquiposMouseClicked(evt);
            }
        });
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSeparator2 = new javax.swing.JSeparator();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel3 = new javax.swing.JLabel();
        txtClienteRUT = new javax.swing.JTextField();
        txtNombreApellido = new javax.swing.JTextField();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaEquipos = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtComuna = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtemail = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtCelular = new javax.swing.JTextField();
        btnBuscarCliente = new javax.swing.JButton();
        btnRegistroVenta = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolverMenu = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        cmbDescuento = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        txtValorFinal = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(23, 23, 28));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("REGISTRO DE VENTAS");

        jLabel9.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Ingrese el R.U.N del Cliente");

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Nombre y Apellido:");

        jLabel3.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("SELECCIÓN DE PRODUCTOS");

        jLabel4.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("DATOS DEL CLIENTE");

        tablaEquipos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tablaEquipos);

        jLabel5.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Dirección:");

        jLabel6.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Comuna:");

        jLabel7.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Correo electrónico");

        jLabel8.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Número de celular:");

        btnBuscarCliente.setText("BUSCAR CLIENTE");
        btnBuscarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarClienteActionPerformed(evt);
            }
        });

        btnRegistroVenta.setText("REGISTRAR VENTA");
        btnRegistroVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistroVentaActionPerformed(evt);
            }
        });

        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnVolverMenu.setText("VOLVER AL MENÚ PRINCIPAL");
        btnVolverMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverMenuActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("% Descuento");

        cmbDescuento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "0", "15", "30", "50" }));
        cmbDescuento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDescuentoActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("%");

        txtValorFinal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtValorFinalActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Valor Final");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1))
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSeparator3))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addGap(270, 270, 270))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(317, 317, 317))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtClienteRUT, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addGap(18, 18, 18)
                                .addComponent(txtCelular))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel6))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtNombreApellido, javax.swing.GroupLayout.DEFAULT_SIZE, 210, Short.MAX_VALUE)
                                    .addComponent(txtComuna))))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGap(138, 138, 138)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnBuscarCliente))
                                .addContainerGap())
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel5)
                                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel7)
                                            .addComponent(jLabel10))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtemail)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(cmbDescuento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel11)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel12)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(txtValorFinal)))
                                        .addContainerGap())))))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(218, 218, 218)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 323, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(92, 92, 92)
                .addComponent(btnRegistroVenta)
                .addGap(46, 46, 46)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 98, Short.MAX_VALUE)
                .addComponent(btnVolverMenu)
                .addGap(100, 100, 100))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(161, 161, 161)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtClienteRUT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 19, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtNombreApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(txtemail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(11, 11, 11))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(txtComuna, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtCelular, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(cmbDescuento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(txtValorFinal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(56, 56, 56)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnRegistroVenta, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnVolverMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(41, 41, 41))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVolverMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverMenuActionPerformed
        MainMenu pantalla = new MainMenu();
        pantalla.setVisible(true);
        pantalla.setLocationRelativeTo(null);
    }//GEN-LAST:event_btnVolverMenuActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnBuscarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarClienteActionPerformed
        buscarCliente();
    }//GEN-LAST:event_btnBuscarClienteActionPerformed

    private void btnRegistroVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistroVentaActionPerformed
        registrarVenta();
    }//GEN-LAST:event_btnRegistroVentaActionPerformed

    private void cmbDescuentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDescuentoActionPerformed
        aplicarDescuento();
    }//GEN-LAST:event_cmbDescuentoActionPerformed

    private void txtValorFinalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtValorFinalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtValorFinalActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscarCliente;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistroVenta;
    private javax.swing.JButton btnVolverMenu;
    private javax.swing.JComboBox<String> cmbDescuento;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JTable tablaEquipos;
    private javax.swing.JTextField txtCelular;
    private javax.swing.JTextField txtClienteRUT;
    private javax.swing.JTextField txtComuna;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtNombreApellido;
    private javax.swing.JTextField txtValorFinal;
    private javax.swing.JTextField txtemail;
    // End of variables declaration//GEN-END:variables

    // ✅ MÉTODO PARA BUSCAR CLIENTE POR RUT
    private void buscarCliente() {
        String rut = txtClienteRUT.getText().trim();
        
        if (rut.isEmpty()) {
            JOptionPane.showMessageDialog(this, "❌ Ingrese un RUT para buscar");
            return;
        }
        
        ClienteDAO clienteDAO = new ClienteDAO();
        clienteSeleccionado = clienteDAO.buscarClientePorRut(rut);
        
        if (clienteSeleccionado != null) {
            // ✅ LLENAR CAMPOS CON DATOS DEL CLIENTE
            txtNombreApellido.setText(clienteSeleccionado.getNombre_completo());
            txtDireccion.setText(clienteSeleccionado.getDireccion());
            txtComuna.setText(clienteSeleccionado.getComuna());
            txtemail.setText(clienteSeleccionado.getEmail());
            txtCelular.setText(clienteSeleccionado.getTelefono());
            
            JOptionPane.showMessageDialog(this, "✅ Cliente encontrado");
        } else {
            JOptionPane.showMessageDialog(this, "❌ No se encontró cliente con RUT: " + rut);
            limpiarCamposCliente();
        }
    }
    
    // ✅ MÉTODO PARA CARGAR EQUIPOS EN LA TABLA
    private void cargarEquiposDisponibles() {
        EquipoDAO equipoDAO = new EquipoDAO();
        List<Equipo> equipos = equipoDAO.obtenerEquiposDisponibles();
        
        String[] columnNames = {
            "ID",
            "Tipo", 
            "Descripción", 
            "CPU", 
            "Disco Duro", 
            "RAM (GB)", 
            "Precio", 
            "Stock"
        };
        
        if (equipos.isEmpty()) {
            Object[][] data = {{"", "No hay equipos disponibles", "", "", "", "", "", ""}};
            DefaultTableModel model = new DefaultTableModel(data, columnNames) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            tablaEquipos.setModel(model);
        } else {
            Object[][] data = new Object[equipos.size()][8];
            
            for (int i = 0; i < equipos.size(); i++) {
                Equipo equipo = equipos.get(i);
                data[i][0] = equipo.getId_equipo();
                data[i][1] = equipo.getTipo_equipo();
                data[i][2] = equipo.getDescripcion_modelo();
                data[i][3] = equipo.getCpu();
                data[i][4] = equipo.getDisco_duro();
                data[i][5] = equipo.getRam_gb();
                data[i][6] = String.format("$%,.0f", equipo.getPrecio());
                data[i][7] = equipo.getStock();
            }
            
            DefaultTableModel model = new DefaultTableModel(data, columnNames) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            
            tablaEquipos.setModel(model);
            configurarTablaEquipos();
        }
    }
    
    // ✅ MÉTODO CORREGIDO PARA REGISTRAR VENTA
    private void registrarVenta() {
        // Validar cliente seleccionado
        if (clienteSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "❌ Primero busque y seleccione un cliente");
            return;
        }

        // Validar equipo seleccionado
        int filaSeleccionada = tablaEquipos.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "❌ Seleccione un equipo de la tabla");
            return;
        }

        // Validar que tenemos precioOriginal
        if (precioOriginal == 0) {
            JOptionPane.showMessageDialog(this, "❌ Error: Precio no disponible. Seleccione el equipo nuevamente");
            return;
        }

        // Obtener datos del equipo seleccionado
        int idEquipo = (int) tablaEquipos.getValueAt(filaSeleccionada, 0);
        int stock = (int) tablaEquipos.getValueAt(filaSeleccionada, 7);
        String nombreEquipo = tablaEquipos.getValueAt(filaSeleccionada, 2).toString();

        // Validar stock
        if (stock < 1) {
            JOptionPane.showMessageDialog(this, "❌ Stock insuficiente para este equipo");
            return;
        }

        // Obtener descuento seleccionado
        String descuentoStr = (String) cmbDescuento.getSelectedItem();
        double descuento = Double.parseDouble(descuentoStr.replace("%", ""));

        // Calcular precio con descuento correctamente
        double descuentoMonto = precioOriginal * (descuento / 100);
        double precioConDescuento = precioOriginal - descuentoMonto;

        // Crear objeto Venta
        Venta venta = new Venta();
        venta.setId_cliente(clienteSeleccionado.getId_cliente());
        venta.setId_equipo(idEquipo);
        venta.setCantidad(1);
        venta.setSubtotal(precioOriginal); // Precio sin descuento
        venta.setDescuento(descuento);     // Porcentaje de descuento
        venta.setTotal(precioConDescuento); // Precio final con descuento

        // ✅ USAR EL NUEVO MÉTODO CON VALIDACIÓN INTEGRADA
        VentaDAO ventaDAO = new VentaDAO();
        boolean ventaRegistrada = ventaDAO.registrarVentaConValidacion(venta);

        if (ventaRegistrada) {
            String mensaje = "✅ Venta registrada correctamente\n" +
                            "Cliente: " + clienteSeleccionado.getNombre_completo() + "\n" +
                            "Equipo: " + nombreEquipo + "\n" +
                            "Precio original: " + String.format("$%,.0f", precioOriginal) + "\n";

            if (descuento > 0) {
                mensaje += "Descuento: " + (int)descuento + "%\n" +
                          "Total con descuento: " + String.format("$%,.0f", precioConDescuento);
            } else {
                mensaje += "Total: " + String.format("$%,.0f", precioConDescuento);
            }

            JOptionPane.showMessageDialog(this, mensaje);

            // ✅ ACTUALIZAR TABLA Y LIMPIAR
            cargarEquiposDisponibles();
            limpiarCampos();

        } else {
            // ❌ LA VENTA NO SE REGISTRÓ - POSIBLE COMPRA DUPLICADA
            JOptionPane.showMessageDialog(this, 
                "⚠️ COMPRA DUPLICADA\n\n" +
                "El cliente " + clienteSeleccionado.getNombre_completo() + 
                " ya compró anteriormente:\n" +
                "• " + nombreEquipo + "\n\n" +
                "No puede comprar el mismo producto dos veces.",
                "Compra Duplicada", 
                JOptionPane.WARNING_MESSAGE);
        }
    }
  
    
    // ✅ MÉTODO PARA LIMPIAR CAMPOS
    private void limpiarCampos() {
        txtClienteRUT.setText("");
        limpiarCamposCliente();
        clienteSeleccionado = null;
        equipoSeleccionado = null;
        precioOriginal = 0;
        tablaEquipos.clearSelection();
        cmbDescuento.setSelectedIndex(0);
        txtValorFinal.setText("");
    }
    
    private void limpiarCamposCliente() {
        txtNombreApellido.setText("");
        txtDireccion.setText("");
        txtComuna.setText("");
        txtemail.setText("");
        txtCelular.setText("");
    }
    
    // ✅ MÉTODO PARA CONFIGURAR TABLA
    private void configurarTablaEquipos() {
        try {
            if (tablaEquipos.getColumnModel().getColumnCount() >= 8) {
                tablaEquipos.getColumnModel().getColumn(0).setPreferredWidth(40);  // ID
                tablaEquipos.getColumnModel().getColumn(1).setPreferredWidth(80);  // Tipo
                tablaEquipos.getColumnModel().getColumn(2).setPreferredWidth(150); // Descripción
                tablaEquipos.getColumnModel().getColumn(3).setPreferredWidth(120); // CPU
                tablaEquipos.getColumnModel().getColumn(4).setPreferredWidth(80);  // Disco
                tablaEquipos.getColumnModel().getColumn(5).setPreferredWidth(60);  // RAM
                tablaEquipos.getColumnModel().getColumn(6).setPreferredWidth(80);  // Precio
                tablaEquipos.getColumnModel().getColumn(7).setPreferredWidth(50);  // Stock
            }
            
            tablaEquipos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
            tablaEquipos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
            
        } catch (Exception e) {
            System.out.println("⚠️ Error al configurar tabla: " + e.getMessage());
        }
    }

    //✅ MÉTODO PARA INICIALIZAR COMBOBOX DE DESCUENTO
    private void inicializarComboDescuento() {
        cmbDescuento.removeAllItems();
        cmbDescuento.addItem("0");
        cmbDescuento.addItem("15");
        cmbDescuento.addItem("30");
        cmbDescuento.addItem("50");
        cmbDescuento.setSelectedIndex(0);
    }
    
    // ✅ MÉTODO PARA APLICAR DESCUENTO
    private void aplicarDescuento() {
    System.out.println("🔍 aplicarDescuento() ejecutándose...");
    System.out.println("Equipo seleccionado: " + (equipoSeleccionado != null));
    System.out.println("Precio original: " + precioOriginal);
    
    if (equipoSeleccionado == null || precioOriginal == 0) {
        txtValorFinal.setText("Seleccione un equipo primero");
        return;
    }
    
    try {
        String descuentoSeleccionado = (String) cmbDescuento.getSelectedItem();
        System.out.println("Descuento seleccionado: " + descuentoSeleccionado);
        
        // ✅ CORREGIR: Extraer solo el número del descuento
        double descuento = Double.parseDouble(descuentoSeleccionado.replace("%", ""));
        
        // ✅ CORREGIR: Calcular correctamente el precio con descuento
        double descuentoMonto = precioOriginal * (descuento / 100);
        double precioConDescuento = precioOriginal - descuentoMonto;

        // ✅ CORREGIR: Formatear correctamente sin decimales
        String texto = String.format("$%,.0f", precioConDescuento);
        if (descuento > 0) {
            texto += " (" + (int)descuento + "% desc.)";
        }
        
        txtValorFinal.setText(texto);
        System.out.println("✅ Precio original: " + precioOriginal);
        System.out.println("✅ Descuento aplicado: " + descuento + "%");
        System.out.println("✅ Precio final calculado: " + texto);
        
        txtValorFinal.setText(texto);
        System.out.println("✅ Precio final calculado: " + texto);
        
    } catch (Exception e) {
        System.out.println("❌ Error en aplicarDescuento: " + e.getMessage());
        e.printStackTrace();
        txtValorFinal.setText("Error en cálculo");
    }
   }
    
    // ✅ ACTUALIZAR EL MÉTODO DE SELECCIÓN DE EQUIPO
    // (Cuando el usuario selecciona un equipo en la tabla)
    private void tablaEquiposMouseClicked(java.awt.event.MouseEvent evt) {                                          
    int fila = tablaEquipos.getSelectedRow();
    if (fila >= 0) {
        try {
            System.out.println("🎯 Equipo seleccionado en fila: " + fila);
            
            // Obtener el precio de la tabla
            String precioStr = tablaEquipos.getValueAt(fila, 6).toString();
            System.out.println("Precio en tabla: " + precioStr);
            
            // Limpiar el formato del precio ($1,200,000 → 1200000)
            precioStr = precioStr.replace("$", "").replace(",", "").replace(".", "").trim();
            
            // ✅ VERIFICAR que el string no esté vacío después de limpiar
            if (precioStr.isEmpty()) {
                throw new NumberFormatException("Precio vacío después de limpiar formato");
            }
            
            precioOriginal = Double.parseDouble(precioStr);
            
            // Crear objeto equipo seleccionado
            equipoSeleccionado = new Equipo();
            equipoSeleccionado.setId_equipo((int) tablaEquipos.getValueAt(fila, 0));
            
            System.out.println("Precio original establecido: " + precioOriginal);
            
            // Aplicar descuento actual
            aplicarDescuento();
            
        } catch (Exception e) {
            System.out.println("❌ Error al seleccionar equipo: " + e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al seleccionar el equipo: " + e.getMessage());
            }
        }
    }
}
    


