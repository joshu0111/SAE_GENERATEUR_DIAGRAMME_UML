package modele;

import java.util.HashMap;
import java.util.Map;
import javafx.geometry.Point2D;

public class ConfigurationAffichage {

    private Map<ClasseUML, EtatAffichageClasse> etats;

    public ConfigurationAffichage() {
        this.etats = new HashMap<>();
    }

    public void initialiserClasse(ClasseUML c) {
        if (!etats.containsKey(c)) {
            etats.put(c, new EtatAffichageClasse());
        }
    }

    public EtatAffichageClasse getEtat(ClasseUML c) {
        initialiserClasse(c);
        return etats.get(c);
    }

    public void deplacerClasse(ClasseUML c, double x, double y) {
        getEtat(c).setPosition(new Point2D(x, y));
    }

    public void basculerClasse(ClasseUML c) {
        EtatAffichageClasse etat = getEtat(c);
        etat.setVisible(!etat.isVisible());
    }

    public void basculerMethode(ClasseUML c, MethodeUML m) {
        EtatAffichageClasse etat = getEtat(c);

        if (etat.estMethodeVisible(m)) {
            etat.masquerMethode(m);
        } else {
            etat.afficherMethode(m);
        }
    }

    public void basculerParent(ClasseUML c) {
        EtatAffichageClasse etat = getEtat(c);
        etat.setParentVisible(!etat.isParentVisible());
    }

    public void basculerInterfaces(ClasseUML c) {
        EtatAffichageClasse etat = getEtat(c);
        etat.setInterfacesVisible(!etat.isInterfacesVisible());
    }

    public Point2D getPosition(ClasseUML c) {
        return getEtat(c).getPosition();
    }

    public boolean estClasseVisible(ClasseUML c) {
        return getEtat(c).isVisible();
    }

    public boolean estMethodeVisible(ClasseUML c, MethodeUML m) {
        return getEtat(c).estMethodeVisible(m);
    }

    public boolean estParentVisible(ClasseUML c) {
        return getEtat(c).isParentVisible();
    }

    public boolean estInterfaceVisible(ClasseUML c) {
        return getEtat(c).isInterfacesVisible();
    }

    public boolean estRelationVisible(RelationUML r) {

        if (!estClasseVisible(r.getSource())
                || !estClasseVisible(r.getCible())) {
            return false;
        }

        switch (r.getType()) {

            case HERITAGE:
                return estParentVisible(r.getSource());

            case IMPLEMENTATION:
                return estInterfaceVisible(r.getSource());

            default:
                return true;
        }
    }
}