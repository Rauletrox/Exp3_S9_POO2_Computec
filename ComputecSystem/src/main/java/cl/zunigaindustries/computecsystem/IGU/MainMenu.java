
package cl.zunigaindustries.computecsystem.IGU;

import cl.zunigaindustries.computecsystem.persistencia.ReporteDAO;
import java.awt.Image;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;


public class MainMenu extends javax.swing.JFrame {

   
    public MainMenu() {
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
        
        btnReporteTXT.addActionListener(e -> generarReporteTXT());
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        menuBar1 = new java.awt.MenuBar();
        menu1 = new java.awt.Menu();
        menu2 = new java.awt.Menu();
        menuBar2 = new java.awt.MenuBar();
        menu3 = new java.awt.Menu();
        menu4 = new java.awt.Menu();
        jButton5 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnRegistrarCliente = new javax.swing.JButton();
        btnRegistroDeEquipos = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        btnReporte = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel2 = new javax.swing.JLabel();
        btnTestConexion = new javax.swing.JButton();
        btnListaDeClientes = new javax.swing.JButton();
        btnListaEquipos = new javax.swing.JButton();
        btnReporteTXT = new javax.swing.JButton();
        btnReportes = new javax.swing.JButton();

        menu1.setLabel("File");
        menuBar1.add(menu1);

        menu2.setLabel("Edit");
        menuBar1.add(menu2);

        menu3.setLabel("File");
        menuBar2.add(menu3);

        menu4.setLabel("Edit");
        menuBar2.add(menu4);

        jButton5.setText("jButton5");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(23, 24, 28));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Logo de Computec");

        btnRegistrarCliente.setText("Registrar Cliente");
        btnRegistrarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarClienteActionPerformed(evt);
            }
        });

        btnRegistroDeEquipos.setText("Registrar Equipos");
        btnRegistroDeEquipos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistroDeEquiposActionPerformed(evt);
            }
        });

        jButton3.setText("Registrar Venta");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        btnReporte.setIcon(new javax.swing.ImageIcon(getClass().getResource("/trabajo-en-progreso.png"))); // NOI18N
        btnReporte.setText("Descargar Reporte CSV");
        btnReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReporteActionPerformed(evt);
            }
        });

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("SISTEMA PARA EL CONTROL DE VENTAS");

        btnTestConexion.setText("Test de Conexión");
        btnTestConexion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTestConexionActionPerformed(evt);
            }
        });

        btnListaDeClientes.setText("Lista de Clientes");
        btnListaDeClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListaDeClientesActionPerformed(evt);
            }
        });

        btnListaEquipos.setText("Lista de Equipos");
        btnListaEquipos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListaEquiposActionPerformed(evt);
            }
        });

        btnReporteTXT.setIcon(new javax.swing.ImageIcon(getClass().getResource("/trabajo-en-progreso.png"))); // NOI18N
        btnReporteTXT.setText("Descargar Reporte TXT");
        btnReporteTXT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReporteTXTActionPerformed(evt);
            }
        });

        btnReportes.setText("Reporte Ventas");
        btnReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSeparator1)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 559, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(234, 234, 234)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnTestConexion)
                .addGap(30, 30, 30))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnRegistrarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnListaDeClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnRegistroDeEquipos)
                        .addGap(18, 18, 18)
                        .addComponent(btnListaEquipos)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnReportes)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnReporte)
                        .addGap(18, 18, 18)
                        .addComponent(btnReporteTXT)
                        .addGap(24, 24, 24))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTestConexion))
                .addGap(18, 18, 18)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(49, 49, 49)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrarCliente)
                    .addComponent(btnRegistroDeEquipos)
                    .addComponent(btnListaDeClientes)
                    .addComponent(btnListaEquipos))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReporteTXT, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReportes, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(87, 87, 87))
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

    private void btnTestConexionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTestConexionActionPerformed
        /* Aquí Llamamos a la instancia única del Singleton */
        var db = cl.zunigaindustries.computecsystem.persistencia.DatabaseConnection.getInstance();

        if (db.getConnection() != null) {
            JOptionPane.showMessageDialog(this, "✅ Conexión exitosa a la base de datos.");
        } else {
            JOptionPane.showMessageDialog(this, "❌ Error: no se pudo conectar a la base de datos.");
        }
    }//GEN-LAST:event_btnTestConexionActionPerformed

    private void btnRegistrarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarClienteActionPerformed
        RegistroDeClientes pantalla = new RegistroDeClientes();
        pantalla.setVisible(true);
        pantalla.setLocationRelativeTo(null);
        
    }//GEN-LAST:event_btnRegistrarClienteActionPerformed

    private void btnListaDeClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListaDeClientesActionPerformed
        ListaClientes pantalla = new ListaClientes();
        pantalla.setVisible(true);
        pantalla.setLocationRelativeTo(null);
    }//GEN-LAST:event_btnListaDeClientesActionPerformed

    private void btnRegistroDeEquiposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistroDeEquiposActionPerformed
        RegistroDeEquipos pantalla = new RegistroDeEquipos();
        pantalla.setVisible(true);
        pantalla.setLocationRelativeTo(null);
    }//GEN-LAST:event_btnRegistroDeEquiposActionPerformed

    private void btnReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReporteActionPerformed
        generarReporteCSV();
    }//GEN-LAST:event_btnReporteActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        RegistroDeVentas pantalla = new RegistroDeVentas();
        pantalla.setVisible(true);
        pantalla.setLocationRelativeTo(null);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void btnListaEquiposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListaEquiposActionPerformed
        ListaDeEquipos pantalla = new ListaDeEquipos();
        pantalla.setVisible(true);
        pantalla.setLocationRelativeTo(null);
    }//GEN-LAST:event_btnListaEquiposActionPerformed

    private void btnReporteTXTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReporteTXTActionPerformed
        generarReporteTXT();
    }//GEN-LAST:event_btnReporteTXTActionPerformed

    private void btnReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportesActionPerformed
        Reportes pantalla = new Reportes();
        pantalla.setVisible(true);
        pantalla.setLocationRelativeTo(null);
    }//GEN-LAST:event_btnReportesActionPerformed




    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnListaDeClientes;
    private javax.swing.JButton btnListaEquipos;
    private javax.swing.JButton btnRegistrarCliente;
    private javax.swing.JButton btnRegistroDeEquipos;
    private javax.swing.JButton btnReporte;
    private javax.swing.JButton btnReporteTXT;
    private javax.swing.JButton btnReportes;
    private javax.swing.JButton btnTestConexion;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private java.awt.Menu menu1;
    private java.awt.Menu menu2;
    private java.awt.Menu menu3;
    private java.awt.Menu menu4;
    private java.awt.MenuBar menuBar1;
    private java.awt.MenuBar menuBar2;
    // End of variables declaration//GEN-END:variables

    // ✅ MÉTODO PARA GENERAR REPORTE CSV
    private void generarReporteCSV() {
        try {
            // Obtener datos del reporte
            ReporteDAO reporteDAO = new ReporteDAO();
            List<Object[]> ventas = reporteDAO.obtenerDatosVentas();
            double totalGeneral = reporteDAO.obtenerTotalGeneral();

            if (ventas.isEmpty()) {
                JOptionPane.showMessageDialog(this, "ℹ️ No hay ventas registradas para generar el reporte");
                return;
            }

            // Crear diálogo para guardar archivo
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Guardar Reporte de Ventas");

            // Sugerir nombre con fecha
            String fechaActual = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            String nombreArchivo = "Reporte_Ventas_Computec_" + fechaActual + ".csv";
            fileChooser.setSelectedFile(new java.io.File(nombreArchivo));

            // Filtro para archivos CSV
            FileNameExtensionFilter filter = new FileNameExtensionFilter("Archivos CSV (*.csv)", "csv");
            fileChooser.setFileFilter(filter);

            int userSelection = fileChooser.showSaveDialog(this);

            if (userSelection == JFileChooser.APPROVE_OPTION) {
                java.io.File archivo = fileChooser.getSelectedFile();

                // Asegurar extensión .csv
                if (!archivo.getName().toLowerCase().endsWith(".csv")) {
                    archivo = new java.io.File(archivo.getAbsolutePath() + ".csv");
                }

                // Generar archivo CSV
                try (PrintWriter writer = new PrintWriter(new FileWriter(archivo))) {
                    // ✅ ENCABEZADOS
                    writer.println("REPORTE DE VENTAS - COMPUTEC SYSTEM");
                    writer.println("Fecha de generación: " + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date()));
                    writer.println(); // Línea en blanco

                    // ✅ ENCABEZADOS DE COLUMNAS CORREGIDOS
                    writer.println("Cliente,Equipo Comprado,Subtotal,Descuento Aplicado,Total Final,Fecha Venta");

                    // ✅ DATOS DE VENTAS CORREGIDOS
                    for (Object[] venta : ventas) {
                        String cliente = escapeCSV((String) venta[0]);
                        String equipo = escapeCSV((String) venta[1]);
                        String subtotal = String.format("$%,.0f", venta[2]);
                        double descuentoPercent = (double) venta[3];
                        String total = String.format("$%,.0f", venta[4]);
                        String fecha = formatearFecha((String) venta[5]);

                        String descuentoStr = descuentoPercent > 0 ? descuentoPercent + "%" : "0%";

                        writer.println(cliente + "," + equipo + "," + subtotal + "," + descuentoStr + "," + total + "," + fecha);
                    }

                    // ✅ TOTAL GENERAL CORREGIDO
                    writer.println(); // Línea en blanco
                    writer.println(",,,TOTAL GENERAL," + String.format("$%,.0f", totalGeneral));

                    // ✅ RESUMEN
                    writer.println();
                    writer.println("RESUMEN:");
                    writer.println("Total de ventas:," + ventas.size());
                    writer.println("Total general:," + String.format("$%,.0f", totalGeneral));
                    writer.println("Promedio por venta:," + String.format("$%,.0f", totalGeneral / ventas.size()));

                    JOptionPane.showMessageDialog(this, 
                        "✅ Reporte CSV generado exitosamente:\n" +
                        "Archivo: " + archivo.getName() + "\n" +
                        "Ubicación: " + archivo.getParent() + "\n" +
                        "Ventas registradas: " + ventas.size() + "\n" +
                        "Total general: " + String.format("$%,.0f", totalGeneral));

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, 
                        "❌ Error al guardar el archivo:\n" + e.getMessage());
                    e.printStackTrace();
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "❌ Error al generar el reporte:\n" + e.getMessage());
            e.printStackTrace();
        }
    }


    // ✅ MÉTODO PARA ESCAPAR TEXTO EN CSV (maneja comas y comillas)
    private String escapeCSV(String texto) {
    if (texto == null) return "";
    
    // Si el texto contiene comas, comillas o saltos de línea, encerrar en comillas
    if (texto.contains(",") || texto.contains("\"") || texto.contains("\n")) {
        // Escapar comillas internas duplicándolas
        texto = texto.replace("\"", "\"\"");
        return "\"" + texto + "\"";
    }
    
    return texto;
    }

    // ✅ MÉTODO PARA GENERAR REPORTE EN TEXTO (TXT)
    private void generarReporteTXT() {
            try {
            // Obtener datos del reporte
            ReporteDAO reporteDAO = new ReporteDAO();
            List<Object[]> ventas = reporteDAO.obtenerDatosVentas();
            double totalGeneral = reporteDAO.obtenerTotalGeneral();

            if (ventas.isEmpty()) {
                JOptionPane.showMessageDialog(this, "ℹ️ No hay ventas registradas para generar el reporte");
                return;
            }

            // Crear diálogo para guardar archivo
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Guardar Reporte de Ventas (TXT)");

            // Sugerir nombre con fecha
            String fechaActual = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            String nombreArchivo = "Reporte_Ventas_Computec_" + fechaActual + ".txt";
            fileChooser.setSelectedFile(new java.io.File(nombreArchivo));

            // Filtro para archivos TXT
            FileNameExtensionFilter filter = new FileNameExtensionFilter("Archivos de Texto (*.txt)", "txt");
            fileChooser.setFileFilter(filter);

            int userSelection = fileChooser.showSaveDialog(this);

            if (userSelection == JFileChooser.APPROVE_OPTION) {
                java.io.File archivo = fileChooser.getSelectedFile();

                // Asegurar extensión .txt
                if (!archivo.getName().toLowerCase().endsWith(".txt")) {
                    archivo = new java.io.File(archivo.getAbsolutePath() + ".txt");
                }

                // Generar archivo TXT
                try (PrintWriter writer = new PrintWriter(new FileWriter(archivo))) {
                    // ✅ ENCABEZADO PRINCIPAL
                    writer.println("=".repeat(80));
                    writer.println("                REPORTE DE VENTAS - COMPUTEC SYSTEM");
                    writer.println("=".repeat(80));
                    writer.println("Fecha de generación: " + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date()));
                    writer.println();

                    // ✅ ENCABEZADOS DE COLUMNAS CORREGIDOS
                    writer.println(String.format("%-25s %-20s %-12s %-10s %-12s %-15s", 
                        "CLIENTE", "EQUIPO", "SUBTOTAL", "DESCUENTO", "TOTAL", "FECHA"));
                    writer.println("-".repeat(100));

                    // ✅ DATOS DE VENTAS CORREGIDOS
                    for (Object[] venta : ventas) {
                        String cliente = truncarTexto((String) venta[0], 23);
                        String equipo = truncarTexto((String) venta[1], 18);
                        String subtotal = String.format("$%,.0f", venta[2]);
                        double descuentoPercent = (double) venta[3];
                        String total = String.format("$%,.0f", venta[4]);
                        String fecha = formatearFecha((String) venta[5]);

                        String descuentoStr = descuentoPercent > 0 ? descuentoPercent + "%" : "0%";

                        writer.println(String.format("%-25s %-20s %-12s %-10s %-12s %-15s", 
                            cliente, equipo, subtotal, descuentoStr, total, fecha));
                    }

                    // ✅ TOTAL GENERAL
                    writer.println();
                    writer.println("RESUMEN DE VENTAS:");
                    writer.println("─".repeat(40));
                    writer.println(String.format("%-20s: %d", "Total de ventas", ventas.size()));
                    writer.println(String.format("%-20s: $%,.0f", "Total general", totalGeneral));
                    writer.println(String.format("%-20s: $%,.0f", "Promedio por venta", totalGeneral / ventas.size()));

                    // ✅ PIE DE PÁGINA
                    writer.println();
                    writer.println("=".repeat(80));
                    writer.println("Fin del reporte - Computec System");
                    writer.println("=".repeat(80));

                    JOptionPane.showMessageDialog(this, 
                        "✅ Reporte TXT generado exitosamente:\n" +
                        "Archivo: " + archivo.getName() + "\n" +
                        "Ubicación: " + archivo.getParent() + "\n" +
                        "Ventas registradas: " + ventas.size() + "\n" +
                        "Total general: " + String.format("$%,.0f", totalGeneral));

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, 
                        "❌ Error al guardar el archivo:\n" + e.getMessage());
                    e.printStackTrace();
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "❌ Error al generar el reporte:\n" + e.getMessage());
            e.printStackTrace();
        }
    }

    // ✅ MÉTODO PARA TRUNCAR TEXTO SI ES MUY LARGO
    private String truncarTexto(String texto, int maxLength) {
    if (texto == null) return "";
    if (texto.length() <= maxLength) return texto;
    return texto.substring(0, maxLength - 3) + "...";
    }

    // ✅ MÉTODO PARA FORMATEAR FECHA (opcional)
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


