package classes.tp.associations;

import java.util.HashSet;
import java.util.Set;

public class Bibliotheque {
	private final int id;
	private String nom;
	private static int compt = 0;
	private Set<Livre> collection = new HashSet<>();

	public Bibliotheque(String nom) {
		this.id = ++compt;
		this.nom = nom;
	}

	public int getId() {
		return id;
	}

	public String getNom() {
		return nom;
	}

	public Set<Livre> getCollection() {
		return collection;
	}

	public void ajouterLivre(Livre livre) {
		collection.add(livre);
	}

	@Override
	public String toString() {
		return "Bibliotheque: id -> " + id + ", nom -> " + nom + ", taille -> " + collection.size();
	}
}
