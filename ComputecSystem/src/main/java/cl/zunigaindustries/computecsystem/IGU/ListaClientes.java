
package cl.zunigaindustries.computecsystem.IGU;

import cl.zunigaindustries.computecsystem.logica.Cliente;
import cl.zunigaindustries.computecsystem.persistencia.ClienteDAO;
import java.awt.Image;
import java.net.URL;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;


public class ListaClientes extends javax.swing.JFrame {

    private Cliente clienteSeleccionado; // Variable para almacenar el cliente seleccionado
    
    public ListaClientes() {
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
        
        //--- AQUÍ CARGO LOS CLIENTES AL INICIAR LA VENTANA
        cargarClientesEnTabla();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        btnActualizarCliente = new javax.swing.JButton();
        btnVolverAlMenu = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        ListadoDeClientes = new javax.swing.JTable();
        btnEliminarCliente = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        jPanel2.setBackground(new java.awt.Color(23, 24, 28));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("LISTADO DE CLIENTES");

        jLabel1.setText("Logo de Computec");

        btnActualizarCliente.setText("ACTUALIZAR CLIENTE");
        btnActualizarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarClienteActionPerformed(evt);
            }
        });

        btnVolverAlMenu.setText("VOLVER AL MENÚ PRINCIPAL");
        btnVolverAlMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverAlMenuActionPerformed(evt);
            }
        });

        ListadoDeClientes.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(ListadoDeClientes);

        btnEliminarCliente.setText("ELIMINAR CLIENTE");
        btnEliminarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarClienteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSeparator1))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(278, 278, 278)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(209, 209, 209)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 764, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 12, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(btnActualizarCliente)
                .addGap(47, 47, 47)
                .addComponent(btnEliminarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnVolverAlMenu)
                .addGap(79, 79, 79))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnActualizarCliente)
                    .addComponent(btnVolverAlMenu)
                    .addComponent(btnEliminarCliente))
                .addGap(13, 13, 13))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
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
        //cerrar esta ventana
        this.dispose();
    }//GEN-LAST:event_btnVolverAlMenuActionPerformed

    private void btnActualizarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarClienteActionPerformed
        clienteSeleccionado = obtenerClienteSeleccionado();
    
        if (clienteSeleccionado != null) {
        // Abrir ventana de actualización
        ActualizarCliente ventanaActualizar = new ActualizarCliente(clienteSeleccionado);
        ventanaActualizar.setVisible(true);
        ventanaActualizar.setLocationRelativeTo(null);
        
        //cerrar esta ventana
        this.dispose();
        }
    }//GEN-LAST:event_btnActualizarClienteActionPerformed

    private void btnEliminarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarClienteActionPerformed
         eliminarCliente();
    }//GEN-LAST:event_btnEliminarClienteActionPerformed

    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable ListadoDeClientes;
    private javax.swing.JButton btnActualizarCliente;
    private javax.swing.JButton btnEliminarCliente;
    private javax.swing.JButton btnVolverAlMenu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    // End of variables declaration//GEN-END:variables

    //AQUÍ CREO EL MÉTODO PARA CARGAR LOS CLIENTES EN LA TABLA
    private void cargarClientesEnTabla() {
        ClienteDAO clienteDAO = new ClienteDAO();
        List<Cliente> clientes = clienteDAO.obtenerTodosLosClientes();
        
        // Definir los nombres de las columnas
        String[] columnNames = {
            "ID",//Lo vamos a dejar oculto
            "Nombre Completo", 
            "RUT", 
            "Dirección", 
            "Comuna", 
            "Correo Electrónico", 
            "Teléfono", 
            "Fecha y Hora de Registro"
        };
        
            if (clientes.isEmpty()) {
            // Mostrar mensaje cuando no hay clientes
            Object[][] data = {{"No hay clientes registrados", "", "", "", "", "", ""}};
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(data, columnNames) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            ListadoDeClientes.setModel(model);
        } else {
        
                // Crear matriz de datos va a tener 8 columnas (ID OCULTO)
        Object[][] data = new Object[clientes.size()][8];
        
        for (int i = 0; i < clientes.size(); i++) {
            Cliente cliente = clientes.get(i);
            data[i][0] = cliente.getId_cliente(); // ID
            data[i][1] = cliente.getNombre_completo();
            data[i][2] = cliente.getRut();
            data[i][3] = cliente.getDireccion();
            data[i][4] = cliente.getComuna();
            data[i][5] = cliente.getEmail();
            data[i][6] = cliente.getTelefono();
            data[i][7] = cliente.getFecha();
        }
        
                // Crear el modelo de tabla
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Hacer que todas las celdas sean no editables
                return false;
            }
        };
        
        // Establecer el modelo en la tabla
        ListadoDeClientes.setModel(model);
        
        // ✅ OCULTAR COLUMNA ID SOLO SI EXISTE
        try {
            if (ListadoDeClientes.getColumnModel().getColumnCount() > 0) {
                ListadoDeClientes.removeColumn(ListadoDeClientes.getColumnModel().getColumn(0));
            }
        } catch (Exception e) {
            System.out.println("⚠️ No se pudo ocultar la columna ID: " + e.getMessage());
        }
        
        configurarTabla();
        }
        
    }

    // ✅ MÉTODO PARA CONFIGURAR LA APARIENCIA DE LA TABLA
    private void configurarTabla() {
        
        // Ajustar el ancho de las columnas
        ListadoDeClientes.getColumnModel().getColumn(0).setPreferredWidth(150); // Nombre
        ListadoDeClientes.getColumnModel().getColumn(1).setPreferredWidth(100); // RUT
        ListadoDeClientes.getColumnModel().getColumn(2).setPreferredWidth(150); // Dirección
        ListadoDeClientes.getColumnModel().getColumn(3).setPreferredWidth(100); // Comuna
        ListadoDeClientes.getColumnModel().getColumn(4).setPreferredWidth(150); // Email
        ListadoDeClientes.getColumnModel().getColumn(5).setPreferredWidth(100); // Teléfono
        ListadoDeClientes.getColumnModel().getColumn(6).setPreferredWidth(150); // Fecha
        
        // Hacer que la tabla sea scrollable
        ListadoDeClientes.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        
        // Permitir selección de una sola fila
        ListadoDeClientes.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    }
    
    // ✅ MÉTODO PARA ACTUALIZAR LA TABLA (llamado desde el botón)
    private void actualizarListaClientes() {
        cargarClientesEnTabla();
        javax.swing.JOptionPane.showMessageDialog(this, "✅ Lista de clientes actualizada");
    }
    // ✅ MÉTODO PARA OBTENER CLIENTE SELECCIONADO
    private Cliente obtenerClienteSeleccionado() {
        int filaSeleccionada = ListadoDeClientes.getSelectedRow();

        if (filaSeleccionada == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "❌ Por favor, seleccione un cliente de la lista");
            return null;
        }

        // Obtener el ID del cliente seleccionado (columna 0 oculta)
        int idCliente = (int) ListadoDeClientes.getModel().getValueAt(filaSeleccionada, 0);

        ClienteDAO clienteDAO = new ClienteDAO();
        return clienteDAO.obtenerClientePorId(idCliente);
    }

    private void eliminarCliente() {
      int filaSeleccionada = ListadoDeClientes.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "❌ Por favor, seleccione un cliente de la lista");
            return;
        }
        
        try {
            // Obtener datos del cliente seleccionado
            int idCliente = (int) ListadoDeClientes.getModel().getValueAt(filaSeleccionada, 0);
            String nombreCliente = (String) ListadoDeClientes.getModel().getValueAt(filaSeleccionada, 1);
            String rutCliente = (String) ListadoDeClientes.getModel().getValueAt(filaSeleccionada, 2);
            
            // Confirmar eliminación
            int confirmacion = JOptionPane.showConfirmDialog(
                this, 
                "¿Está seguro de que desea eliminar al cliente:\n" + 
                nombreCliente + " (RUT: " + rutCliente + ")?\n\n" +
                "⚠️ Esta acción no se puede deshacer.", 
                "Confirmar Eliminación", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                // Eliminar de la base de datos
                ClienteDAO clienteDAO = new ClienteDAO();
                boolean eliminado = clienteDAO.eliminarCliente(idCliente);
                
                if (eliminado) {
                    JOptionPane.showMessageDialog(this, "✅ Cliente eliminado correctamente");
                    cargarClientesEnTabla(); // Actualizar la tabla
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Error al eliminar el cliente");
                }
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Error al eliminar el cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // ✅ MÉTODO PARA REFRESCAR LA TABLA (puede ser útil para futuras implementaciones)
    public void refrescarTabla() {
        cargarClientesEnTabla();
        System.out.println("🔄 Lista de clientes actualizada");
    }
}
    

