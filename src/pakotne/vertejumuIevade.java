package pakotne;
import javax.swing.JOptionPane;
public class vertejumuIevade {
	public audzIevade studSk;
	public kritIevade kritSk;
	public audzIevade studenti;
	public kritIevade kriteriji;
	public int[][] kriterijaVertejums = new int[studSk][kritSk];
	
	
	
	int vertejumi() {
		int v;
		for(int i=0; i<kriterijaVertejums.length; i++) {
			for(int j=0; j<kriterijaVertejums[i].length; j++) {
				do {
					String vert = JOptionPane.showInputDialog(null, "Ievadi "+studenti[i]+" vērtējumu par kritēriju "+kriteriji[j]);
					v = Integer.parseInt(vert);
				}while(v < 1);
				}while(kriterijaVertejums[i][j]<0 || kriterijaVertejums[i][j]>10);
			}
		}
	}
}
