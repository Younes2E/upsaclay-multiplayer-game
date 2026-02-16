import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class VueEquipe extends JPanel implements Observer {
    private final Plateau plateau;
    private final ControleurPlateau controleur;
    private final Textures textures;
    public VueEquipe(Plateau plateau, ControleurPlateau controleur, Textures textures) {
        this.plateau = plateau;
        this.controleur = controleur;
        this.textures = textures;
        controleur.addObserver(this);
        setFont(textures.getFontSaisie().deriveFont((float)20));
        setPreferredSize(new Dimension(0,30));
    }

    @Override
    public void update(){
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(textures.getImgSaisie(),0,0,getWidth(),getHeight(),this);
        FontMetrics metrics = g.getFontMetrics();
        g.setColor(new Color(62,64,30));
        g.drawString(controleur.getPhraseAction(),(getWidth()-metrics.stringWidth(controleur.getPhraseAction()))/2,getHeight()/2+10);
    }
}
