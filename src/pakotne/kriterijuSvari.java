package pakotne;

import javax.swing.JOptionPane;

public class kriterijuSvari {
	public audzIevade studSk;
	public kritIevade kritSk;
	public String[] kriteriji = new String[kritSk];
	public int[] kriterijaSvars = new int[kritSk];
	public int[][] kriterijaVertejums = new int[studSk][kritSk];
	public double[] semestraVertejums = new double[studSk];
	int kritSvar() {
		int maxSvars = 100, sk = 1;
		double atlSvars;
		for(int i=0; i<kriteriji.length; i++) {
			do {
				kriteriji[i] = JOptionPane.showInputDialog(null, "Ievadi "+(i+1)+". kritēriju");
			} while(!kriteriji[i].matches("^[\\p{L} ]+$"));
			
			do {
				String kritSV = JOptionPane.showInputDialog(null, "Ievadi "+(i+1)+". kritērija svaru (max: "+maxSvars+")");
				kriterijaSvars[i] = Integer.parseInt(kritSV);
				/* Minimālā KATRA ATLIKUŠĀ kritērija svars ir 5
				 * kopējai svaru vērtībai ir jābūt 100 (ne mazāk, ne vairāk)
				*/
				atlSvars = (maxSvars - kriterijaSvars[i]) / (double)(kriteriji.length - sk);
			} while(kriterijaSvars[i]>maxSvars || kriterijaSvars[i]<5 || 
				  (i != kriteriji.length-1 && kriterijaSvars[i] == maxSvars) ||
				  (i == kriteriji.length-1 && (maxSvars - kriterijaSvars[i])  > 0) 
				  || atlSvars < 5);
			maxSvars -= kriterijaSvars[i];
			sk++;
			}
		}
}
