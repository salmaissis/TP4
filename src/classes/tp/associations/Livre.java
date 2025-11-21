package classes.tp.associations;

public class Livre {
	private final int id;
	private String titre;
	private static int compt = 0;
	private Auteur auteur;

	public Livre(String titre, Auteur auteur) {
		this.id = ++compt;
		this.titre = titre;
		this.auteur = auteur;
		auteur.ajouterLivre(this);
	}

	public int getId() {
		return id;
	}

	public String getTitre() {
		return titre;
	}

	public Auteur getAuteur() {
		return auteur;
	}

	@Override
	public String toString() {
		return "Livre: id -> " + id + ", titre -> " + titre + ", auteur -> " + auteur.getNom();
	}
}
