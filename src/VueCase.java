import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;

public class VueCase extends JPanel implements MouseListener {
    private final Case casePlateau;
    private final Textures textures;
    private final ControleurPlateau controleur;

    public static final int TAILLE_CASE =90;
    public static final int JOUEUR_SIZE = 30;
    public static final int TAILLE_ARTEFACT = 35;
    public boolean surligne;

    public VueCase(Case c, Textures textures, ControleurPlateau controleur) {
        this.casePlateau=c;
        this.controleur=controleur;
        this.textures=textures;
        surligne=false;
        this.addMouseListener(this);
        setOpaque(false);
        setPreferredSize(new Dimension(TAILLE_CASE,TAILLE_CASE));
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        if(casePlateau instanceof CaseTemple temple){
            paintTemple(g,temple);
        }
        if(casePlateau instanceof CaseHeliport heliport){
            paintHeliport(g,heliport);
        }
        if(casePlateau instanceof CaseOrdinaire ordinaire){
            paintOrdinaire(g,ordinaire);
        }

        if(surligne && controleur.joueurPeutFaireAction(casePlateau)){
            int idJoueur = controleur.getCurrentJoueur().getId();
            g.drawImage(textures.getImgSurligneCase(idJoueur) ,0,0, getWidth(), getHeight(),this);
        }

        for (Joueur J : casePlateau.getJoueursCase()) {
            double valX=(1/4.0) + (J.getId()%2) * (1/2.0);
            double valY=(1/4.0) + (J.getId()/2) * (1/2.0);
            int xJ = (int) (valX*getWidth() - JOUEUR_SIZE/2.0);
            int yJ = (int) (valY*getHeight() - JOUEUR_SIZE/2.0);
            g.drawImage(textures.getImgJoueur(J.getId()), xJ, yJ, JOUEUR_SIZE, JOUEUR_SIZE,this);

        }
    }
    public void paintHeliport(Graphics g, CaseHeliport c){
        if(c.isInnonde()){
            g.drawImage(textures.getImgHeliport(1),0,0, getWidth(), getHeight(),this);
        }else if(c.isNormal()){
            g.drawImage(textures.getImgHeliport(0),0,0, getWidth(), getHeight(),this);
        }else{
            g.drawImage(textures.getImgHeliport(2),0,0, getWidth(), getHeight(),this);
        }
    }

    public void paintTemple(Graphics g, CaseTemple temple){
        if(temple.isInnonde()){
            g.drawImage(textures.getImgTemple(1),0,0, getWidth(), getHeight(),this);
        }else if(temple.isNormal()){
            g.drawImage(textures.getImgTemple(0),0,0, getWidth(), getHeight(),this);
        }else{
            g.drawImage(textures.getImgTemple(2),0,0, getWidth(), getHeight(),this);
        }
        if(temple.containsArtefact()){
            int coordMilieuX = (getWidth() - TAILLE_ARTEFACT)/2;
            int coordMilieuY = (getHeight() - TAILLE_ARTEFACT)/2;
            g.drawImage(textures.getImgArtefact(temple.getArtefact().ordinal()), coordMilieuX, coordMilieuY, TAILLE_ARTEFACT, TAILLE_ARTEFACT, this);
        }
    }

    public void paintOrdinaire(Graphics g, CaseOrdinaire c){
        if(c.isInnonde()){
            g.drawImage(textures.getImgCasesOrdinaire(1) ,0,0, getWidth(), getHeight(),this);
        }else if(c.isNormal()){
            g.drawImage(textures.getImgCasesOrdinaire(0),0,0, getWidth(), getHeight(),this);
        }else{
            g.drawImage(textures.getImgCasesOrdinaire(2),0,0, getWidth(), getHeight(),this);
        }
    }


    @Override
    public void mouseClicked(MouseEvent e) {
        controleur.actionJoueur(casePlateau);
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        surligne=true;
        repaint();
    }

    @Override
    public void mouseExited(MouseEvent e) {
        surligne=false;
        repaint();
    }
}
