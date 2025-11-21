package classes.tp.associations;

public class Main {
	public static void main(String[] args) {
		Auteur brandon = new Auteur("Brandon Sanderson");
		Auteur orwell = new Auteur("George Orwell");

		Livre mb = new Livre("Mistborn", brandon);
		Livre hoa = new Livre("The hero of ages", brandon);
		Livre l1984 = new Livre("1984", orwell);

		Bibliotheque lm = new Bibliotheque("Livremoi");
		Bibliotheque ebs = new Bibliotheque("The English Bookshop");

		lm.ajouterLivre(mb);
		lm.ajouterLivre(l1984);
		ebs.ajouterLivre(mb);
		ebs.ajouterLivre(hoa);

		System.out.println(brandon);
		brandon.getLivres().forEach(l -> System.out.println("  • " + l));

		System.out.println(orwell);
		orwell.getLivres().forEach(l -> System.out.println("  • " + l));

		System.out.println(lm);
		lm.getCollection().forEach(l -> System.out.println("  – " + l.getTitre() + " (id=" + l.getId() + ")"));

		System.out.println(ebs);
		ebs.getCollection().forEach(l -> System.out.println("  – " + l.getTitre() + " (id=" + l.getId() + ")"));
	}

}
