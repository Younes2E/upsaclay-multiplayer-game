import java.awt.*;
import javax.swing.JPanel;

public class VuePlateau extends JPanel implements Observer {
    public static final int CASE_GAP = 10;

    private final Plateau plateau;
    private final Textures textures;

    public void update(){
        if(plateau.gameOver()||plateau.partieGagne()){
            removeAll();
        }
        repaint();

    }

    public VuePlateau(Plateau plateau, ControleurPlateau controleur, Textures textures) {
        this.plateau = plateau;
        this.textures=textures;
        setFont(textures.getFontSaisie().deriveFont((float) 40));
        setLayout(new GridLayout(Plateau.TAILLE_PLATEAU,Plateau.TAILLE_PLATEAU,CASE_GAP,CASE_GAP));
        setOpaque(false);
        for(int i =0;i<Plateau.TAILLE_PLATEAU;i++){
            for(int j=0;j<Plateau.TAILLE_PLATEAU;j++){
                VueCase vueCase = new VueCase(plateau.getCase(i,j),textures,controleur);
                this.add(vueCase);
            }
        }
        plateau.addObserver(this);

    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if(plateau.gameOver()){
            g.drawImage(textures.getImgBackgroundPlateau(),0,0,getWidth(),getHeight(),null);
            FontMetrics metrics = g.getFontMetrics();
            g.setColor(new Color(62,64,30));
            String gameOver = "Game Over";
            g.drawString(gameOver,(getWidth()-metrics.stringWidth(gameOver))/2,(getHeight()-metrics.getHeight())/2);
            String phrase = plateau.phraseGameOver();
            g.drawString(phrase,(getWidth()-metrics.stringWidth(phrase))/2,(getHeight()-metrics.getHeight())/2+50);

        }else if(plateau.partieGagne()){
            g.drawImage(textures.getImgBackgroundPlateau(),0,0,getWidth(),getHeight(),null);

            FontMetrics metrics = g.getFontMetrics();
            g.setColor(new Color(62,64,30));
            String gameOver = "Bravo, vous avez Gagne !";
            g.drawString(gameOver,(getWidth()-metrics.stringWidth(gameOver))/2,(getHeight()-metrics.getHeight())/2);
        }
    }
}
