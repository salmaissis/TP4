package ecole;

import java.util.Arrays;

public class Filiere {
	private final int id;
	private String nom;
	private Etudiant[] etudiants;
	private int nbrEtudiants;
	private static int compt = 0;

	public Filiere(String nom) {
		this.id = ++compt;
		this.nom = nom;
		this.etudiants = new Etudiant[5];
		this.nbrEtudiants = 0;
	}

	@Override
	public String toString() {
		return "Filiere [nom=" + nom + ", etudiants=" + Arrays.toString(etudiants) + ", nbrEtudiants=" + nbrEtudiants
				+ "]";
	}

	public String getNom() {
		return nom;
	}

	public Etudiant[] getEtudiants() {
		return etudiants;
	}

	public int getNbrEtudiants() {
		return nbrEtudiants;
	}
	
	public void ajouterEtudiant(Etudiant e) {
        if (nbrEtudiants == etudiants.length) {
        	Etudiant[] tmp = new Etudiant[etudiants.length * 2];
            System.arraycopy(etudiants, 0, tmp, 0, etudiants.length);
            etudiants = tmp;
        }
        etudiants[nbrEtudiants++] = e;
        e.setFiliere(this);
    }

    public void afficherEtudiants() {
        System.out.println("Filière " + nom + " (id=" + id + ") → " + nbrEtudiants + " étudiants :");
        for (int i = 0; i < nbrEtudiants; i++) {
            System.out.println("  • " +
                etudiants[i].getNom() + " " +
                etudiants[i].getPrenom() +
                " (id=" + etudiants[i].getId() + ")"
            );
        }
    }
}
