import javax.swing.*;

public class VueCommande extends JPanel implements Observer {
    public VueCommande(Plateau plateau, ControleurPlateau controleurPlateau, Textures textures) {
        VueInformation vueInformation = new VueInformation(controleurPlateau,textures);
        VueBouton vueBouton = new VueBouton(controleurPlateau,textures);
        setLayout(new BoxLayout(this,BoxLayout.X_AXIS));
        this.add(vueInformation);
        this.add(vueBouton);
        controleurPlateau.addObserver(this);
    }
    @Override
    public void update() {
        repaint();
    }
}
