package ma.projet.test;

import ma.projet.bean.Article;
import ma.projet.bean.Categorie;

public class TestApp {
	public static void main(String[] args) {
		Categorie cat1 = new Categorie("O PR", "Ordinateur Portable");
		Categorie cat2 = new Categorie("O PO", "Ordinateur Poste");
		
		Article art1 = new Article(14, "DELL INSPIRON");
		Article art2 = new Article(4, "SONY VAIO");
		Article art3 = new Article(74, "TERRA");
		Article art4 = new Article(785, "HP Compaq");
		
		art1.setCategory(cat1);
		art2.setCategory(cat1);
		art3.setCategory(cat2);
		art4.setCategory(cat2);
		
		Categorie[] catsTab = new Categorie[2];
	    catsTab[0] = cat1;
	    catsTab[1] = cat2;
	    
	    Article[] artsTab = new Article[4];
	    artsTab[0] = art1;
	    artsTab[1] = art2;
	    artsTab[2] = art3;
	    artsTab[3] = art4;
	    
	    for (int i = 0; i < catsTab.length; i++) {
	        Categorie c = catsTab[i];
	        System.out.println(c.getLibelle() + " :");
	        for (int j = 0; j < artsTab.length; j++) {
	            Article a = artsTab[j];
	            if (a.getCategory().getId() == c.getId()) {
	                System.out.println("  - " + a);
	            }
	        }
	    }

	}
}
