
package cl.zunigaindustries.computecsystem.IGU;

import cl.zunigaindustries.computecsystem.logica.Equipo;
import cl.zunigaindustries.computecsystem.persistencia.EquipoDAO;
import java.awt.Image;
import java.net.URL;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class ListaDeEquipos extends javax.swing.JFrame {

    
    public ListaDeEquipos() {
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
        
        // ✅ CARGAR EQUIPOS AL INICIAR
        cargarEquiposEnTabla();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaEquipos = new javax.swing.JTable();
        btnVolverAlMenu = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(23, 23, 28));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("LISTADO DE EQUIPOS");

        jLabel1.setText("Logo de Computec");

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

        btnVolverAlMenu.setText("VOLVER AL MENÚ");
        btnVolverAlMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverAlMenuActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 671, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(237, 237, 237)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(267, 267, 267)
                                .addComponent(btnVolverAlMenu)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(186, 186, 186)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(186, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(65, 65, 65)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 97, Short.MAX_VALUE)
                .addComponent(btnVolverAlMenu)
                .addGap(86, 86, 86))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(191, 191, 191)
                    .addComponent(jLabel2)
                    .addContainerGap(523, Short.MAX_VALUE)))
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

    private void btnVolverAlMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverAlMenuActionPerformed
            MainMenu pantalla = new MainMenu();
            pantalla.setVisible(true);
            pantalla.setLocationRelativeTo(null);
            this.dispose();        
    }//GEN-LAST:event_btnVolverAlMenuActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnVolverAlMenu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaEquipos;
    // End of variables declaration//GEN-END:variables

    private void cargarEquiposEnTabla() {
        // ✅ MÉTODO PARA CARGAR EQUIPOS EN LA TABLA
        EquipoDAO equipoDAO = new EquipoDAO();
        List<Equipo> equipos = equipoDAO.obtenerTodosLosEquiposConDetalles();
        
        // Definir nombres de columnas
        String[] columnNames = {
            "ID",
            "Tipo", 
            "Descripción", 
            "CPU", 
            "Disco Duro", 
            "RAM (GB)", 
            "Precio", 
            "Stock",
            "Fecha Registro",
            "Detalles Específicos"
        };
        
        if (equipos.isEmpty()) {
            // Mostrar mensaje cuando no hay equipos
            Object[][] data = {{"", "No hay equipos registrados", "", "", "", "", "", "", "", ""}};
            DefaultTableModel model = new DefaultTableModel(data, columnNames) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            tablaEquipos.setModel(model);
        } else {
            // Crear matriz de datos
            Object[][] data = new Object[equipos.size()][10];
            
            for (int i = 0; i < equipos.size(); i++) {
                Equipo equipo = equipos.get(i);
                data[i][0] = equipo.getId_equipo();
                data[i][1] = equipo.getTipo_equipo();
                data[i][2] = equipo.getDescripcion_modelo();
                data[i][3] = equipo.getCpu();
                data[i][4] = equipo.getDisco_duro();
                data[i][5] = equipo.getRam_gb();
                data[i][6] = String.format("$%,.0f", equipo.getPrecio()); // Formato de precio
                data[i][7] = equipo.getStock();
                data[i][8] = equipo.getFecha_registro();
                
                // ✅ DETALLES ESPECÍFICOS SEGÚN EL TIPO
                String detalles = "";
                if (equipo.getTipo_equipo().equals("DESKTOP")) {
                    detalles = "Fuente: " + equipo.getPotencia_fuente() + 
                              " | Factor: " + (equipo.getFactor_forma() != null ? equipo.getFactor_forma() : "OTHER");
                } else if (equipo.getTipo_equipo().equals("LAPTOP")) {
                    detalles = "Pantalla: " + equipo.getTamano_pantalla() + "\" | " +
                              "Touch: " + (equipo.isEs_touch() ? "Sí" : "No") + " | " +
                              "Puertos USB: " + equipo.getCantidad_puertos_usb();
                }
                data[i][9] = detalles;
            }
            
            DefaultTableModel model = new DefaultTableModel(data, columnNames) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            
            tablaEquipos.setModel(model);
            configurarTabla();
        }
    }
    
    // ✅ MÉTODO PARA CONFIGURAR LA APARIENCIA DE LA TABLA
    private void configurarTabla() {
        try {
            // Ajustar el ancho de las columnas
            if (tablaEquipos.getColumnModel().getColumnCount() >= 10) {
                tablaEquipos.getColumnModel().getColumn(0).setPreferredWidth(40);  // ID
                tablaEquipos.getColumnModel().getColumn(1).setPreferredWidth(80);  // Tipo
                tablaEquipos.getColumnModel().getColumn(2).setPreferredWidth(150); // Descripción
                tablaEquipos.getColumnModel().getColumn(3).setPreferredWidth(120); // CPU
                tablaEquipos.getColumnModel().getColumn(4).setPreferredWidth(80);  // Disco
                tablaEquipos.getColumnModel().getColumn(5).setPreferredWidth(60);  // RAM
                tablaEquipos.getColumnModel().getColumn(6).setPreferredWidth(80);  // Precio
                tablaEquipos.getColumnModel().getColumn(7).setPreferredWidth(50);  // Stock
                tablaEquipos.getColumnModel().getColumn(8).setPreferredWidth(120); // Fecha
                tablaEquipos.getColumnModel().getColumn(9).setPreferredWidth(200); // Detalles
            }
            
            // Configuraciones generales
            tablaEquipos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
            tablaEquipos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
            
        } catch (Exception e) {
            System.out.println("⚠️ Error al configurar tabla: " + e.getMessage());
        }
    }
    
}
