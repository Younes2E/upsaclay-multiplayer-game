import javax.swing.*;
import java.awt.*;

public class Jeu {
    public Jeu (int nombreJoueur, String[] nomJoueurs, int difficulte, Textures textures) {
        //Modele<
        Plateau plateau = new Plateau(nombreJoueur,nomJoueurs, difficulte);
        //Controleur
        ControleurPlateau controleurPlateau = new ControleurPlateau(plateau);
        //Vue
        VuePlateau vuePlateau = new VuePlateau(plateau, controleurPlateau, textures);
        VueEquipe vueEquipe = new VueEquipe(plateau, controleurPlateau, textures);
        VueCommande vueCommande = new VueCommande(plateau, controleurPlateau, textures);

        JFrame frame = new JFrame("L'ile interdite");
        //frame.setLayout(new BoxLayout(frame,BoxLayout.Y_AXIS));

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.add(vuePlateau);
        panel.add(vueEquipe);
        panel.add(vueCommande);

        frame.add(panel);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
