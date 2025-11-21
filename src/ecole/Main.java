package ecole;

public class Main {
	public static void main(String[] args) {
		
		Filiere sir   = new Filiere("SIR");
        Filiere marketing  = new Filiere("Marketing digital");
		
		Etudiant et1 = new Etudiant("Issis", "Salma");
		Etudiant et2 = new Etudiant("Elfaizani", "Aya");

		et1.ajouterNote(10.5);
		et1.ajouterNote(18.0);
		et1.ajouterNote(13.0);
		et2.ajouterNote(11.0);
		et2.ajouterNote(17.5);

		et1.afficherNotes();
		System.out.println(et1);

		et2.afficherNotes();
		System.out.println(et2);
		
		sir.ajouterEtudiant(et1);
		marketing.ajouterEtudiant(et2);
		
		
		sir.afficherEtudiants();
		marketing.afficherEtudiants();
		
	}
}
