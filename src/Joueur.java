import java.util.Set;

public class Joueur {
    private final int id;
    private Case currentCase;
    private final Plateau plateau;
    private final String nomJoueur;
    private final int [] nbCleArtefact;
    private final boolean [] possedeArtefact;
    private final Role role;

    public Joueur(String nomJoueur, int id, Case currentCase, Plateau plateau) {
        this.nomJoueur = nomJoueur;
        this.id = id;
        this.role = Role.values()[id];
        this.plateau=plateau;
        this.currentCase = currentCase;
        this.nbCleArtefact = new int [Artefact.values().length];
        this.possedeArtefact = new boolean [Artefact.values().length];
    }

    @Override
    public String toString(){
        return nomJoueur;
    }

    public String getRole(){
        return role.toString();
    }

    public void prendCle(Artefact a){
        nbCleArtefact[a.ordinal()]++;
    }

    public int getNbCleArtefact(Artefact artefact) {
        return nbCleArtefact[artefact.ordinal()];
    }

    public boolean hasArtefact(Artefact artefact) {
        return possedeArtefact[artefact.ordinal()];
    }

    private boolean peutPrendreArtefact() {
        /* Pour que le Joueur puisse récupérer un artefact, il faut que sa case actuelle soit un temple qui contient un artefact,
         * qu'il ait assez de clé pour cet artefact et qu'il ne possède pas deja l'artefact. */
        if(currentCase instanceof CaseTemple temple) {
            Artefact artefact = temple.getArtefact();
            return temple.containsArtefact() && getNbCleArtefact(artefact) >= plateau.getNbCleNecessaires() && !hasArtefact(artefact);
        }
        return false;
    }

    public boolean prendArtefactCase(){
        if(peutPrendreArtefact() && currentCase instanceof CaseTemple temple){
            int codeArtefact = temple.getArtefact().ordinal();
            nbCleArtefact[codeArtefact]-=plateau.getNbCleNecessaires();
            possedeArtefact[codeArtefact] = true;
            temple.removeArtefact();
            return true;
        }
        return false;
    }

    public boolean isBloque(){
        switch(role){
            case Pilote :
                return plateau.getCasesNonSubmerges().isEmpty();
            case Ingenieur, Plongeur :
                return !joueurPeutSeDeplacerDans(getCurrentCase().getEnsVoisines());
            case Explorateur :
                return !joueurPeutSeDeplacerDans(getCurrentCase().getEnsVoisinesDiagonales());
        }
        return false;
    }

    private boolean joueurPeutSeDeplacerDans(Set<Case> cases){
        for(Case c : cases){
            if(peutSeDeplacer(c)){
                return true;
            }
        }
        return false;
    }

    public boolean peutSeDeplacer(Case c){
        switch(role){
            case Pilote :
                return !c.isSubmerge()&&c!=currentCase;
            case Ingenieur :
                return getCurrentCase().getEnsVoisines().contains(c)&&!c.isSubmerge();
            case Explorateur :
                return getCurrentCase().getEnsVoisinesDiagonales().contains(c)&&!c.isSubmerge();
            case Plongeur :
                return getCurrentCase().getEnsVoisines().contains(c);
        }
        return false;
    }

    public boolean deplaceJoueur(Case c){
        if(peutSeDeplacer(c)){
            deplace(c);
            return true;
        }
        return false;
    }

    private void deplace(Case c){
        currentCase.removeJoueur(this);
        c.addJoueur(this);
        this.currentCase = c;
    }

    public boolean peutAssecher(Case c){
        switch(role){
            case Pilote, Plongeur :
                Set<Case> voisines = getCurrentCase().getEnsVoisines();
                return (c==currentCase||voisines.contains(c))&&c.isInnonde();
            case Ingenieur :
                return c.isInnonde();
            case Explorateur :
                Set<Case> voisinesDiagonales = getCurrentCase().getEnsVoisinesDiagonales();
                return (c==currentCase||voisinesDiagonales.contains(c))&&c.isInnonde();
        }
        return false;
    }

    public boolean joueurAsseche(Case c){
        if(peutAssecher(c)){
            asseche(c);
            return true;
        }
        return false;
    }

    private void asseche(Case c){
        c.assecheCase();
    }

    public int getId(){
        return id;
    }

    public Case getCurrentCase(){
        return currentCase;
    }
}

enum Role {
    Pilote, Ingenieur, Explorateur, Plongeur
}

