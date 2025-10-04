
package informe_3;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Stack;
import javax.swing.Timer;

public class Robot extends javax.swing.JFrame {
    Stack<String> pilaTipos = new Stack<>();
    Stack<Integer> pilaTiempos = new Stack<>();
    final int TiempoSensores = 5;
    final int TiempoComunicaciones = 7;

    // estado actual
    int tiempoTotal = 0;
    int tiempoRestante = 0;
    int tiempoInicial = 0;
    String tareaActual = "";

    Timer reloj;

    public Robot() {
        initComponents();
        jProgressBar1.setString("Libre");
        jProgressBar1.setStringPainted(true);
        reloj = new Timer(1000, (ActionEvent e) -> {
            metodo();
        });
    }

    void agregarTarea(String tipo, int duracion) {
        boolean estabaVacia = pilaTipos.isEmpty();
    pilaTipos.push(tipo);
    pilaTiempos.push(duracion);
    jTextArea1.append("Se apila tarea " + tipo + "\n");
    
    if (estabaVacia && tareaActual.equals("") && !reloj.isRunning()) {
        tareaActual = pilaTipos.pop();
        tiempoRestante = pilaTiempos.pop();
        tiempoInicial = tiempoRestante;
        jProgressBar1.setMaximum(tiempoInicial);
        jProgressBar1.setValue(0);
        jProgressBar1.setString(tareaActual + " (" + tiempoRestante + "s)");
        jTextArea1.append("Se toma de la pila inmediatamente: " + tareaActual + "\n");
        reloj.start();
        jTextArea1.append("Iniciando ejecución automática...\n");
    }
    
}
    void metodo() {
        tiempoTotal++;

        if (tiempoRestante > 0) {
            tiempoRestante--;
            jProgressBar1.setValue(tiempoInicial - tiempoRestante);
            jProgressBar1.setString(tareaActual + " (" + tiempoRestante + "s)");
            if (tiempoRestante == 0) {
                jTextArea1.append("Tarea " + tareaActual + " terminada\n");
                tareaActual = "";
            }
        } else {
            if (!pilaTipos.isEmpty()) {
                tareaActual = pilaTipos.pop();
                tiempoRestante = pilaTiempos.pop();
                tiempoInicial = tiempoRestante;
                jProgressBar1.setMaximum(tiempoInicial);
                jProgressBar1.setValue(0);
                jProgressBar1.setString(tareaActual + " (" + tiempoRestante + "s)");
                jTextArea1.append("Se toma de la pila: " + tareaActual + "\n");
            } else {
                jProgressBar1.setString("Libre");
                reloj.stop();
                jTextArea1.append("Procesador libre en t=" + tiempoTotal + "\n");
            }
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jProgressBar1 = new javax.swing.JProgressBar();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton1.setBackground(new java.awt.Color(0, 255, 0));
        jButton1.setText("Iniciar/Pausar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Sensores");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Comunicaciones");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jTextArea1.setText("Simulador iniciado.\n");
        jScrollPane1.setViewportView(jTextArea1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jProgressBar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton3)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton3))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jProgressBar1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
                                       
    if (reloj.isRunning()) {
        reloj.stop();
        jTextArea1.append("Pausado en t=" + tiempoTotal + "\n");
    } else {
        if (tareaActual.equals("") && !pilaTipos.isEmpty()) {
            tareaActual = pilaTipos.pop();
            tiempoRestante = pilaTiempos.pop();
            tiempoInicial = tiempoRestante;
            jProgressBar1.setMaximum(tiempoInicial);
            jProgressBar1.setValue(0);
            jProgressBar1.setString(tareaActual + " (" + tiempoRestante + "s)");
            jTextArea1.append("Se toma de la pila: " + tareaActual + "\n");
        }
        reloj.start();
        jTextArea1.append("Iniciando...\n");
    }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed

        agregarTarea("Sensores", TiempoSensores);
       
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        agregarTarea("Comunicaciones", TiempoComunicaciones);
    }//GEN-LAST:event_jButton3ActionPerformed

   
    public static void main(String args[]) {
     
        java.awt.EventQueue.invokeLater(() -> new Robot().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JProgressBar jProgressBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
