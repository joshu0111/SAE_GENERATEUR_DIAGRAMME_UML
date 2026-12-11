package modele;

import java.util.ArrayList;
import java.util.List;

public class ClasseUML {
    private String nom;
    private TypeClasse type;
    private List<AttributUML> attributs;
    private List<MethodeUML> methodes;
    private List<ConstructeurUML> constructeurs;

    public ClasseUML(String nom, TypeClasse type) {
        this.nom = nom;
        this.type = type;
        this.attributs = new ArrayList<>();
        this.methodes = new ArrayList<>();
        this.constructeurs = new ArrayList<>();
    }

    /**
     * Metode qui permet d'ajouter un attribut a la liste des attributs
     * @param a AttributUML
     */
    public void ajouterAttribut(AttributUML a){
        this.attributs.add(a);
    }

    /**
     * Methode qui permet d'ajouter une methode a la liste des methodes
     * @param m MethodeUML
     */
    public void ajouterMethode(MethodeUML m){
        this.methodes.add(m);
    }

    public void ajouterConstructeurUML(ConstructeurUML co){
        this.constructeurs.add(co);
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setType(TypeClasse type) {
        this.type = type;
    }

    public String getNom() {
        return nom;
    }

    public TypeClasse getType() {
        return type;
    }

    public List<AttributUML> getAttributs() {
        return attributs;
    }

    public List<MethodeUML> getMethodes() {
        return methodes;
    }

    public List<ConstructeurUML> getConstructeurs() {
        return constructeurs;
    }

}
