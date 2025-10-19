import java.util.*;
import java.util.function.Predicate;

public class Outils {

    // Étape 4.1
    public static <T> void afficherListe(List<T> liste) {
        liste.forEach(System.out::println);
    }

    // Étape 4.2
    public static <T> List<T> filtrer(List<T> liste, Predicate<T> critere) {
        List<T> resultat = new ArrayList<>();
        for (T elem : liste) {
            if (critere.test(elem)) {
                resultat.add(elem);
            }
        }
        return resultat;
    }

    // Étape 6.1
    public static <T> void copierCollection(Collection<T> source, Collection<T> destination) {
        destination.addAll(source);
    }
}
