package modele;

import java.util.HashSet;
import java.util.Set;
import javafx.geometry.Point2D;


public class EtatAffichageClasse {
    private Point2D position;
    private boolean visible;
    private boolean parentVisible;
    private boolean interfacesVisible;
    private Set<MethodeUML> methodesMasquees;

    public EtatAffichageClasse() {
        this(new Point2D(0, 0));
    }

    public EtatAffichageClasse(Point2D position) {
        this.position = position;
        this.visible = true;
        this.parentVisible = true;
        this.interfacesVisible = true;
        this.methodesMasquees = new HashSet<>();
    }

    public Point2D getPosition() {
        return position;
    }

    public void setPosition(Point2D position) {
        this.position = position;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public boolean isParentVisible() {
        return parentVisible;
    }

    public void setParentVisible(boolean parentVisible) {
        this.parentVisible = parentVisible;
    }

    public boolean isInterfacesVisible() {
        return interfacesVisible;
    }

    public void setInterfacesVisible(boolean interfacesVisible) {
        this.interfacesVisible = interfacesVisible;
    }

    public Set<MethodeUML> getMethodesMasquees() {
        return methodesMasquees;
    }

    /**
     * Methode qui permet de maquer une methode en l'ajoutant au set des methodes masquees
     * @param m MethodeUML
     */
    public void masquerMethode(MethodeUML m){
        this.methodesMasquees.add(m);
    }

    /**
     * Methode qui permet de supprimer une methode des methodes masquees
     * @param m MethodeUML
     */
    public void afficherMethode(MethodeUML m){
        this.methodesMasquees.remove(m);
    }

    /**
     * Methode qui permet de savoir si une methode est visible ou non
     * @param m MethodeUML
     * @return boolean true = visible
     */
    public boolean estMethodeVisible(MethodeUML m) {
        return !this.methodesMasquees.contains(m);
    }

}
