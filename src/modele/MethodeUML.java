package modele;

public class MethodeUML extends OperationUML {
    private String typeRetour;
    private boolean statique, abstraite;

    public MethodeUML(String nom, String visibilite, String typeRetour, boolean statique, boolean abstraite ){
        super(nom, visibilite);
        this.typeRetour = typeRetour;
        this.abstraite = abstraite;
        this.statique = statique;
    }

    public String getTypeRetour() {
        return typeRetour;
    }

    public void setTypeRetour(String typeRetour) {
        this.typeRetour = typeRetour;
    }

    public boolean isStatique() {
        return statique;
    }

    public void setStatique(boolean statique) {
        this.statique = statique;
    }

    public boolean isAbstraite() {
        return abstraite;
    }

    public void setAbstraite(boolean abstraite) {
        this.abstraite = abstraite;
    }

    @Override
    public String toString() {
        return "MethodeUML{" +
                "typeRetour='" + typeRetour + '\'' +
                ", statique=" + statique +
                ", abstraite=" + abstraite +
                '}';
    }
}
