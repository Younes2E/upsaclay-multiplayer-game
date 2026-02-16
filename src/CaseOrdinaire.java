public class CaseOrdinaire extends Case {
    public CaseOrdinaire(int lig, int col, Plateau plateau) {
        super(lig, col, plateau);
    }
    public CaseOrdinaire(Plateau plateau) {
        super(plateau);
    }
    public CaseOrdinaire(int lig, int col, Plateau plateau, int niveauEau) {
        super(lig, col, plateau, niveauEau);
    }

    public String nom() {
        return "Sable";
    }
}