package pakotne;

import java.text.DecimalFormat;
import java.util.Scanner;

import javax.swing.JOptionPane;

public class GalvenaKlase {
	public static void main(String[] args) {
		String izvele;
		Scanner scan = new Scanner(System.in);
		DecimalFormat df = new DecimalFormat("0.#");
		int studSk, kritSk;
		izvele = JOptionPane.showInputDialog(null, "Ko vēlies darīt?!", "Izvēle", JOptionPane.QUESTION_MESSAGE);
		int izvele1 = Integer.parseInt(izvele);
		if(izvele1 == -1) {
			izvele1 = 0;
		}
		switch(izvele1) {
		case 0: JOptionPane.showMessageDialog(null, "Programma apturēta!");
			break;
		case 1: 
			audzIevade.audz(studSk);
			break;
		case 2:
			kritIevade.kriterijuIevade();
			break;
		case 3:
			vertejumuIevade.vertejumi();
			break;
		case 4:
			break;
		}
	}
}