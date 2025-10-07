package pakotne;

import java.text.DecimalFormat;
import java.util.Scanner;

import javax.swing.JOptionPane;

public class GalvenaKlase {
	public static void main(String[] args) {
		int studSk, kritSk;
		String izvele;
		Scanner scan = new Scanner(System.in);
		DecimalFormat df = new DecimalFormat("0.#");
		
		izvele = JOptionPane.showInputDialog(null, "Ko vēlies darīt?!", "Izvēle", JOptionPane.QUESTION_MESSAGE);
		int izvele1 = Integer.parseInt(izvele);
		if(izvele1 == -1) {
			izvele1 = 0;
		}
		switch(izvele1) {
		case 0: JOptionPane.showMessageDialog(null, "Programma apturēta!");
			break;
		case 1: audzIevade.audz(studSk);
			break;
		case 2:
			break;
		case 3:
			break;
		case 4:
			break;
		}
		}
}