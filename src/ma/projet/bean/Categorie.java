package ma.projet.bean;

public class Categorie {
	private final int id;
	private String code;
	private String libelle;
	private static int compt = 1;
	public Categorie(String code, String libelle) {
		this.id = ++compt;
		this.code = code;
		this.libelle = libelle;
	}
	
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getLibelle() {
		return libelle;
	}
	public void setLibelle(String libelle) {
		this.libelle = libelle;
	}
	public int getId() {
		return id;
	}
	@Override
	public String toString() {
		return "Categorie [id=" + id + ", code=" + code + ", libelle=" + libelle + "]";
	}
	
}
