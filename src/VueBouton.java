import javax.swing.*;
import java.awt.*;

public class VueBouton extends JPanel {
    private final ControleurPlateau controleur;
    private final Bouton boutonAvancer,boutonAssecher;

    public VueBouton(ControleurPlateau controleur, Textures textures) {
        this.controleur = controleur;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        boutonAvancer = new Bouton("Avancer",textures,150,VueInformation.HEIGHT/4);
        boutonAvancer.addActionListener(e ->
            controleur.setAvancer()
        );
        this.add(boutonAvancer);

        boutonAssecher = new Bouton("Assecher",textures,150,VueInformation.HEIGHT/4);
        boutonAssecher.addActionListener(e ->
            controleur.setAssecher()
        );
        this.add(boutonAssecher);

        Bouton boutonPrendreArtefact = new Bouton("Prendre",textures,150,VueInformation.HEIGHT/4);
        boutonPrendreArtefact.addActionListener(e ->
                controleur.prendreArtefact()
        );
        this.add(boutonPrendreArtefact);

        Bouton boutonFinTour = new Bouton("Fin Tour",textures,150,VueInformation.HEIGHT/4);
        boutonFinTour.addActionListener(e ->
                controleur.finTour()
        );
        this.add(boutonFinTour);

        this.setFocusable(false);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        boutonAvancer.setAppuye(controleur.isAvancer());
        boutonAssecher.setAppuye(controleur.isAssecher());
    }
}


