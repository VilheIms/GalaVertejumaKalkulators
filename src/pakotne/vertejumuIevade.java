package pakotne;
import javax.swing.JOptionPane;
public class vertejumuIevade {
	public static int studSk;
	public static int kritSk;
	public static String[] studenti = new String[studSk];
	public static String[] kriteriji = new String[kritSk];
	
	static int vertejumi() {
		int[][] kriterijaVertejums = new int[studSk][kritSk];
		int v = 0;
		int izvele1 = 1;
		for(int i=0; i<kriterijaVertejums.length; i++) {
			for(int j=0; j<kriterijaVertejums[i].length; j++) {
					String vert = JOptionPane.showInputDialog(null, "Ievadi "+studenti[i]+" vērtējumu par kritēriju "+kriteriji[j]);
					v = Integer.parseInt(vert);
			}
		}
		return izvele1;
	}
}
