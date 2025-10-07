package pakotne;
import java.text.DecimalFormat;

import javax.swing.JOptionPane;
public class galaVertApr {
	public audzIevade studenti;
	public kritIevade kriteriji;
	public kriterijuSvari kriterijaSvars;
	public kriterijuSvari kriterijaVertejums;
	public kritIevade semestraVertejums;
	DecimalFormat df = new DecimalFormat("0.#");
	static double galavertejums() {
		double rezultats;
		for(int i=0; i<studenti.length; i++) {
			rezultats=0;
			for(int j=0; j<kriteriji.length; j++) {
				rezultats += ((double) kriterijaSvars[j]/100)*kriterijaVertejums[i][j];
			}
			semestraVertejums[i] = rezultats;
		}
		
		// Gala vērtējumu izvadīšana
		for(int i=0; i<studenti.length; i++) {	
			for(int j=0; j<kriteriji.length; j++) {
				System.out.println("Studenta "+studenti[i]+" vērtējums par kritēriju "+kriteriji[j]+" ir "+kriterijaVertejums[i][j]+", kura svars ir "+kriterijaSvars[j]);
			}
			System.out.println("Semestra vērtējums ir "+df.format(semestraVertejums[i])+" balles"
					+ "\n++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++\n");
		}
	}
}
