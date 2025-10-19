abstract class Media {
    private String titre;
    private String auteur;
    private int anneePublication;


    public Media () {
        this.titre = "";
        this.anneePublication = 0;
    }

    public Media(String titre, int anneePublication) {
        this.titre = titre;
        this.anneePublication = anneePublication;
    }

    public String getTitre() {
        return titre;
    }
    public String getAuteur() {
        return auteur ;
    }

    public int getAnneePublication() {
        return anneePublication;
    }
    public abstract String getDescription();

    @Override
    public String toString() {
        return titre + " - " + anneePublication + " - " + getDescription();
    }

}