public class CD extends Media {
    private String artiste;
    private int duree;

    public CD (String titre, String artiste, int duree, int anneePublication) {
        super(titre, anneePublication);
        this.artiste = artiste;
        this.duree = duree;
    }

    @Override
    public String getDescription () {
        return "CD de " + artiste + ", durée : " + duree + " min.";
    }
}
