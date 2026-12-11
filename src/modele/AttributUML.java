package modele;

public class AttributUML {
    private String nom, type, visibilite;
    private boolean statique;

    public AttributUML(String nom, String type, String visibilite, boolean statique){
        this.nom = nom;
        this.type = type;
        this.visibilite = visibilite;
        this.statique = statique;
    }

    public boolean isStatique() {
        return statique;
    }

    public void setStatique(boolean statique) {
        this.statique = statique;
    }

    public String getVisibilite() {
        return visibilite;
    }

    public void setVisibilite(String visibilite) {
        this.visibilite = visibilite;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "AttributUML{" +
                "nom='" + nom + '\'' +
                ", type='" + type + '\'' +
                ", visibilite='" + visibilite + '\'' +
                ", statique=" + statique +
                '}';
    }
}
