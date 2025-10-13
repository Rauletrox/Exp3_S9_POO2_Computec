
package cl.zunigaindustries.computecsystem.IGU;

import cl.zunigaindustries.computecsystem.persistencia.ReporteDAO;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Reportes extends javax.swing.JFrame {


    public Reportes() {
        initComponents();
        inicializarComboEquipos();
        cargarDatosReporte(null, null);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtRUT = new javax.swing.JTextField();
        btnFiltrar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        cmbEquipos = new javax.swing.JComboBox<>();
        btnFiltrarEquipo = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaReporteVenta = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        txtTotalEquipos = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtSumaVentas = new javax.swing.JTextField();
        btnVolverMenu = new javax.swing.JButton();
        btnLimpiarFiltros = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("REPORTE DE VENTAS");

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("RUT CLIENTE");

        btnFiltrar.setText("FILTRAR");
        btnFiltrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltrarActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("EQUIPOS");

        cmbEquipos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-", "desktop", "laptop" }));

        btnFiltrarEquipo.setText("FILTRAR EQUIPO");
        btnFiltrarEquipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltrarEquipoActionPerformed(evt);
            }
        });

        tablaReporteVenta.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablaReporteVenta);

        jLabel4.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("TOTAL DE EQUIPOS VENDIDOS");

        txtTotalEquipos.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        jLabel5.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("TOTAL VENDIDO");

        txtSumaVentas.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        btnVolverMenu.setText("VOLVER AL MENÚ PRINCIPAL");
        btnVolverMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverMenuActionPerformed(evt);
            }
        });

        btnLimpiarFiltros.setText("LIMPIAR FILTROS");
        btnLimpiarFiltros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarFiltrosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 772, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(221, 221, 221)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 301, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(15, 15, 15)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel1)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(txtRUT, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(btnFiltrar)
                                    .addGap(60, 60, 60)
                                    .addComponent(jLabel3)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(cmbEquipos, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(btnFiltrarEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 745, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addContainerGap(12, Short.MAX_VALUE))
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(95, 95, 95)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtTotalEquipos))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5)
                            .addGap(133, 133, 133))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(195, 195, 195)
                            .addComponent(txtSumaVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(78, 78, 78))))
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(128, 128, 128)
                    .addComponent(btnVolverMenu)
                    .addGap(75, 75, 75)
                    .addComponent(btnLimpiarFiltros, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(206, 206, 206)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 532, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(jLabel2)
                    .addGap(18, 18, 18)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1)
                        .addComponent(txtRUT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnFiltrar)
                        .addComponent(jLabel3)
                        .addComponent(cmbEquipos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnFiltrarEquipo))
                    .addGap(18, 18, 18)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(31, 31, 31)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel4)
                        .addComponent(jLabel5))
                    .addGap(18, 18, 18)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtTotalEquipos, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtSumaVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(47, 47, 47)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(btnVolverMenu, javax.swing.GroupLayout.DEFAULT_SIZE, 46, Short.MAX_VALUE)
                        .addComponent(btnLimpiarFiltros, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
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

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        aplicarFiltros();
    }//GEN-LAST:event_btnFiltrarActionPerformed

    private void btnFiltrarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarEquipoActionPerformed
        aplicarFiltros();
    }//GEN-LAST:event_btnFiltrarEquipoActionPerformed

    private void btnVolverMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverMenuActionPerformed
        MainMenu pantalla = new MainMenu();
        pantalla.setVisible(true);
        pantalla.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_btnVolverMenuActionPerformed

    private void btnLimpiarFiltrosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarFiltrosActionPerformed
        limpiarFiltros();
    }//GEN-LAST:event_btnLimpiarFiltrosActionPerformed

  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnFiltrarEquipo;
    private javax.swing.JButton btnLimpiarFiltros;
    private javax.swing.JButton btnVolverMenu;
    private javax.swing.JComboBox<String> cmbEquipos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaReporteVenta;
    private javax.swing.JTextField txtRUT;
    private javax.swing.JTextField txtSumaVentas;
    private javax.swing.JTextField txtTotalEquipos;
    // End of variables declaration//GEN-END:variables

    private void inicializarComboEquipos() {
       cmbEquipos.removeAllItems();
        cmbEquipos.addItem("Todos");
        cmbEquipos.addItem("LAPTOP");
        cmbEquipos.addItem("DESKTOP");
    }

    private void cargarDatosReporte(String rut, String tipoEquipo) {
            try {
          ReporteDAO reporteDAO = new ReporteDAO();

          List<Object[]> ventas = reporteDAO.obtenerVentasConFiltros(rut, tipoEquipo);
          int totalEquipos = reporteDAO.obtenerTotalEquiposVendidos(rut, tipoEquipo);
          double sumaVentas = reporteDAO.obtenerSumaTotalVentas(rut, tipoEquipo);

          txtTotalEquipos.setText(String.valueOf(totalEquipos));
          txtSumaVentas.setText(String.format("$%,.0f", sumaVentas));

          
          String[] columnNames = {
              "Nombre Cliente", "Tipo Equipo", "Descripción", 
              "Descuento %", "Total con Descuento","Fecha Venta"
          };

          if (ventas.isEmpty()) {
            Object[][] data = {{"No hay ventas registradas", "", "", "", "", ""}}; // ✅ 6 campos
            DefaultTableModel model = new DefaultTableModel(data, columnNames) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            tablaReporteVenta.setModel(model);
          } else {
              Object[][] data = new Object[ventas.size()][6];

              for (int i = 0; i < ventas.size(); i++) {
                  Object[] venta = ventas.get(i);
                  data[i][0] = venta[0]; // Nombre Cliente
                  data[i][1] = venta[1]; // Tipo Equipo
                  data[i][2] = venta[2]; // Descripción
                  data[i][3] = String.format("%.0f%%", (double) venta[4]); // Descuento %
                  data[i][4] = String.format("$%,.0f", venta[5]); // Total con Descuento
                  data[i][5] = formatearFecha((String) venta[6]); // Fecha Venta (formateada)
              }

              DefaultTableModel model = new DefaultTableModel(data, columnNames) {
                  @Override
                  public boolean isCellEditable(int row, int column) {
                      return false;
                  }
              };

              tablaReporteVenta.setModel(model);
              configurarTablaReportes();
          }
      } catch (Exception e) {
          JOptionPane.showMessageDialog(this, "❌ Error al cargar datos: " + e.getMessage(), 
              "Error", JOptionPane.ERROR_MESSAGE);
      }
  }
    
    

    private void aplicarFiltros() {
        String rut = txtRUT.getText().trim();
        String tipoEquipo = (String) cmbEquipos.getSelectedItem();
        
        if (rut.isEmpty() && "Todos".equals(tipoEquipo)) {
            JOptionPane.showMessageDialog(this, "ℹ️ Seleccione al menos un filtro");
            return;
        }
        
        if (rut.isEmpty()) {
            rut = null;
        }
        
        if ("Todos".equals(tipoEquipo)) {
            tipoEquipo = null;
        }
        
        cargarDatosReporte(rut, tipoEquipo);
        
        String mensaje = "Filtros aplicados: ";
        if (rut != null) {
            mensaje += "RUT: " + rut + " ";
        }
        if (tipoEquipo != null) {
            mensaje += "Tipo: " + tipoEquipo;
        }
        
        JOptionPane.showMessageDialog(this, "✅ " + mensaje);
    }

    private void limpiarFiltros() {
        txtRUT.setText("");
        cmbEquipos.setSelectedIndex(0);
        cargarDatosReporte(null, null);
        JOptionPane.showMessageDialog(this, "✅ Filtros limpiados - Mostrando todos los datos");
    }

    private void configurarTablaReportes() {
        try {
        if (tablaReporteVenta.getColumnModel().getColumnCount() >= 6) { // ✅ 6 columnas
            tablaReporteVenta.getColumnModel().getColumn(0).setPreferredWidth(150); // Nombre Cliente
            tablaReporteVenta.getColumnModel().getColumn(1).setPreferredWidth(80);  // Tipo Equipo
            tablaReporteVenta.getColumnModel().getColumn(2).setPreferredWidth(200); // Descripción
            tablaReporteVenta.getColumnModel().getColumn(3).setPreferredWidth(80);  // Descuento %
            tablaReporteVenta.getColumnModel().getColumn(4).setPreferredWidth(120); // Total con Descuento
            tablaReporteVenta.getColumnModel().getColumn(5).setPreferredWidth(100); // Fecha Venta
        }
        
        tablaReporteVenta.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tablaReporteVenta.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        
    } catch (Exception e) {
        System.out.println("⚠️ Error al configurar tabla de reportes: " + e.getMessage());
    }
}

    // ✅ MÉTODO PARA FORMATEAR FECHA
    private String formatearFecha(String fechaSQL) {
        if (fechaSQL == null || fechaSQL.length() < 10) return fechaSQL;
        try {
            // Convertir de "YYYY-MM-DD HH:MM:SS" a "DD/MM/YYYY"
            return fechaSQL.substring(8, 10) + "/" + fechaSQL.substring(5, 7) + "/" + fechaSQL.substring(0, 4);
        } catch (Exception e) {
            return fechaSQL;
        }
}

}
