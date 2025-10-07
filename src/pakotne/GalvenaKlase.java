package pakotne;



import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JOptionPane;

public class GalvenaKlase {
	public static void main(String[] args) {
		String izvele;
		int studSk, kritSk;
		try {
			FileWriter fw = new FileWriter("lvt.txt");
		} catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Nesanāca saglabāt failā!");
		}
		try {
			FileReader fr = new FileReader("lvt.txt");
		} catch (FileNotFoundException e) {
			JOptionPane.showMessageDialog(null, "Nesanāca izlasīt failu!");
		}
		izvele = JOptionPane.showInputDialog(null, "Ko vēlies darīt?\n"
				+ "0 - Apturēt programmu\n"
				+ "1 - Ievadīt audzēkņus\n"
				+ "2 - Ievadīt kritērijus\n"
				+ "3 - Ievadīt kritēriju svarus\n"
				+ "4 - Ievadīt vērtējumus\n"
				+ "5 - Labot kritēriju\n"
				+ "6 - Labot kritērija svaru\n"
				+ "7 - Labot iegūto vērtējumu\n"
				+ "8 - Aprēķināt gala vērtējumu\n"
				+ "9 - Saglabāt rezultātus failā\n"
				+ "10 - Nolasīt rezultātus no faila\n", "Izvēle", JOptionPane.QUESTION_MESSAGE);
		int izvele1 = Integer.parseInt(izvele);
		if(izvele1 == -1) {
			izvele1 = 0;
		}
		switch(izvele1) {
		case 0: JOptionPane.showMessageDialog(null, "Programma apturēta!");
			break;
		case 1: 
			audzIevade.audz();
			break;
		case 2:
			kritIevade.kriterijuIevade();
			break;
		case 3:
			vertejumuIevade.vertejumi();
			break;
		case 4:
			break;
		case 5:
			break;
		case 6:
			break;
		case 7:
			galaVertApr.galavertejums();
			break;
		case 8:
			break;
		case 9:
			
			break;
		case 10:
			fr.read("lvt.txt");
			break;
		}
	}
}