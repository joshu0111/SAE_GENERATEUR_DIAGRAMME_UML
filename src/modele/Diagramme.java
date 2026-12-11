package modele;

import observateur.Observateur;
import observateur.Sujet;

import java.util.ArrayList;
import java.util.List;

public class Diagramme implements Sujet {
    private List<ClasseUML> classes;
    private List<RelationUML> relations;
    private ConfigurationAffichage configuration;
    private List<Observateur> observateurs;

    public Diagramme(){
        this.classes = new ArrayList<ClasseUML>();
        this.relations = new ArrayList<RelationUML>();
        this.configuration = new ConfigurationAffichage();
        this.observateurs = new ArrayList<Observateur>();
    }

    /**
     * Mehotde qui permet d'ajouter une nouvelle classe dans le diagramme
     * @param c ClasseUML
     */
    public void ajouterClasse(ClasseUML c) {
        this.classes.add(c);
        this.configuration.initialiserClasse(c);
        notifierObservateurs();
    }


    /**
     * Methode qui permet d'ajouter un nouvel attribut a la classe passee en parametre
     * @param c ClasseUML
     * @param a AttributUML
     */
    public void ajouterAttribut(ClasseUML c, AttributUML a) {
        if (contientClasse(c)) {
            c.ajouterAttribut(a);
            notifierObservateurs();
        }
    }

    /**
     * Methode qui permet d'ajouter une nouvelle methode a la classe passee en parametre
     * @param c ClasseUML
     * @param m MethodeUML
     */
    public void ajouterMethode(ClasseUML c, MethodeUML m) {
        if (contientClasse(c)) {
            c.ajouterMethode(m);
            notifierObservateurs();
        }
    }

    /**
     * Methode qui permet d'ajouter un nouveau constructeur a la classe passee en parametre
     * @param c ClasseUML
     * @param co ConstructeurUML
     */
    public void ajouterConstructeur(ClasseUML c, ConstructeurUML co) {
        if (contientClasse(c)) {
            c.ajouterConstructeurUML(co);
            notifierObservateurs();
        }
    }

    /**
     * Methode qui permet d'ajouter une nouvelle relation dans le digramme
     * @param r RelationUML
     */
    public void ajouterRelation(RelationUML r) {
        this.relations.add(r);
        notifierObservateurs();
    }

    /**
     * Methode qui recherche une classe pas son nom dans le diagramme et la renvoie
     * @param nom String
     * @return ClasseUML
     */
    public ClasseUML rechercherClasse(String nom){
        for (ClasseUML c : this.classes){
            if (c.getNom().equals(nom)){
                return c;
            }
        }
        return null;
    }

    /**
     * Methode qui permet de savoir si une classe se trouve dans le diagramme
     * @param c ClasseUML
     * @return boolean
     */
    public boolean contientClasse(ClasseUML c){
        return this.classes.contains(c);
    }


    public void ajouterObservateur(Observateur o){
        this.observateurs.add(o);
    }

    public void supprimerObservateur(Observateur o){
        this.observateurs.remove(o);
    }

    public void notifierObservateurs(){
        for (Observateur o : this.observateurs){
            o.actualiser();
        }
    }


    public List<ClasseUML> getClasses() {
        return classes;
    }

    public List<RelationUML> getRelations() {
        return relations;
    }

    public ConfigurationAffichage getConfiguration() {
        return configuration;
    }
}
