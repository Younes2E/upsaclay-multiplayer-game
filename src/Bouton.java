import javax.swing.*;
import java.awt.*;

public class Bouton extends JButton {
    private final Textures textures;
    private boolean appuye = false;

    public void setAppuye(boolean appuye) {
        this.appuye = appuye;
    }

    public Bouton(String nom, Textures textures, int width, int height) {
        super(nom);
        setFont(textures.getFontSaisie());
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setContentAreaFilled(false);
        Dimension dimensionBouton = new Dimension(width, height);
        setPreferredSize(dimensionBouton);
        setMaximumSize(dimensionBouton);
        setMinimumSize(dimensionBouton);
        this.textures = textures;
    }

    @Override
    public void paintComponent(Graphics g) {
        if(appuye){
            g.drawImage(textures.getImgBoutonAppuye(),0,0,getWidth(),getHeight(),this);
        }else{
            g.drawImage(textures.getImgBouton(),0,0,getWidth(),getHeight(),this);
        }
        super.paintComponent(g);
    }

}
