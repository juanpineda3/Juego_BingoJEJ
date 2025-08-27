import javax.swing.JFrame;
import javax.swing.JTable;

public class FrmBingo extends JFrame{

    public JTable tblTablaBingo;
    public String[][];

    public FrmBingo(){
        
        setTitle("Bingo");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        tblTablaBingo = new JTable(); 



    }
}
