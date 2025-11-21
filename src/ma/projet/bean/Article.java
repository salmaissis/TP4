package ma.projet.bean;

public class Article {
	private final int id;
	private int code;
	private String designation ;
	private static int compt = 0;
	private Categorie category;
	
	public Categorie getCategory() {
		return category;
	}

	public void setCategory(Categorie category) {
		this.category = category;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getDesignation () {
		return designation ;
	}

	public void setDesignation (String designation) {
		this.designation  = designation ;
	}

	public int getId() {
		return id;
	}

	public Article(int code, String designation) {
		this.id = ++compt;
		this.code = code;
		this.designation = designation;
	}

//	@Override
//	public String toString() {
//		return "Article [id=" + id + ", code=" + code + ", designation =" + designation + ", categorie=" + (category != null ? category.getLibelle() : "Aucune") + "]";
//	}
	@Override
	public String toString() {
		return "Article: " + id + " " + code + " " + designation;
	}

}
