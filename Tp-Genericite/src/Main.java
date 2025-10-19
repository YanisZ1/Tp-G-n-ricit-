import java.util.*;

public class Main {
    public static void main(String[] args) {

        //Étape 3:Collections

        List<Media> medias = new ArrayList<>();
        medias.add(new Livre("Les Miserables", 1862, "Victor Hugo ", 1660));
        medias.add(new Livre("Jamais plus ", 2017, "Colleen Hoover", 444));
        medias.add(new CD("Thriller", "Michael Jackson",5, 1982));
        medias.add(new CD("La Boheme ", "Charles Aznavour", 3, 1965));

        Set<Membre> membres = new HashSet<>();
        Membre m1 = new Membre("Yanis", 1);
        Membre m2 = new Membre("Clara", 2);
        Membre m3 = new Membre("Alice", 3);
        membres.add(m1);
        membres.add(m2);
        membres.add(m3);

        Map<Membre, List<Media>> emprunts = new HashMap<>();
        emprunts.put(m1, new ArrayList<>(List.of(medias.get(0), medias.get(2))));
        emprunts.put(m2, new ArrayList<>(List.of(medias.get(1))));
        emprunts.put(m3, new ArrayList<>(List.of(medias.get(3))));

        System.out.println("=== Liste des médias ===");
        Outils.afficherListe(medias);

        System.out.println("\n=== Membres ===");
        Outils.afficherListe(new ArrayList<>(membres));

        System.out.println("\n=== Emprunts ===");
        emprunts.forEach((m, l) -> System.out.println(m + " -> " + l));

        //Étape 4:Méthodes génériques

        System.out.println("\n=== Médias publiés après 2010 ===");
        List<Media> mediasApres2010 = Outils.filtrer(medias, m -> m.getAnneePublication() > 2010);
        Outils.afficherListe(mediasApres2010);

        System.out.println("\n=== Membres dont le nom commence par A ===");
        List<Membre> membresA = Outils.filtrer(new ArrayList<>(membres), m -> m.getNom().startsWith("A"));
        Outils.afficherListe(membresA);

        //Étape 6:Défis avancés

        System.out.println("\n=== Copie de collection ===");
        List<Media> copieMedias = new ArrayList<>();
        Outils.copierCollection(medias, copieMedias);
        Outils.afficherListe(copieMedias);

        System.out.println("\n=== Médias empruntés sans doublons ===");
        Set<Media> mediasEmpruntes = new HashSet<>();
        for (List<Media> liste : emprunts.values()) {
            mediasEmpruntes.addAll(liste);
        }
        Outils.afficherListe(new ArrayList<>(mediasEmpruntes));

        System.out.println("\n=== Filtrage polymorphe : uniquement les Livres ===");
        List<Media> seulementLivres = Outils.filtrer(medias, m -> m instanceof Livre);
        Outils.afficherListe(seulementLivres);
    }


}
