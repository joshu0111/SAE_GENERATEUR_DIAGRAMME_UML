package observateur;

public interface Sujet {
    /**
     * Methode qui permet d'ajouter un observateur d'un sujet
     * @param o Observateur
     */
    public void ajouterObservateur(Observateur o);

    /**
     * Methode qui permet de supprimer un observateur d'un sujet
     * @param o Observateur
     */
    public void supprimerObservateur(Observateur o);

    /**
     * Methode qui permet d'actualiser les observateurs du sujet
     */
    public void notifierObservateurs();
}
