package classes.tp.associations;

import java.util.ArrayList;
import java.util.List;

public class Auteur {
	private final int id;
	private String nom;
	private static int compt = 0;
	private List<Livre> livres = new ArrayList<>();

	public Auteur(String nom) {
		this.id = ++compt;
		this.nom = nom;
	}

	public int getId() {
		return id;
	}

	public String getNom() {
		return nom;
	}

	public List<Livre> getLivres() {
		return livres;
	}

	public void ajouterLivre(Livre livre) {
		if (!livres.contains(livre)) {
			livres.add(livre);
		}
	}

	@Override
	public String toString() {
		return "Auteur: id -> " + id + ", nom -> " + nom + ", nombre livres -> " + livres.size();
	}
}
