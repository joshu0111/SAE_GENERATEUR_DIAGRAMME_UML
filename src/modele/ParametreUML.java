package modele;

public class ParametreUML {
    private String nom;
    private String type;

    public ParametreUML(String nom, String type){
        this.nom = nom;
        this.type = type;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNom() {
        return nom;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "ParametreUML{" +
                "nom='" + nom + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
