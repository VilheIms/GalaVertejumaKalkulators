package pakotne;
import javax.swing.JOptionPane;
public class kritIevade {
	public int kritSk;
	public int studSk;
	int kriterijuIevade(){
	String krit = JOptionPane.showInputDialog(null, "Cik būs kritēriju?", "Kritēriju ievade", JOptionPane.QUESTION_MESSAGE);
	kritSk = Integer.parseInt(krit);
	String[] kriteriji = new String[kritSk];
	int[] kriterijaSvars = new int[kritSk];
	int[][] kriterijaVertejums = new int[studSk][kritSk];
	double[] semestraVertejums = new double[studSk];
	}
}
