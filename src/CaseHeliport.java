public class CaseHeliport extends Case {
    public CaseHeliport(int lig, int col, Plateau plateau) {
        super(lig,col,plateau);

    }
    public CaseHeliport(Plateau plateau) {
        super(plateau);
    }

    public String nom() {
        return "Heliport";
    }
}

