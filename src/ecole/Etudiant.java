package ecole;

import java.util.Arrays;

public class Etudiant {

	private final int id;
	private String nom;
	private String prenom;
	private double[] notes;
	private int nbNotes;
	private Filiere filiere;
	private static int compt = 0;

	public Etudiant(String nom, String prenom) {
		this.id = ++compt;
		this.nom = nom;
		this.prenom = prenom;
		this.notes = new double[5];
		this.nbNotes = 0;
	}

	public void ajouterNote(double note) {
		if (nbNotes == notes.length) {
			double[] tmp = new double[notes.length * 2];
			System.arraycopy(notes, 0, tmp, 0, notes.length);
			notes = tmp;
		}
		notes[nbNotes++] = note;
	}

	public void setFiliere(Filiere f) {
		this.filiere = f;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public double[] getNotes() {
		return notes;
	}

	public void setNotes(double[] notes) {
		this.notes = notes;
	}

	public int getNbNotes() {
		return nbNotes;
	}

	public void setNbNotes(int nbNotes) {
		this.nbNotes = nbNotes;
	}

	public static int getCompt() {
		return compt;
	}

	public double calculerMoyenne() {
		if (nbNotes == 0)
			return 0.0;
		double somme = 0;
		for (int i = 0; i < nbNotes; i++) {
			somme += notes[i];
		}
		return somme / nbNotes;
	}

	public void afficherNotes() {
		System.out.print("Notes de " + nom + " " + prenom + " : ");
		for (int i = 0; i < nbNotes; i++) {
			System.out.print(notes[i]);
			if (i < nbNotes - 1)
				System.out.print(", ");
		}
		System.out.println();
	}

	@Override
	public String toString() {
		return "Etudiant [nom=" + nom + ", prenom=" + prenom + ", filiere=" + (filiere != null ? filiere.getNom() : "Aucune") + ", notes="
				+ Arrays.toString(notes) + ", moyenne=" + String.format("%.2f", calculerMoyenne()) + "]";
	}

	public int getId() {
		return id;
	}

}
