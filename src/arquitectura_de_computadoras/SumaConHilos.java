package arquitectura_de_computadoras;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
/**
 * @author Denis Peralta
 */
public class SumaConHilos extends javax.swing.JFrame {
    private final JTextArea resultadoArea;
    private int[] arreglo;
    private final Random random = new Random();
    private final JComboBox<String> cantidadHilosCombo;

    public SumaConHilos() {
        setTitle("Suma Paralela con Hilos");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        resultadoArea = new JTextArea();
        resultadoArea.setEditable(false);

        JScrollPane scroll = new JScrollPane(resultadoArea);

        JButton botonGenerar = new JButton("Generar arreglo aleatorio");
        botonGenerar.addActionListener(this::generarArregloAleatorio);

        JButton botonSumar = new JButton("Sumar arreglo con hilos");
        botonSumar.addActionListener(this::sumarArreglo);

        cantidadHilosCombo = new JComboBox<>(new String[]{"2", "4", "8"});

        JPanel panelBotones = new JPanel();
        panelBotones.add(new JLabel("Hilos:"));
        panelBotones.add(cantidadHilosCombo);
        panelBotones.add(botonGenerar);
        panelBotones.add(botonSumar);

        add(panelBotones, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    private void generarArregloAleatorio(ActionEvent e) {
        int[] tamaños = {100_000, 1_000_000, 10_000_000};
        int tamaño = tamaños[random.nextInt(tamaños.length)];
        arreglo = new int[tamaño];

        for (int i = 0; i < tamaño; i++) {
            arreglo[i] = random.nextInt(100); // valores de 0 a 99
        }

        resultadoArea.setText("Arreglo generado con " + tamaño + " elementos.\n");
    }

    private void sumarArreglo(ActionEvent e) {
        if (arreglo == null) {
            JOptionPane.showMessageDialog(this, "Primero genera el arreglo.");
            return;
        }

        int numHilos = Integer.parseInt((String) cantidadHilosCombo.getSelectedItem());
        int tamanoArreglo = arreglo.length;
        long[] sumaParcial = new long[numHilos];
        Thread[] hilos = new Thread[numHilos];

        for (int i = 0; i < numHilos; i++) {
            final int indice = i;
            hilos[i] = new Thread(() -> {
                int inicio = indice * (tamanoArreglo / numHilos);
                int fin = (indice == numHilos - 1) ? tamanoArreglo : (indice + 1) * (tamanoArreglo / numHilos);
                long sumaLocal = 0;
                for (int j = inicio; j < fin; j++) {
                    sumaLocal += arreglo[j];
                }
                sumaParcial[indice] = sumaLocal;

                long sumaLocalFinal = sumaLocal;
                SwingUtilities.invokeLater(() -> {
                    resultadoArea.append("Hilo " + indice + " suma parcial: " + sumaLocalFinal + "\n");
                });
            });
            hilos[i].start();
        }

        // Esperar a que todos los hilos terminen y sumar resultados
        new Thread(() -> {
            try {
                for (Thread hilo : hilos) {
                    hilo.join();
                }

                long sumaFinal = 0;
                for (long s : sumaParcial) {
                    sumaFinal += s;
                }

                long sumaTotalFinal = sumaFinal;
                SwingUtilities.invokeLater(() -> {
                    resultadoArea.append("\nSuma total del arreglo: " + sumaTotalFinal + "\n");
                });
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }).start();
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
            java.util.logging.Logger.getLogger(SumaConHilos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SumaConHilos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SumaConHilos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SumaConHilos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        SwingUtilities.invokeLater(() -> {
            new SumaConHilos().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
