import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Textures {
    private final Image[] imgJoueurs ;
    private final Image[] imgArtefacts ;
    private final Image[] imgCasesOrdinaire;
    private final Image[] imgHeliport;
    private final Image[] imgTemple;
    private final Image[] imgCleArtefacts ;
    private Image imgBackgroundInformation;
    private final Image[] imgSurligneCase;
    private Image imgBouton;
    private Image imgBoutonAppuye;
    private Image imgBackgroundLauncher;
    private Image imgSaisie;
    private Font font, fontSaisie;
    private Image imgBackgroundPlateau;

    public static final int SIZE_FONT = 15;

    public Textures(){
        String fontPath = "../data/fonts";
        String imgPath = "../data/images";
        try {
            this.font = Font.createFont(Font.TRUETYPE_FONT, new File(fontPath+"/ATH.ttf"));
            this.font=this.font.deriveFont(Font.PLAIN, SIZE_FONT);
        }catch (IOException | FontFormatException e) {
            this.font=new Font("Arial",Font.PLAIN,SIZE_FONT);
            System.out.println("Erreur font :" +fontPath+ "/ATH.ttf");
        }
        try {
            this.fontSaisie = Font.createFont(Font.TRUETYPE_FONT, new File(fontPath+"/saisie.ttf"));
            this.fontSaisie=this.fontSaisie.deriveFont(Font.PLAIN, 25);
        }catch (IOException | FontFormatException e) {
            this.font=new Font("Arial",Font.PLAIN,25);
            System.out.println("Erreur font :" +fontPath+ "/saisie.ttf");
        }
        try{
            imgBackgroundInformation = ImageIO.read(new File(imgPath+"/InfoJoueur/background.png"));
        }catch (IOException e){
            System.out.println("Erreur image : /InfoJoueur/background.png");
        }
        try{
            imgBackgroundPlateau = ImageIO.read(new File(imgPath+"/Plateau/background.png"));
        }catch (IOException e){
            System.out.println("Erreur image : /Plateau/background.png");
        }
        try{
            imgSaisie = ImageIO.read(new File(imgPath+"/Launcher/saisie.png"));
        }catch (IOException e){
            System.out.println("Erreur image : /Launcher/saisie.png");
        }
        try{
            imgBackgroundLauncher = ImageIO.read(new File(imgPath+"/Launcher/background.png"));
        }catch (IOException e){
            System.out.println("Erreur image : /Launcher/background.png");
        }

        try{
            imgBouton = ImageIO.read(new File(imgPath+"/Boutons/background.png"));
        }catch (IOException e){
            System.out.println("Erreur image : /Boutons/background.png");
        }

        try{
            imgBoutonAppuye = ImageIO.read(new File(imgPath+"/Boutons/backgroundAppuye.png"));
        }catch (IOException e){
            System.out.println("Erreur image : /Boutons/backgroundAppuye.png");
        }

        this.imgSurligneCase = new Image[4];
        for(int i =0;i<4;i++) {
            try{imgSurligneCase[i] = ImageIO.read(new File(imgPath+"/Case/surligne"+i+".png"));
            }catch (IOException e){System.out.println("Erreur image : /Case/surligne"+i+".png");}
        }

        this.imgJoueurs = new Image[4];
        for(int i =0;i<4;i++) {
            String cheminAcces = imgPath+"/Joueur/" +i+".png";
            try {imgJoueurs[i] = ImageIO.read(new File(cheminAcces));}
            catch (IOException e) {System.out.println("Erreur image : "+cheminAcces);}
        }

        Artefact[] artefacts = Artefact.values();
        this.imgArtefacts = new Image[artefacts.length+1];
        for(Artefact a : artefacts) {
            String cheminAcces = imgPath+"/Artefact/" +a.toString() + ".png";
            try {imgArtefacts[a.ordinal()] = ImageIO.read(new File(cheminAcces));}
            catch (IOException e) {System.out.println("Erreur image : "+cheminAcces);}
        }
        try {imgArtefacts[artefacts.length] = ImageIO.read(new File(imgPath+"/Artefact/Vide.png"));}
        catch (IOException e) {System.out.println("Erreur image : Artefact/Vide.png");}

        this.imgCleArtefacts = new Image[artefacts.length+1];
        for(Artefact a : artefacts) {
            String cheminAcces = imgPath+"/Cle/" +a.toString() + ".png";
            try {imgCleArtefacts[a.ordinal()] = ImageIO.read(new File(cheminAcces));}
            catch (IOException e) {System.out.println("Erreur image : "+cheminAcces);}
        }
        try {imgCleArtefacts[artefacts.length] = ImageIO.read(new File(imgPath+"/Cle/Vide.png"));}
        catch (IOException e) {System.out.println("Erreur image : Artefact/Vide.png");}

        this.imgCasesOrdinaire = new Image[3];
        for(int i = 0 ; i < 3 ; i++) {
            String cheminAcces = imgPath+"/CaseOrdinaire/" +i + ".png";
            try {imgCasesOrdinaire[i] = ImageIO.read(new File(cheminAcces));}
            catch (IOException e) {System.out.println("Erreur image : "+cheminAcces);}
        }
        this.imgHeliport = new Image[3];
        for(int i = 0 ; i < 3 ; i++) {
            String cheminAcces = imgPath+"/CaseHeliport/" +i + ".png";
            try {imgHeliport[i] = ImageIO.read(new File(cheminAcces));}
            catch (IOException e) {System.out.println("Erreur image : "+cheminAcces);}
        }

        this.imgTemple = new Image[3];
        for(int i = 0 ; i < 3 ; i++) {
            String cheminAcces = imgPath+"/CaseTemple/" +i + ".png";
            try{imgTemple[i]=ImageIO.read(new File(cheminAcces));}
            catch (IOException e) {System.out.println("Erreur image : "+cheminAcces);}
        }
    }

    public Image getImgJoueur(int i){
        return imgJoueurs[i];
    }

    public Image getImgArtefact(int i){
        return imgArtefacts[i];
    }

    public Image getImgCleArtefact(int i){
        return imgCleArtefacts[i];
    }

    public Image getImgCasesOrdinaire(int i){
        return imgCasesOrdinaire[i];
    }

    public Image getImgHeliport(int i){
        return imgHeliport[i];
    }

    public Image getImgTemple(int i){
        return imgTemple[i];
    }

    public Image getImgBackgroundInformation() {
        return imgBackgroundInformation;
    }

    public Font getFont(){
        return font;
    }

    public Image getImgSurligneCase(int i) {
        return imgSurligneCase[i];
    }

    public Image getImgBackgroundPlateau(){
        return imgBackgroundPlateau;
    }

    public Image getImgBouton() {
        return imgBouton;
    }

    public Image getImgBoutonAppuye() {
        return imgBoutonAppuye;
    }

    public Image getImgBackgroundLauncher(){
        return imgBackgroundLauncher;
    }

    public Image getImgSaisie(){
        return imgSaisie;
    }

    public Font getFontSaisie() {
        return fontSaisie;
    }
}
