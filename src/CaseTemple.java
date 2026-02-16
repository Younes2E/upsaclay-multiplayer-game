public class CaseTemple extends Case {
    private final Artefact artefact;
    private boolean hasArtefact;

    public CaseTemple(Plateau plateau, Artefact artefact) {
        super(plateau);
        this.artefact = artefact;
        hasArtefact=true;
    }
    public CaseTemple(int lig, int col, Plateau plateau, Artefact artefact) {
        super(lig,col,plateau);
        this.artefact = artefact;
        hasArtefact=true;

    }
    public Artefact getArtefact() {
        return artefact;
    }
    public boolean containsArtefact() {
        return hasArtefact;
    }

    public void removeArtefact(){
        hasArtefact=false;
    }
    public void innondeCase() {
        super.innondeCase();
        if(isSubmerge()){
            hasArtefact=false;
        }
    }

    public String nom() {
        return "Temple "+artefact.toString();
    }
}
