package introspection;

import modele.*;

import java.io.File;
import java.lang.reflect.*;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.List;

public class AnalyseurJava {

    public AnalyseurJava() {
    }

    /**
     * Methode qui permet de charges le package fourni a partir du fichier selectionne
     * Cette methode nbe permet que de lire les fichier compile
     * @param chemin String
     * @param nom String
     * @return Liste de classe de type quelconque
     * @throws Exception
     */
    public List<Class<?>> chargerPackage(String chemin, String nom)
            throws Exception {

        List<Class<?>> classes = new ArrayList<>(); // Class<?> = classe de type quelconque

        File racine = new File(chemin);
        File dossier = new File(racine, nom.replace('.', '/'));

        if (!dossier.isDirectory()) {
            throw new IllegalArgumentException("Package introuvable");
        }

        URLClassLoader loader = new URLClassLoader(
                new URL[]{racine.toURI().toURL()}
        );

        chargerClasses(dossier, nom, loader, classes);

        return classes;
    }

    /**
     * Methode qui permet charger la liste des classes et
     * @param dossier Liste de File => File[]
     * @param nomPackage String
     * @param loader ClassLoader
     * @param classes List de classe quelconque
     * @throws ClassNotFoundException
     */
    private void chargerClasses(File dossier, String nomPackage, ClassLoader loader, List<Class<?>> classes) throws ClassNotFoundException {

        File[] fichiers = dossier.listFiles(); // Creation d'une liste de fichier

        if (fichiers == null) {
            return;
        }

        for (File fichier : fichiers) {

            // Appel reccursif pour parcourir les sous package
            if (fichier.isDirectory()) {

                chargerClasses(
                        fichier,
                        nomPackage + "." + fichier.getName(),
                        loader,
                        classes
                );

            }
            // On ne reccupere que les fichiers compiles
            else if (fichier.getName().endsWith(".class")) {

                String nomClasse = fichier.getName().replace(".class", ""); // On recupere le nom des classes

                classes.add(Class.forName(
                        nomPackage + "." + nomClasse, false, loader
                )); // On ajoute la classe a la liste des classes
            }
        }
    }

    /**
     * Methode qui permet d'analyser un package
     * @param classes
     * @return
     */
    public Diagramme analyserPackage(List<Class<?>> classes) {

        Diagramme diagramme = new Diagramme();

        // On ajoute les classes au diagramme
        for (Class<?> c : classes) {
            diagramme.ajouterClasse(analyserClasse(c));
        }
        // On ajoute les relations au diagrammes
        for (Class<?> c : classes) {
            for (RelationUML r : analyserRelations(c, diagramme)) {
                if (!diagramme.getRelations().contains(r)) {
                    diagramme.ajouterRelation(r);
                }
            }
        }

        return diagramme;
    }

    /**
     * Methode qui permet d'analyser une classe pour en extraire des objets ClasseUML
     * @param c Class<?>
     * @return ClasseUML
     */
    private ClasseUML analyserClasse(Class<?> c) {
        // Creation de la ClasseUML a partir de son nom de classe et son type
        ClasseUML classe = new ClasseUML(
                c.getSimpleName(),
                determinerTypeClasse(c)
        );

        // On ajoute les attributs
        for (AttributUML a : analyserAttributs(c)) {
            classe.ajouterAttribut(a);
        }

        // On ajoute les methodes
        for (MethodeUML m : analyserMethodes(c)) {
            classe.ajouterMethode(m);
        }

        // On ajoute les constucteurs
        for (ConstructeurUML co : analyserConstructeurs(c)) {
            classe.ajouterConstructeurUML(co);
        }

        return classe;
    }

    /**
     * Methode qui permet d'extraire une liste d'AttributUML d'une classe
     * @param c Class<?> c
     * @return List<AttributUML>
     */
    private List<AttributUML> analyserAttributs(Class<?> c) {

        List<AttributUML> attributs = new ArrayList<>();

        for (Field f : c.getDeclaredFields()) {

            AttributUML attribut = new AttributUML(
                    f.getName(),
                    f.getType().getSimpleName(),
                    determinerVisibilite(f.getModifiers()), // Recupere la visibilite de la classe
                    Modifier.isStatic(f.getModifiers()) // Verifie si il s'agit d'un attribut static
            );

            attributs.add(attribut);
        }

        return attributs;
    }

    /**
     * Methode qui permet d'extraire une liste de MethodeUML d'une classe
     * @param c Class<?> c
     * @return List<MethodeUML>
     */
    private List<MethodeUML> analyserMethodes(Class<?> c) {

        List<MethodeUML> methodes = new ArrayList<>();

        for (Method m : c.getDeclaredMethods()) {

            MethodeUML methode = new MethodeUML(
                    m.getName(),
                    determinerVisibilite(m.getModifiers()), // Recupere la visibilite
                    m.getReturnType().getSimpleName(), // Recupere le type de retour
                    Modifier.isStatic(m.getModifiers()), // Verifie si il ds'agit d'une methode static
                    Modifier.isAbstract(m.getModifiers()) // Verifie si il s'agit d'une methode abstraite
            );

            // Recuperation des parametres
            for (ParametreUML p : analyserParametres(m.getParameters())) {
                methode.ajouterParametre(p);
            }

            methodes.add(methode);
        }

        return methodes;
    }

    /**
     * Methode qui permet d'extraire les constructeurs d'une classe
     * @param c Class<?> c
     * @return List<MethodeUML>
     */
    private List<ConstructeurUML> analyserConstructeurs(Class<?> c) {

        List<ConstructeurUML> constructeurs = new ArrayList<>();

        for (Constructor<?> co : c.getDeclaredConstructors()) {

            ConstructeurUML constructeur = new ConstructeurUML(
                    c.getSimpleName(),
                    determinerVisibilite(co.getModifiers()) // Recupere la visibilite de la classe
            );

            // Recupere les parametres du  constructeurs
            for (ParametreUML p : analyserParametres(co.getParameters())) {
                constructeur.ajouterParametre(p);
            }

            constructeurs.add(constructeur);
        }

        return constructeurs;
    }

    /**
     * Methode qui permet de creer une liste de ParametreUML a partir d'une liste d'objet Parameter
     * @param parametres Parameter[]
     * @return List<ParametreUML>
     */
    private List<ParametreUML> analyserParametres(Parameter[] parametres) {

        List<ParametreUML> resultat = new ArrayList<>();

        for (Parameter p : parametres) {
            resultat.add(new ParametreUML(
                    p.getName(),
                    p.getType().getSimpleName()
            ));
        }

        return resultat;
    }

    /**
     * Methode qui permet d'obtenir une liste de RelationUML a partir d'une classe et du diagramme
     * @param c Class<?>
     * @param d Diagramme d
     * @return List<RelationUML>
     */
    private List<RelationUML> analyserRelations(Class<?> c, Diagramme d) {

        List<RelationUML> relations = new ArrayList<>();

        ClasseUML source = d.rechercherClasse(c.getSimpleName());

        Class<?> parent = c.getSuperclass();

        if (parent != null) {
            // On recherche les parents de la classe si ils existent
            ClasseUML cible = d.rechercherClasse(parent.getSimpleName());

            if (cible != null) {
                // On creer une nouvelle relation si un parent est trouve
                relations.add(new RelationUML(
                        source, cible, TypeRelation.HERITAGE
                ));
            }
        }

        for (Class<?> i : c.getInterfaces()) {

            ClasseUML cible = d.rechercherClasse(i.getSimpleName());

            if (cible != null) {
                // On cherche si la classe a des interface parente
                TypeRelation type = TypeRelation.IMPLEMENTATION;

                if (c.isInterface()) {
                    type = TypeRelation.HERITAGE;
                }

                relations.add(new RelationUML(source, cible, type));
            }
        }

        for (Field f : c.getDeclaredFields()) {
            // On recupere toutes les associations
            ClasseUML cible = d.rechercherClasse(
                    f.getType().getSimpleName()
            );

            if (cible != null) {
                relations.add(new RelationUML(
                        source, cible, TypeRelation.ASSOCIATION
                ));
            }
        }

        return relations;
    }

    /**
     * Methode qui permet de determiner le type d'une classe
     * @param c Class<?>
     * @return TypeClasse
     */
    private TypeClasse determinerTypeClasse(Class<?> c) {

        if (c.isInterface()) {
            return TypeClasse.INTERFACE;
        }

        if (c.isEnum()) {
            return TypeClasse.ENUMERATION;
        }

        if (Modifier.isAbstract(c.getModifiers())) {
            return TypeClasse.CLASSE_ABSTRAITE;
        }

        return TypeClasse.CLASSE;
    }

    /**
     * Methode qui permet de determiner la visibilite d'une classe
     * @param modificateurs int
     * @return String
     */
    private String determinerVisibilite(int modificateurs) {

        if (Modifier.isPublic(modificateurs)) {
            return "+";
        }

        if (Modifier.isPrivate(modificateurs)) {
            return "-";
        }

        if (Modifier.isProtected(modificateurs)) {
            return "#";
        }

        return "~";
    }
}