import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
/**
 * @author Denis Peralta
 */
public class PiConHilosGUI extends javax.swing.JFrame {
    private JPanel panel;
    private JTextField txtPuntos;
    private JComboBox<Integer> comboHilos;
    private JButton btnCalcular;
    private JLabel lblResultado;
    private JLabel lblTiempo;
    private JProgressBar progressBar;
    private JPanel panelGrafico;
    /**
     * Creates new form PiConHilosGUI
     */
    public PiConHilosGUI() {
        setTitle("Cálculo de PI con Hilos");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        txtPuntos = new JTextField(10);
        panel.add(new JLabel("Ingrese el número total de puntos:"));
        panel.add(txtPuntos);
        
        comboHilos = new JComboBox<>(new Integer[]{2, 4, 8, 16});
        panel.add(new JLabel("Seleccione el número de hilos:"));
        panel.add(comboHilos);
        
        btnCalcular = new JButton("Calcular PI");
        panel.add(btnCalcular);
        
        lblResultado = new JLabel("Resultado PI: ");
        panel.add(lblResultado);
        
        lblTiempo = new JLabel("Tiempo: ");
        panel.add(lblTiempo);
        
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        panel.add(progressBar);
        
        panelGrafico = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Dibuja el gráfico de puntos dentro y fuera del círculo
            }
        };
        panelGrafico.setPreferredSize(new Dimension(200, 200));
        panel.add(panelGrafico);
        
        add(panel);
        
        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularPI();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(PiConHilosGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PiConHilosGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PiConHilosGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PiConHilosGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PiConHilosGUI().setVisible(true);
            }
        });
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PiConHilosGUI().setVisible(true);
            }
        });
    }

    private void calcularPI() {
        int numPuntos = Integer.parseInt(txtPuntos.getText());
        int numHilos = (Integer) comboHilos.getSelectedItem();
        
        // Guardar el tiempo de ejecución
        long inicio = System.currentTimeMillis();
        
        // Crear los hilos
        Thread[] hilos = new Thread[numHilos];
        final int puntosPorHilo = numPuntos / numHilos;
        
        final int[] puntosDentro = new int[1];
        final int[] puntosFuera = new int[1];

        for (int i = 0; i < numHilos; i++) {
            final int hiloIndex = i;
            hilos[i] = new Thread(new Runnable() {
                @Override
                public void run() {
                    Random rand = new Random();
                    int puntosHiloDentro = 0;
                    int puntosHiloFuera = 0;

                    // Calculando puntos dentro y fuera del círculo
                    for (int j = hiloIndex * puntosPorHilo; j < (hiloIndex + 1) * puntosPorHilo; j++) {
                        double x = rand.nextDouble() * 2 - 1;  // Generar x entre -1 y 1
                        double y = rand.nextDouble() * 2 - 1;  // Generar y entre -1 y 1

                        if (x * x + y * y <= 1) {  // Punto dentro del círculo
                            puntosHiloDentro++;
                        } else {  // Punto fuera del círculo
                            puntosHiloFuera++;
                        }

                        // Calcular progreso cada 100 puntos
                        if (j % 100 == 0) {
                            final int progreso = (int) (((j + 1) * 100) / numPuntos);
                            SwingUtilities.invokeLater(new Runnable() {
                                @Override
                                public void run() {
                                    progressBar.setValue(progreso);
                                }
                            });
                        }
                    }

                    // Actualizar el número total de puntos dentro y fuera del círculo
                    puntosDentro[0] += puntosHiloDentro;
                    puntosFuera[0] += puntosHiloFuera;

                    // Redibujar el gráfico
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            panelGrafico.repaint();
                        }
                    });
                }
            });
            hilos[i].start();
        }

        // Esperar a que todos los hilos terminen
        for (int i = 0; i < numHilos; i++) {
            try {
                hilos[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Calcular el valor de PI
        double pi = 4.0 * puntosDentro[0] / numPuntos;
        long fin = System.currentTimeMillis();
        
        // Mostrar resultados
        lblResultado.setText("Resultado PI: " + pi);
        lblTiempo.setText("Tiempo: " + (fin - inicio) + " ms");
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
