import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FrmJuego extends JFrame {

    private String[] encabezados = new String[] { "B", "I","N","G","O" };

    public FrmJuego() {

        setTitle("Bingos");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lbltotalTablas = new JLabel("Total Tablas");
        lbltotalTablas.setBounds(700, 50, 120, 30);
        lbltotalTablas.setFont(new Font("Tahoma", 1, 18));
        getContentPane().add(lbltotalTablas);

        JLabel lblTabla = new JLabel("Tabla");
        lblTabla.setBounds(500, 250, 100, 25);
        lblTabla.setFont(new Font("Tahoma", 1, 18));
        getContentPane().add(lblTabla);

        JComboBox cmbitem = new JComboBox();
        cmbitem.setBounds(600, 250, 250, 25);
        getContentPane().add(cmbitem);

        JButton btniniciar = new JButton("Iniciar");
        btniniciar.setBounds(500, 50, 80, 25);
        getContentPane().add(btniniciar);

        JButton btnbalotas = new JButton("Sacar Balotas");
        btnbalotas.setEnabled(false);
        btnbalotas.setBounds(500, 150, 120, 25);
        getContentPane().add(btnbalotas);

        JTextField txttotalTablas = new JTextField();
        txttotalTablas.setBounds(830, 50, 50, 35);
        getContentPane().add(txttotalTablas);

        JTable tbltabla = new JTable();
        tbltabla.setRowHeight(31);
        tbltabla.getTableHeader().setFont(new Font("Tahoma", 1, 20));
        tbltabla.setEnabled(false);
        JScrollPane sptabla = new JScrollPane(tbltabla);
        sptabla.setBounds(50, 50, 400, 497);
        getContentPane().add(sptabla);

        DefaultTableModel dtmtabla = new DefaultTableModel(null, encabezados);
        tbltabla.setModel(dtmtabla);

        JTable tblbingo = new JTable();
        tblbingo.setRowHeight(44);
        tblbingo.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 18));
        tblbingo.setEnabled(false);
        JScrollPane spbingo = new JScrollPane(tblbingo);
        spbingo.setBounds(500, 300, (50 + lblTabla.getWidth() + cmbitem.getWidth()), 249);
        getContentPane().add(spbingo);

        DefaultTableModel dtmbingo = new DefaultTableModel(null, encabezados);
        tblbingo.setModel(dtmbingo);

        String[][] mtrtabla = new String[15][encabezados.length];
        String[][] mtrbingo = new String[5][encabezados.length];

        DefaultTableModel dmttabla = new DefaultTableModel(mtrtabla, encabezados);
        tbltabla.setModel(dmttabla);

        DefaultTableModel dmtbingo = new DefaultTableModel(mtrbingo, encabezados);
        tblbingo.setModel(dmtbingo);

    }

}
