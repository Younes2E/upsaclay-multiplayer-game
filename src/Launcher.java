import javax.swing.*;
import java.awt.*;

public class Launcher {
    private final JFrame frame;
    public Launcher() {
        this.frame = new JFrame();
        Textures textures = new Textures();
        VueLauncher vueLauncher = new VueLauncher(textures,this);
        frame.add(vueLauncher);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void dispose(){
        frame.dispose();
    }

    public static void main(String[] args) {
        Launcher launcher = new Launcher();
    }
}

class VueLauncher extends JPanel {
    private final Textures textures;
    private NombreJoueurs nbJoueurs;
    private Difficulte difficulte;
    private final Launcher launcher;

    private final JPanel saisieNom, boutonsDifficultePanel, boutonsNbJoueurPanel;
    private Bouton boutonStart;
    private final Bouton bouton2, bouton3, bouton4, boutonFacile, boutonMoyen, boutonDifficile;
    private ZoneSaisie [] inputNomsJoueurs;

    private int tailleChampSaisie;
    private final int GAP = 10;
    private final int TAILLE_CHAMP = 40;
    private final int HEIGHT_BOUTON = 70;
    private final int WIDTH_BOUTON = 180;
    private final int HEIGHT = 750;
    private final int WIDTH,xDebut,xFin;

    public VueLauncher(Textures textures, Launcher launcher) {
        this.textures = textures;
        this.launcher = launcher;
        this.nbJoueurs = NombreJoueurs.Deux;
        this.difficulte = Difficulte.Facile;
        this.WIDTH = (int)(HEIGHT/1.5);
        this.xDebut = WIDTH/13;
        this.xFin = WIDTH*11/13;

        this.setLayout(null);
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        boutonsNbJoueurPanel = new JPanel();
        boutonsNbJoueurPanel.setOpaque(false);
        boutonsNbJoueurPanel.setLayout(new GridLayout(1,0,GAP,GAP));

        bouton2 = new Bouton("2P", textures, WIDTH_BOUTON, HEIGHT_BOUTON);
        boutonsNbJoueurPanel.add(bouton2);

        bouton3 = new Bouton("3P", textures, WIDTH_BOUTON, HEIGHT_BOUTON);
        boutonsNbJoueurPanel.add(bouton3);

        bouton4 = new Bouton("4P", textures, WIDTH_BOUTON, HEIGHT_BOUTON);
        boutonsNbJoueurPanel.add(bouton4);

        boutonsNbJoueurPanel.setBounds(xDebut, (int)(HEIGHT/2.5), xFin, HEIGHT_BOUTON);
        this.add(boutonsNbJoueurPanel);



        this.saisieNom = new JPanel();
        this.saisieNom.setLayout(new GridLayout(0,1,GAP,GAP));
        this.saisieNom.setOpaque(false);
        tailleChampSaisie = nbJoueurs.getNombre()*(TAILLE_CHAMP+GAP)-GAP;
        this.add(saisieNom);
        creerChampSaisie(nbJoueurs);

        bouton2.addActionListener(e->{
            nbJoueurs = NombreJoueurs.Deux;
            creerChampSaisie(nbJoueurs);
            repaint();
        });

        bouton3.addActionListener(e->{
            nbJoueurs = NombreJoueurs.Trois;
            creerChampSaisie(nbJoueurs);
            repaint();
        });

        bouton4.addActionListener(e->{
            nbJoueurs = NombreJoueurs.Quatre;
            creerChampSaisie(nbJoueurs);
            repaint();
        });

        boutonsDifficultePanel = new JPanel();
        boutonsDifficultePanel.setOpaque(false);
        boutonsDifficultePanel.setLayout(new GridLayout(1,0,GAP,GAP));

        boutonFacile = new Bouton("Facile", textures, WIDTH_BOUTON, HEIGHT_BOUTON);
        boutonsDifficultePanel.add(boutonFacile);

        boutonMoyen = new Bouton("Moyen", textures, WIDTH_BOUTON, HEIGHT_BOUTON);
        boutonsDifficultePanel.add(boutonMoyen);

        boutonDifficile = new Bouton("Difficile", textures, WIDTH_BOUTON, HEIGHT_BOUTON);
        boutonsDifficultePanel.add(boutonDifficile);


        boutonsDifficultePanel.setBounds(xDebut, (int)(HEIGHT/2.5)+HEIGHT_BOUTON+2*GAP+tailleChampSaisie, xFin, HEIGHT_BOUTON);
        this.add(boutonsDifficultePanel);


        boutonFacile.addActionListener(e->{
            difficulte=Difficulte.Facile;
            repaint();
        });

        boutonMoyen.addActionListener(e->{
            difficulte=Difficulte.Moyen;
            repaint();
        });

        boutonDifficile.addActionListener(e->{
            difficulte=Difficulte.Difficile;
            repaint();
        });

        boutonStart = new Bouton("START", textures, WIDTH_BOUTON, HEIGHT_BOUTON);
        boutonStart.addActionListener((e)-> {
            String [] nomsJoueurs = new String[nbJoueurs.getNombre()];
            /* On vérifie si toutes les zones de saisie ont été remplies */
            boolean champsRemplis = true;
            for(int i =0;i<nbJoueurs.getNombre();i++){
                nomsJoueurs[i] = inputNomsJoueurs[i].getText();
                if(nomsJoueurs[i].length()==0){
                    champsRemplis = false;
                }
            }
            /* Si tous les joueurs ont des noms alors on lance le jeu, une fenêtre d'erreur s'affiche sinon */
            if(champsRemplis){
                new Jeu(nbJoueurs.getNombre(), nomsJoueurs,difficulte.getNombre(),textures);
                launcher.dispose();
            }else{
                JOptionPane.showMessageDialog(this,
                        "Veuillez entrer un nom pour chaque joueur",
                        "Champs manquants",
                        JOptionPane.WARNING_MESSAGE);
            }
        });

        boutonStart.setBounds((WIDTH-HEIGHT/6)/2,(int)(HEIGHT/2.5)+HEIGHT_BOUTON+3*GAP+tailleChampSaisie+HEIGHT_BOUTON,HEIGHT/6, HEIGHT_BOUTON);
        this.add(boutonStart);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(textures.getImgBackgroundLauncher(), 0, 0, getWidth(), getHeight(), null);

        bouton2.setAppuye(nbJoueurs==NombreJoueurs.Deux);
        bouton3.setAppuye(nbJoueurs==NombreJoueurs.Trois);
        bouton4.setAppuye(nbJoueurs==NombreJoueurs.Quatre);

        boutonFacile.setAppuye(difficulte==Difficulte.Facile);
        boutonMoyen.setAppuye(difficulte==Difficulte.Moyen);
        boutonDifficile.setAppuye(difficulte==Difficulte.Difficile);

        boutonsDifficultePanel.setBounds(xDebut, (int)(HEIGHT/2.5)+HEIGHT_BOUTON+2*GAP+tailleChampSaisie, xFin, 70);
        boutonStart.setBounds((WIDTH-HEIGHT/6)/2,(int)(HEIGHT/2.5)+HEIGHT_BOUTON+3*GAP+tailleChampSaisie+HEIGHT_BOUTON,HEIGHT/6, HEIGHT_BOUTON);
    }

    public void creerChampSaisie(NombreJoueurs nbJoueurs){
        int nb = nbJoueurs.getNombre();
        inputNomsJoueurs= new ZoneSaisie[nb];
        saisieNom.removeAll();
        for(int i =0;i<nb;i++){
            ZoneSaisie inputNom = new ZoneSaisie(20, textures);
            saisieNom.add(inputNom);
            inputNomsJoueurs[i] = inputNom;
        }
        tailleChampSaisie = nbJoueurs.getNombre()*(TAILLE_CHAMP+GAP)-GAP;
        saisieNom.setBounds(xDebut, (int)(HEIGHT/2.5)+HEIGHT_BOUTON+GAP, xFin, tailleChampSaisie);
        revalidate();
        repaint();
    }
}

enum NombreJoueurs{
    Deux, Trois, Quatre;
    public int getNombre(){
        switch (this){
            case Deux: return 2;
            case Trois: return 3;
            case Quatre: return 4;
            default: throw new IllegalArgumentException("nbJoueurs invalide");
        }
    }
}
enum Difficulte {
    Facile, Moyen, Difficile;
    public int getNombre(){
        switch (this){
            case Facile: return 1;
            case Moyen: return 2;
            case Difficile: return 3;
            default: throw new IllegalArgumentException("nbJoueurs invalide");
        }
    }
}

class ZoneSaisie extends JTextField{
    private Textures textures;
    public ZoneSaisie(int c, Textures textures){
        super(c);
        setFont(textures.getFontSaisie());
        setHorizontalAlignment(JTextField.CENTER);
        setForeground(new Color(62,64,30));
        this.textures = textures;
        setOpaque(false);
    }

    @Override
    public void paintComponent(Graphics g) {
        g.drawImage(textures.getImgSaisie(), 0, 0, getWidth(), getHeight(), null);
        super.paintComponent(g);
    }

}
