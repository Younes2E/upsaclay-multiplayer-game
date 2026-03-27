
# Projet Programmation Objet & Génie Logiciel

# **Mode d'emploi**

Chaque joueur possède un rôle : 
- **Le Pilote :** Il peut se deplacer vers n'importe quelle case non submergée.
- **L'Ingenieur :** Il peut assecher n'importe quelle case non submergée.
- **L'Explorateur :** Il peut assecher et se déplacer diagonalement
- **Le Plongeur :** Il peut se deplacer vers des zones submergées.

Par défaut, les joueurs peuvent uniquement agir sur des cases adjacentes.

Le joueur actif est indiqué dans la partie inférieure de la fenêtre ainsi que le nombre d'actions qu'il lui reste à effectuer.
Le joueur peut également voir le nombre de clés qu'il détient par Artefact par rapport au nombre de clés qu'il est nécessaire d'avoir pour le récuperer.
L'artefact correspondant est affiché à gauche des clés si le joueur le détient.

En bas à droite, il y a quatre boutons, Avancer, Assecher, Prendre et Fin de Tour.
 - Si le joueur veut Avancer vers une case, il appuie sur avancer, puis clique sur la destination.
 - S'il veut Assecher une case, de la même manière, il va appuyer sur Assecher puis cliquer sur la case qu'il veut Assecher.
 - Le joueur peut uniquement récupérer l'artefact de la case sur laquelle il se trouve, il cliquera alors uniquement sur Prendre pour le recuperer.
 - Lorsque le joueur n'a plus d'actions ou qu'il ne veut plus en faire, alors il clique sur Fin de Tour.

Pour gagner la partie, il faut que l'équipe détienne les quatre artefacts et se rende sur l'heliport.

C'est un Jeu d'équipe donc si l'un des joueurs est bloqué, alors l'équipe perd. Si l'héliport se retrouve submergé alors la partie est également perdu.

Le jeu se lance depuis la fonction `main` de `Launcher.java`.

# **Choix d'architectures**

Au cours de ce projet, un des enjeux principal était d'implémenter au mieux le MVC.  
Ainsi, nous avons réalisé ce projet de plusieurs manières différentes, avec à chaque fois des organisations différentes, toutes visibles dans l'historique du dépôt Git.

## **La première implémentation :** 

Dans cette implémentation, la classe Plateau jouait à la fois le role de modele, de vue et de contrôleur. Les rôles n'étaient pas bien separé ce qui rendait le tout problématique.  


![diagrammeAncien](data/images/readme/diagrammeAncien.png)

Le joueur pouvait se déplacer en sélectionnant une action puis en appuyant sur les touches de son clavier pour se deplacer ou bien assecher une case. Pour récupérer les cases auxquelles le joueur pouvait se déplacer, on récupérait la case dans laquelle se trouve le joueur, ensuite la méthode Case.getCasesVoisinesDisponibles() renvoie un Array Case[4] contenant pour les quatre directions : Nord, Est, Ouest, Sud; la case correspondante. Si dans une des directions, il n'y a pas de case ou la case est submergé alors la valeur est ***null***.

```java  
public Case[] getCasesVoisinesDisponibles() {    
    /* Renvoie l'ensemble des cases voisines non submergé dans les 4 directions,   
    si une voisine est submergé ou si elle n'existe    
    tout simplement pas alors sa valeur vaudra null. * voisines[0] :   
    Nord, voisines[1] : Est, voisines[2] : Ouest, voisines[3] : Sud *  */
    Case [] voisines = {null,null,null,null}; 
    if(lig>0){ 
        c = plateau.getCase(lig-1,col); 
        if(!c.isSubmerge()){ 
            voisines[0]=c; 
        } 
    } 
    if(lig<Plateau.TAILLE_PLATEAU-1){ 
        Case c = plateau.getCase(lig+1,col); 
        if(!c.isSubmerge()){ 
            voisines[3]=c; 
        } 
    }
    if(col>0){ 
        Case c =plateau.getCase(lig,col-1);
        if(!c.isSubmerge()){ 
            voisines[1]=c; 
        } 
    } 
    if(col<Plateau.TAILLE_PLATEAU-1){ 
        Case c =plateau.getCase(lig,col+1);
        if(!c.isSubmerge()){ 
            voisines[2]=c; 
        } 
    }
    return voisines;
}  

```  

Le joueur devait donc entrer la case dans laquelle il voulait se deplacer grâce au clavier, il y avait donc la methode KeyPressed() qui gerait tout cela avec :
- **[↑]** : Nord (voisines[0])
- **[↓]** : Sud (voisines[3])
- **[→]** : Est (voisines[2])
- **[←]** : Ouest (voisines[1])

Dans le cas où il voulait assecher une case, il avait une autre possibilité :
- **[ESPACE]** : Case actuelle

Les boutons BoutonAssecher, BoutonPrendreArtefact et BoutonAvancer permettaient de changer la valeur de 3 prendArtefact, avancer, assecher qui permettaient donc de savoir quelle action le joueur voulait effectuer.

```java  
public void keyPressed(KeyEvent e) {  
    if(avancer){ 
        switch (e.getKeyCode()) { 
            case KeyEvent.VK_UP: deplaceJoueur(0); break; 
            case KeyEvent.VK_DOWN: deplaceJoueur(3); break; 
            case KeyEvent.VK_LEFT: deplaceJoueur(1); break; 
            case KeyEvent.VK_RIGHT: deplaceJoueur(2); break; 
        }
    }else if (assecher) { 
        switch (e.getKeyCode()) { 
            case KeyEvent.VK_UP: assecherCase(0); break; 
            case KeyEvent.VK_DOWN: assecherCase(3); break; 
            case KeyEvent.VK_LEFT: assecherCase(1); break; 
            case KeyEvent.VK_RIGHT: assecherCase(2); break; 
            case KeyEvent.VK_SPACE: assecherCase(5); break; 
        }
    }else if(prendArtefact){ 
        switch (e.getKeyCode()) { 
            case KeyEvent.VK_SPACE: joueurPrendArtefact(); break; 
        }
    }  
}  
```  

## **Derniere implémentation avec MVC :**

Cette nouvelle version apporte plusieurs changements, pour le joueur, on ne se déplace plus avec le clavier, mais avec la souris.
Cependant, les plus gros changements resident dans l'organisation des classes.

![diagrammeClasse](data/images/readme/diagrammeClasse.png)

**Modele**

Le modèle est la classe `Plateau`, le plateau a accès aux `Cases` qui le composent, et aux `Joueurs` qui s'y trouvent.  
C'est une sous-classe d' `Observable` et elle est observé par `VuePlateau`. Ainsi des que `ControleurPlateau` effectue des modifications sur `Plateau`, `VuePlateau` est alertée.

L'énumération `Artefact` prend les valeurs `Air, Feu, Terre, Eau`  
Une des raisons pour laquelle nous avons choisi une énumération est que chaque valeur a un 'indice' donnée par la méthode `ordinal()` , ce qui nous permet de les utiliser plus facilement et de manière plus ingénieuse notamment pour les `Joueur`

Un `Joueur` est caractérisé par un identifiant `id` allant de 0 à n-1 avec `n = Nombre de Joueurs`, un `Role` qui prend une valeur dans `Pilote, Ingenieur, Explorateur, Plongeur`, un nom, la case `currentCase` dans laquelle il se trouve ainsi que deux tableaux qui concernent la gestion des artefacts et des clés.  

`Role` est une enumération, le rôle est donné en fonction de l'identifiant du joueur, le systeme de rôle a été implémenté avec une énumeration plutot qu'avec des sous classes par manque de temps. Avec plus de temps la classe `Joueur` aurait été `<<abstract>> Joueur` et on aurait quatre sous classes correspondantes à chaque rôle. Ici l'attribut `Role role` est final afin que le joueur ne puisse pas changer de rôle au cours de la partie.

L'attribut `int [] nbCleArtefact` est un tableau de taille `Artefact.values().length` avec une valeur entière pour chaque Artefact. Ce tableau correspond au nombre de clés que l'on possède pour chaque artefact. Ainsi pour un artefact `Artefact a` on a `nbCleArtefact[a.ordinal()]` clés. Ce tableau fonctionne donc comme une HashMap avec `ordinal()` pour récupérer le code de hachage.

![nbCleArtefact](data/images/readme/nbCleArtefact.png)

L'attribut `boolean [] possedeArtefact` nous permet de la même manière de savoir si le `Joueur` possède un Artefact.  
Ainsi un joueur peut avoir plusieurs clés pour déverrouiller un Artefact, mais il ne peut avoir qu'une seule fois chaque Artefact, c'est la raison pour laquelle, c'est un tableau de boolean, le choix binaire nous permet de capturer cet aspect.

![possedeArtefact](data/images/readme/possedeArtefact.png)

Une `Case` est soit une `CaseTemple` ou bien une `CaseOrdinaire` ou bien une `CaseHeliport`.  
Toutes les `Cases` ont des coordonnées (`lig`, `col`), un ensemble `joueursCase` correspondant aux joueurs qui sont présents sur cette dernière, puis enfin un entier `niveauEau`, s'il vaut  `0` alors la case est `Normal`, si elle est supérieure ou égale à `Plateau.LIMIT_SUBMERGER` alors elle est `Submergée`, sinon elle est `Innondée`.  
Ici `Plateau.LIMIT_SUBMERGER = 2`.

Une `CaseTemple` possède un `Artefact artefact` et un `boolean hasArtefact` qui indique si ce dernier est encore sur le Temple, ainsi à l'initialisation `hasArtefact = true` puis si un `Joueur` saisie l'artefact sur la case `hasArtefact = false`, si une case devient `Submergée` alors l'artefact coule et disparait.

***  
**Contrôleur**

Une classe `ControleurPlateau` qui sert de Maître du jeu, déclenche les actions du joueur en déclenchant des méthodes du modele pour lui apporter les modifications necessaire, elle stocke nottament le joueur actif à qui c'est le tour, le nombre d'actions qui lui reste, ainsi que l'action qu'il a selectionné
- Afin que le joueur puisse declencher ces actions-là, `VueBouton` contenant quatre Boutons :
	-  `boutonFinTour` : dont l'action est `controleur.finTour()`
-  `boutonPrendreArtefact` : dont l'action est `controleur.prendreArtefact()`
-  `boutonAssecher` : dont l'action est `controleur.setAssecher()`
-  `boutonAvancer` : dont l'action est ` controleur.setAvancer()`  
   Les boutons `boutonAssecher` et `boutonAvancer` font passer l'action `Actions actionJoueur` respectivement en `Actions.Assecher` et `Actions.Avancer`  
   Ce qui n'est pas une action en soi, aucun changement n'a été fait au niveau du modèle, cet attribut `Actions actionJoueur` permet au joueur, lors ce qu'il appuie sur une case, de déclencher  
   `deplaceJoueur(Case destination)` ou `assecherCase(Case cible)`.
- Ainsi le contrôleur ne fonctionne pas seulement grâce aux boutons, mais aussi grâce à un `MouseListener` situé au niveau de la classe `VueCase`,  cette classe sert à afficher les Case, mais gère aussi les `MouseActions`, si le joueur clique sur une case : l'action `Actions actionJoueur` qu'il aura sélectionné sera appliqué sur la case sur laquelle il vient de cliquer.
- Toutes ces actions ne sont possibles que si le joueur à des actions restantes si `actionsRestantes>0`

`Plateau` n'est pas le seul `Observable`, `ControleurPlateau` en est aussi un, il est observé par `VueCommande` qui contient les boutons `vueBouton` ainsi que `VueInformation` le panneau qui affiche les informations de jeu du joueur actif.  
Le contrôleur est un `Observable` car dans la `VueInformation` on s'intéresse aux informations qui concernent le joueur actif ainsi que son nombre d'actions restantes, etc. ainsi dès qu'un joueur effectue une action ces informations se mettent à jour grâce à `update()`.

***  
**Vue**

Plusieurs classes constituent notre `Vue` :

`VuePlateau` implémente `Observer` et observe `Plateau`. C'est un `JPanel` qui contient des `VueCase` et qui les affiche dans un `GridLayout`. Lors de l'initialisation, `VuePlateau` crée des `VueCase` pour chaque `Case` de `Plateau`. Si la partie est perdue, alors on enlève toutes les `VueCase` et on affiche un écran **Game Over** suivi de la raison pour laquelle l'équipe a perdu.

`VueCase` est également un  `JPanel` mais implémente aussi `MouseListener`, cette classe contient la `Case`  
`casePlateau` qu'elle va devoir manipuler, mais aussi le contrôleur, comme expliqué précédemment, l'action `MouseClicked` fait appel au contrôleur et lui indique de faire l'action choisie par le `Joueur` sur `casePlateau` avec l'appel `controleur.actionJoueur(casePlateau)` . `VueCase` contient aussi les méthodes :
- `paintHeliport(Graphics g, CaseHeliport c)`
- `paintTemple(Graphics g, CaseTemple temple)`
- `paintOrdinaire(Graphics g, CaseOrdinaire c)`

Qui vont afficher `casePlateau` en fonction de son type réel. Les tests `instanceof` sont fait au sein de `paintComponent(Graphics g)` puis on effectue un cast et un appel à une de ces méthodes avec en argument la case transtypé vers son type réel.

La classe `VueCommande` est un `JPanel` constitué de deux composants `VueInformation` et `VueBouton`, cette classe correspond à la partie inférieure de la fenêtre, on y retrouve les informations sur le `Joueur` actif ainsi que les `Bouton` qui permettent au `Joueur` de jouer.

Comme expliqué précédemment, `VueInformation` affiche le nom du `Joueur` actif, son nombre de clés par `Artefact`, les `Artefact` qu'il possède ainsi que le nombre d'actions qu'il lui reste à jouer. `VueInformation` est donc relié au contrôleur qui contient ces données.

`VueBouton` contient les `Bouton` `boutonFinTour`, `boutonAvancer`, `boutonAssecher` et `boutonPrendreArtefact` qui si actionnés déclenchent respectivement : `controleur.finTour()`, `controleur.setAvancer()`, `controleur.setAssecher()` et `controleur.prendreArtefact()`.
Si la partie est terminée tous les `Bouton` sont rouges. Si l'action sélectionnée dans le `ControleurPlateau` est `Actions.Avancer` alors `boutonAvancer` est vert, pareil pour `boutonAssecher` si l'action est `Action.Assecher`

Au départ, chacune de ces Vues importait les images qu'elle allait utiliser, ce qui posait un problème au niveau de la mémoire, car à plusieurs reprises des images comme les icônes des `Artefact`, les images des `Joueur` etc. étaient importé plusieurs fois.
La classe `Textures` permet d'éviter cela, elle est créé une seule fois et est utilisé par les Vues qui récupèrent les images grâce à des getters.

***  
**Lancement du jeu**

Le jeu est lancé par `Launcher` qui lance une fenêtre. L'utilisateur doit entrer le nombre de `Joueur` ensuite, il entre leurs noms, puis choisi une difficulté.
- **Facile** : Une seule clé à recuperer par `Artefact` et deux cases sont innondées à chaque tour.
- **Moyen** : Deux clés à recuperer par `Artefact` et trois cases sont innondées à chaque tour.
- **Difficile** : Trois clés à recuperer par `Artefact` et trois cases sont innondées à chaque tour.

***  
**Textures**

Toutes les textures ont été réalisées sur Photoshop et aucune IA generative n'a été utilisée.

L'idée était d'avoir une fenêtre sur la hauteur afin de rappeler le design de la GameBoy. 
Ainsi le background de `VueInformation` reprend ce thème-là, les boutons reprennent également le code couleur de la console et les boutons `boutonAssecher` et `boutonAvancer` sont plus foncée lorsque l'action correspondante est activée, simulant ainsi l'effet de bouton radio.

Pour les textures des Cases, l'idée etait d'avoir quelque chose de simple rappelant une île deserte, mais pour les temples l'idée était de representer une sorte de temple grec avec un motif de [clé grecque](https://fr.wikipedia.org/wiki/Grecque_(motif)) sur lequel sera disposé un artefact.

# **Emprunt de Code**

Les fichiers `Observer.java` et `Observable.java` ont été récuperés depuis `Conway.java` de Thibaut Balabonski

# **Problèmes Rencontrés**

**Commandes du Joueur**

Au depart, dans la premiere version du jeu, le joueur devait sélectionner une action puis grâce au clavier, sélectionner la `Case` avec laquelle il souhaitait intéragir.
Cependant, cette mécanique avait ses limites et ses inconvénients. Le joueur ne pouvait intéragir qu'avec 5 `Cases` : nord, sud, est, ouest et sa `Case` actuelle. Ce qui ne permettaient pas à certains rôles comme le `Pilote` de se déplacer n'importe où.

De plus les `Cases` n'avaient pas de Vue propres à elles étaient affiché dans `VuePlateau`, car il n'y avait en réalité aucun besoin d'avoir une `VueCase` à ce moment-là.

#### VuePlateau.java
```java 
public void paintComponent(Graphics g) {
    super.paintComponent(g);
    for(int i = 0; i < Plateau.TAILLE_PLATEAU; i++){
        for(int j = 0; j < Plateau.TAILLE_PLATEAU; j++){
            paintCase(g,plateau.getCase(i,j));
        }
    }
}

public void paintCase(Graphics g, Case c){
    int y = c.getLig()*(TAILLE_CASE+CASE_GAP);
    int x = c.getCol()*(TAILLE_CASE+CASE_GAP);
    if(c instanceof CaseTemple temple){
        paintTemple(g, temple, x, y);
    }
    if(c instanceof CaseHeliport heliport){
        paintHeliport(g,heliport, x, y);
    }
    if(c instanceof CaseOrdinaire ordinaire){
        paintOrdinaire(g, ordinaire, x, y);
    }
}

public void paintHeliport(Graphics g, CaseHeliport c,int x, int y){
    .
    .
    .
}

public void paintTemple(Graphics g, CaseTemple temple,int x, int y){
    .
    .
    .
}

public void paintOrdinaire(Graphics g, CaseOrdinaire c,int x, int y){
    .
    .
    .
}
```
Au moment de changer cette mécanique de déplacement et d'assèchement des `Cases`, l'idée était de pouvoir cliquer les cases pour intéragir avec elles, mais pour pouvoir effectuer une action sur une unique `Case`, 
il leur fallait des `VueCase` pour chacune, une `VueCase` qui implémenterait `MouseListener` et qui permettrait ainsi de gérer les actions indépendamment pour chaque `Case`.

De plus afin d'avoir un meilleur feedback pour l'utilisateur, lorsque le joueur sélectionne une action et pose son curseur au-dessus d'une `VueCase` elle sera 'entouré' que si le joueur peut éffectuer l'action sélectionnée sur la `Case`.

