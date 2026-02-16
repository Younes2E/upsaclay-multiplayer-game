import javax.swing.*;
import java.awt.*;

public class VueInformation extends JPanel {
    private final ControleurPlateau controleur;
    private final Textures textures;

    public static final int HEIGHT= 170;
    public static final int SIZE_CLE = 35;
    public static final int GAP_CLE = 5;


    public VueInformation(ControleurPlateau controleur, Textures textures) {
        this.textures = textures;
        this.controleur = controleur;
        setFont(textures.getFont());
        setPreferredSize(new Dimension(0,HEIGHT));
    }


    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Joueur joueur = controleur.getCurrentJoueur();
        g.drawImage(textures.getImgBackgroundInformation(), 0, 0, getWidth(), getHeight(), this);

        if(controleur.gameOver()){return;}
        int imgSize = (int)(HEIGHT*0.6);
        g.drawImage(textures.getImgJoueur(joueur.getId()),(HEIGHT-imgSize)/2,(HEIGHT-imgSize)/2+6,imgSize,imgSize,this);

        g.setColor(Color.WHITE);
        FontMetrics metrics = g.getFontMetrics(getFont());
        String nomJoueur = joueur.getRole();
        g.drawString(nomJoueur,(HEIGHT-metrics.stringWidth(nomJoueur))/2,metrics.getHeight()-5);
        String roleJoueur = joueur.toString();
        g.drawString(roleJoueur,(HEIGHT-metrics.stringWidth(roleJoueur))/2,metrics.getHeight()*2-10);

        String actionsRest = controleur.getActionsRestantes()+" action(s)";
        g.drawString(actionsRest,(HEIGHT-metrics.stringWidth(actionsRest))/2,HEIGHT-metrics.getHeight()/2);

        Artefact[] artefacts = Artefact.values();
        for(int i = 0; i< artefacts.length; i++){
            Artefact artefact = artefacts[i];
            int yArtefact = i*(SIZE_CLE+GAP_CLE)+(HEIGHT-(artefacts.length*(SIZE_CLE+GAP_CLE)-GAP_CLE))/2;

            if(joueur.hasArtefact(artefact)){
                g.drawImage(textures.getImgArtefact(artefact.ordinal()),HEIGHT,yArtefact,SIZE_CLE,SIZE_CLE,this);
            }else{
                g.drawImage(textures.getImgArtefact(artefacts.length),HEIGHT,yArtefact,SIZE_CLE,SIZE_CLE,this);
            }

            for(int j = 1; j<=controleur.plateau.getNbCleNecessaires(); j++){
                int xArtefact=HEIGHT+(SIZE_CLE+GAP_CLE)*j;
                if(j<=joueur.getNbCleArtefact(artefact)){
                    g.drawImage(textures.getImgCleArtefact(artefact.ordinal()),xArtefact,yArtefact,SIZE_CLE,SIZE_CLE,this);
                }else{
                    g.drawImage(textures.getImgCleArtefact(artefacts.length),xArtefact,yArtefact,SIZE_CLE,SIZE_CLE,this);
                }
            }
            int nbCleSup = joueur.getNbCleArtefact(artefact)-controleur.plateau.getNbCleNecessaires();
            if(nbCleSup>0){
                g.drawString("+"+nbCleSup,HEIGHT+(SIZE_CLE+GAP_CLE)*(1+controleur.plateau.getNbCleNecessaires()),yArtefact + SIZE_CLE/2);
            }
        }
    }
}
