import static java.lang.Math.min;
import java.util.*;
public class Plateau extends Observable {

    /* Variable Globales du Modele */
    public static final int TAILLE_PLATEAU = 6;
    public static final int LIMIT_SUBMERGER = 2;
    public static final int NOMBRE_TEMPLE_ARTEFACT = 2;
    public static final Random RANDOM = new Random(2);


    private final Case [][] cases;
    private Case heliportSortie;
    private final ArrayList<Case> casesNonSubmerges;
    private final ArrayList<Joueur> joueurs;
    private final int nombreJoueur;
    private final int nbCleArtefact;
    private final int nbCaseInnondation;

    public Plateau(int nombreJoueur, String[] nomJoueurs, int difficulte) {
        this.cases = new Case[TAILLE_PLATEAU][TAILLE_PLATEAU];
        this.casesNonSubmerges = new ArrayList<>();
        this.joueurs = new ArrayList<>();
        this.nombreJoueur=nombreJoueur;
        this.nbCleArtefact = difficulte;
        this.nbCaseInnondation = Math.min(3,difficulte+1);

        /* Tests */
        assert(nombreJoueur == nomJoueurs.length);

        /* Initialisation des cases */
        ArrayList<Case>casesRestantes = this.initialiseCases();
        for(int i=0; i<TAILLE_PLATEAU; i++) {
            for(int j=0; j<TAILLE_PLATEAU; j++) {
                if( ((i==0||i==TAILLE_PLATEAU-1) && ((j==0)||(j==1)||(j==TAILLE_PLATEAU-2)||(j==TAILLE_PLATEAU-1))) || ((i==1||i==TAILLE_PLATEAU-2) && ((j==0)||(j==TAILLE_PLATEAU-1))) ) {
                    cases[i][j] = new CaseOrdinaire(i,j,this,Plateau.LIMIT_SUBMERGER);
                }else{
                    Case c = casesRestantes.remove(0);
                    c.setCoord(i,j);
                    cases[i][j] = c;
                    casesNonSubmerges.add(cases[i][j]);
                }
            }
        }
        /*  Initialisation des Joueurs  */
        for(int i=0; i<nombreJoueur; i++) {
            int r = RANDOM.nextInt(casesNonSubmerges.size());
            Case c = casesNonSubmerges.get(r);
            Joueur J = new Joueur(nomJoueurs[i], i, c, this);
            joueurs.add(J);
            c.addJoueur(J);
        }

    }


    /** Créé une liste contenant les Cases qui vont servir à initialiser le plateau.
     * @return ArrayList<Case> contenant (TAILLE_PLATEAU*TAILLE_PLATEAU) cases dont (Nombre d'artefacts * Nombre de temples par artefact) temples et un heliport.
     */
    private ArrayList<Case> initialiseCases(){
        /* Explication du code : On construit n cases sans leur donner de coordonnées i et j, car cette liste va être melangé
        * de manière random grâce à Collections.shuffle, on leur donnera des coordonnées plus tard au moment de les mettre dans
        * le tableau 'Case[][] cases'. On construit donc cette liste en mettant d'abord le nombre de Temples que l'on veut
        * puis le nombre d'héliports, ensuite, on remplit cette liste de case Ordinaire jusqu'à ce qu'on ait assez de cases.
        * */
        ArrayList<Case> casesNonSubmerges = new ArrayList<>();
        int nbCasesRestantes = TAILLE_PLATEAU*TAILLE_PLATEAU-12;
        //On fait soustrait 12, car ce sont les 3 cases des 4 coins qui sont submergés au debut de la partie : 4*3= 12.

        /* Création des temples */
        for(Artefact artefact : Artefact.values()) {
            for(int i=0; i<NOMBRE_TEMPLE_ARTEFACT; i++) {
                casesNonSubmerges.add(new CaseTemple(this, artefact));
                nbCasesRestantes--;
            }
        }
        /* Heliport qui sert de sortie pour le jeu */
        heliportSortie = new CaseHeliport(this);
        casesNonSubmerges.add(heliportSortie);
        nbCasesRestantes--;
        /* Remplissage avec des Cases Ordinaires */
        while(nbCasesRestantes>0){
            casesNonSubmerges.add(new CaseOrdinaire(this));
            nbCasesRestantes--;
        }
        /* Mélange de la liste */
        Collections.shuffle(casesNonSubmerges,RANDOM);
        return casesNonSubmerges;
    }

    public Case getCase(int i, int j) {
        return cases[i][j];
    }

    public Artefact donneCleJoueurRandom(int joueurId){
        if(RANDOM.nextInt(3)!=0){
            //2 chances sur 3 d'obtenir une clé
            Artefact [] artefacts = Artefact.values();
            Artefact artefact = artefacts[RANDOM.nextInt(artefacts.length)];
            joueurs.get(joueurId).prendCle(artefacts[RANDOM.nextInt(artefacts.length)]);
            return artefact;
        }
        return null;
    }

    /**
     * Innonde nbCaseInnondation Case non submergées du plateau de maniere Random. Si le nombre de cases non submergées < nbCaseInnondation,
     * alors toutes les cases non submergées sont innondées.
     */
    public void innondeCaseRandom(){
        /* Description : Innonde nbCaseInnondation Case non submergées du plateau de maniere Random. Si le nombre de cases non submergées < nbCaseInnondation,
         * alors toutes les cases non submergées sont innondées.
         * */
        List<Case> casesAInnonder = new ArrayList<>(casesNonSubmerges);
        int nbCaseAInnonder = min(nbCaseInnondation,casesAInnonder.size());
        for(int i = 0; i<nbCaseAInnonder; i++) {
            int r=RANDOM.nextInt(casesAInnonder.size());
            Case c = casesAInnonder.remove(r);
            c.innondeCase();
            if(c.isSubmerge()){
                casesNonSubmerges.remove(c);
            }
        }
        notifyObservers();
    }

    /* Les méthodes correspondantes aux actions d'un joueur renvoient un boolean qui indique si l'operation a pu etre realisé,
    * cela est utile dans le cadre du controleur afin de savoir si le joueur a utilisé une de ses actions
    *  */
    public boolean joueurPrendArtefact(int joueurId){
        boolean prendArtefact = joueurs.get(joueurId).prendArtefactCase();
        notifyObservers();
        return prendArtefact;
    }

    public boolean deplaceJoueurCase(int joueurId, Case destination){
        boolean deplacement = joueurs.get(joueurId).deplaceJoueur(destination);
        notifyObservers();
        return deplacement;
    }

    public boolean assecherCase(int joueurId, Case cible){
        boolean assechement = joueurs.get(joueurId).joueurAsseche(cible);
        notifyObservers();
        return assechement;
    }

    public int getNbCleNecessaires(){
        return nbCleArtefact;
    }


    public String phraseGameOver(){
        if(heliportSortie.isSubmerge()){
            return "L'heliport est submerge !";
        }
        for(Joueur j : joueurs){
            if(j.isBloque()){
                return j +" est bloque !";
            }
        }
        throw new IllegalStateException("Erreur de GameOver");
    }

    public boolean gameOver(){
        for(Joueur j : joueurs){
            if(j.isBloque()){
                return true;
            }
        }
        return heliportSortie.isSubmerge();
    }

    public boolean partieGagne(){
        boolean [] artefactPlateau = new boolean[Artefact.values().length];
        for(Joueur j : joueurs){
            for(Artefact a : Artefact.values()){
                artefactPlateau[a.ordinal()] |= j.hasArtefact(a);
            }
        }
        for(boolean b : artefactPlateau){
            if(!b){return false;}
        }
        return heliportSortie.getNbJoueur()==nombreJoueur;
    }

    public int getNbJoueurs(){
        return nombreJoueur;
    }


    public Joueur getJoueur(int joueurId){
        return joueurs.get(joueurId);
    }

    public ArrayList<Case> getCasesNonSubmerges(){
        return casesNonSubmerges;
    }

    public boolean equipeHasArtefact(Artefact artefact){
        for(Joueur j : joueurs){
            if(j.hasArtefact(artefact)){
                return true;
            }
        }
        return false;
    }
}
