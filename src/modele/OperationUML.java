package modele;

import java.util.ArrayList;
import java.util.List;

public abstract class OperationUML {
    private String nom;
    private String visibilite;
    private List<ParametreUML> parametres;

    protected OperationUML(String nom, String visibilite) {
        this.nom = nom;
        this.visibilite = visibilite;
        this.parametres = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getVisibilite() {
        return visibilite;
    }

    public void setVisibilite(String visibilite) {
        this.visibilite = visibilite;
    }

    public List<ParametreUML> getParametres() {
        return parametres;
    }

    /**
     * Methode qui permet d'ajouter le parametre p a la liste des parametres
     * @param p : ParametreUML
     */
    public void ajouterParametre(ParametreUML p) {
        this.parametres.add(p);
    }

}
