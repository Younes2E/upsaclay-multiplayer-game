public class ControleurPlateau extends Observable{
    private static final int NB_ACTION_MAX = 3;
    public final Plateau plateau;
    private Actions actionJoueur;
    private int currentJoueur;
    private int actionsRestantes;
    private final int nbJoueur;
    private String phraseAction;

    public ControleurPlateau(Plateau plateau) {
        this.plateau = plateau;
        this.nbJoueur = plateau.getNbJoueurs();
        this.actionJoueur = Actions.Avancer;
        this.currentJoueur = 0;
        this.actionsRestantes = NB_ACTION_MAX;
        phraseAction = "Au tour de " + getCurrentJoueur().toString();

    }
    public boolean isAssecher() {
        return actionJoueur == Actions.Assecher;
    }
    public boolean isAvancer() {
        return actionJoueur == Actions.Avancer;
    }

    public void setAvancer(){
        actionJoueur = Actions.Avancer;
        notifyObservers();
    }
    public void setAssecher(){
        actionJoueur = Actions.Assecher;
        notifyObservers();
    }

    private void joueurSuivant(){
        currentJoueur=(currentJoueur+1)%nbJoueur;
        notifyObservers();
    }

    private void tourSuivant(){
        this.joueurSuivant();
        actionsRestantes = NB_ACTION_MAX;
    }

    public void finTour(){
        if(!(gameOver()|| plateau.partieGagne())) {
            plateau.innondeCaseRandom();
            Artefact artefact = plateau.donneCleJoueurRandom(currentJoueur);
            if(artefact != null) {
                phraseAction = getCurrentJoueur().toString() + " a recupere une cle de " + artefact.toString();
            }else{
                phraseAction = getCurrentJoueur().toString() + " n'a rien recupere";
            }
            this.tourSuivant();
        }
        notifyObservers();
    }

    public Joueur getCurrentJoueur(){
        return plateau.getJoueur(currentJoueur);
    }


    public void actionJoueur(Case cible){
        if(!(gameOver()|| plateau.partieGagne())) {
            switch (actionJoueur) {
                case Avancer:
                    deplaceJoueur(cible);
                    break;
                case Assecher:
                    assecherCase(cible);
                    break;
                default:break;
            }
        }
    }

    public void assecherCase(Case cible){
        if(actionsRestantes>0){
            if(plateau.assecherCase(currentJoueur, cible)){
                actionsRestantes--;
                phraseAction = getCurrentJoueur().toString() + " a asseche " + cible.toString();
            }
        }
        notifyObservers();
    }

    public void deplaceJoueur(Case destination){
        if(actionsRestantes>0){
            if(plateau.deplaceJoueurCase(currentJoueur, destination)){
                actionsRestantes--;
                phraseAction = getCurrentJoueur().toString() + " s'est deplace vers " + destination.toString();
            }
        }
        notifyObservers();
    }

    public void prendreArtefact() {
        if(actionsRestantes>0&&!(gameOver()|| plateau.partieGagne())) {
            if(plateau.joueurPrendArtefact(currentJoueur)) {
                actionsRestantes--;
                CaseTemple temple = (CaseTemple) getCurrentJoueur().getCurrentCase();
                phraseAction = getCurrentJoueur().toString() + " a pris l'artefact " + temple.getArtefact().toString();
            }
        }
        notifyObservers();
    }

    public boolean joueurPeutFaireAction(Case cible){
        switch (actionJoueur){
            case Avancer:
                return actionsRestantes>0 && getCurrentJoueur().peutSeDeplacer(cible);
            case Assecher:
                return actionsRestantes>0 && getCurrentJoueur().peutAssecher(cible);
            default:
                throw new IllegalArgumentException("actionJoueur invalide");
        }
    }

    public boolean gameOver(){
        return plateau.gameOver();
    }

    public int getActionsRestantes(){
        return actionsRestantes;
    }

    public String getPhraseAction(){
        return phraseAction;
    }

}

enum Actions{
    Assecher, Avancer
}