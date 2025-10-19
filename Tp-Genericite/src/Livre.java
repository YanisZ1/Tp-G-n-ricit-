public class Livre extends Media {
    // Champs privés
    private String auteur;
    private int nbPages;

    // Constructeur paramétré
    public Livre(String titre, int anneePublication, String auteur, int nbPages) {
        super(titre, anneePublication);
        this.auteur = auteur;
        this.nbPages = nbPages;
    }

    // Redéfinition de getDescription()
    @Override
    public String getDescription() {
        return "Livre : " + getTitre() + " - " + auteur + " (" + getAnneePublication() + ")";
    }
    
}
