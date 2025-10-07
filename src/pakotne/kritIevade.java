package pakotne;
import javax.swing.JOptionPane;
public class kritIevade {
	public static int kritSk;
	public static int studSk;
	static int kriterijuIevade(){
	String krit = JOptionPane.showInputDialog(null, "Cik būs kritēriju?", "Kritēriju ievade", JOptionPane.QUESTION_MESSAGE);
	kritSk = Integer.parseInt(krit);
	String[] kriteriji = new String[kritSk];
	for(int i=0; i<kritSk; i++) {
		kriteriji[i] = JOptionPane.showInputDialog(null, "Ievadi "+(i+1)+". kritērija nosaukumu");
	}
	int[] kriterijaSvars = new int[kritSk];
	int[][] kriterijaVertejums = new int[studSk][kritSk];
	double[] semestraVertejums = new double[studSk];
	return kritSk;
	}
}
