package pakotne;

import javax.swing.JOptionPane;

public class audzIevade {
	public GalvenaKlase studSk;
	
	public int audz(int studSk){
		String stud = JOptionPane.showInputDialog(null, "Cik skolēnus gribi ievadīt?", "Skolēnu ievade", JOptionPane.QUESTION_MESSAGE);
		studSk = Integer.parseInt(stud);
		String[] studenti = new String[studSk];
		for(int i=0; i<studenti.length; i++) {
			do {
				System.out.println("Ievadi "+(i+1)+". studentu");
				studenti[i] = JOptionPane.showInputDialog(null, "Ievadi "+(i+1)+". skolēna vārdu");
			} while(!studenti[i].matches("^[\\p{L} ]+$"));
		}
		return studSk;
	}
}
