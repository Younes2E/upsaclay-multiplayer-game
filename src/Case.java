import java.util.HashSet;
import java.util.Set;


public abstract class Case {
    /* Attributs */
    private int lig, col;
    private final Plateau plateau;
    private int niveauEau;
    private final Set<Joueur> joueursCase;

    /* Constructeurs */
    public Case(Plateau plateau){
        this.plateau = plateau;
        this.joueursCase = new HashSet<>();
        this.niveauEau = 0;

    }
    public Case(int lig, int col, Plateau plateau) {
        this(plateau);
        this.lig = lig;
        this.col = col;

    }
    public Case (int lig, int col, Plateau plateau, int niveauEau) {
        this(lig ,col, plateau);
        this.niveauEau = niveauEau;
    }

    /* Getters */
    public int getLig(){
        return lig;
    }
    public int getCol(){
        return col;
    }
    public Set<Joueur> getJoueursCase(){
        return joueursCase;
    }

    /* Setters */
    public void setCoord(int lig, int col){
        this.lig = lig;
        this.col = col;

    }


    public HashSet<Case> getEnsVoisines(){
        HashSet<Case> voisines = new HashSet<>();
        if(lig>0){
            Case c = plateau.getCase(lig-1,col);
                voisines.add(c);
        }
        if(lig<Plateau.TAILLE_PLATEAU-1){
            Case c = plateau.getCase(lig+1,col);
                voisines.add(c);
        }
        if(col>0){
            Case c =plateau.getCase(lig,col-1);
                voisines.add(c);
        }
        if(col<Plateau.TAILLE_PLATEAU-1){
            Case c =plateau.getCase(lig,col+1);
                voisines.add(c);
        }
        return voisines;
    }

    public HashSet<Case> getEnsVoisinesDiagonales(){
        HashSet<Case> voisines = getEnsVoisines();
        if(lig>0&&col>0){
            Case c = plateau.getCase(lig-1,col-1);
            voisines.add(c);
        }
        if(lig<Plateau.TAILLE_PLATEAU-1&&col<Plateau.TAILLE_PLATEAU-1){
            Case c = plateau.getCase(lig+1,col+1);
            voisines.add(c);
        }
        if(lig>0&&col<Plateau.TAILLE_PLATEAU-1) {
            Case c = plateau.getCase(lig - 1, col + 1);
            voisines.add(c);
        }
        if(lig<Plateau.TAILLE_PLATEAU-1&&col>0){
            Case c = plateau.getCase(lig+1,col-1);
            voisines.add(c);
        }
        return voisines;
    }

    public boolean isNormal(){
        return niveauEau == 0;
    }
    public boolean isSubmerge(){
        return niveauEau >= Plateau.LIMIT_SUBMERGER;
    }
    public boolean isInnonde(){
        return niveauEau>0 && niveauEau < Plateau.LIMIT_SUBMERGER;
    }
    public int getNbJoueur(){
        return joueursCase.size();
    }

    public void addJoueur(Joueur j) {
        joueursCase.add(j);
    }
    public void removeJoueur(Joueur j) {
        joueursCase.remove(j);
    }
    public void innondeCase() {
        niveauEau++;
    }
    public void assecheCase() {
        niveauEau=0;
    }

    /* Fonctions d'affichages dans le terminal (utilisées lors du deboggage) */
    @Override
    public String toString() {
        if(!isSubmerge()){
            return nom() + " "+lig + ", " + col;
        }else{
            return "Ocean";
        }
    }
    abstract String nom();
}
