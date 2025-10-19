import java.util.Comparator;

public class ComparateurMedia {

    public static Comparator<Media> comparerParAnneePuisTitre =
            Comparator.comparingInt(Media::getAnneePublication)
                    .reversed()
                    .thenComparing(Media::getTitre);

    public static Comparator<Livre> comparerParAuteurPuisTitre =
            Comparator.comparing(Livre::getAuteur)
                    .thenComparing(Livre::getTitre);
}
