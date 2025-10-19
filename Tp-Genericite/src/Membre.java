import java.util.List;
import java.util.ArrayList;

    public class Membre {
        private String nom;
        private int id;
        List <Media> mediasEmpruntes;

    public Membre(String nom, int id) {
        this.nom = nom;
        this.id = id;
    }
    public String getNom() {
        return nom;
    }
    public String getId() {
        return Integer.toString(id);
    }

    public void emprunterMedia(Media media) {
        mediasEmpruntes.add(media);
    }

    @Override
    public String toString() {
        return "Membre {" + nom + ", " + id + "}";
    }
}
