package console;

import console.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import javax.swing.*;
import console.lesGentils.*;


public class Game {
    private int difficultyLevel; // Easy: 1, Medium: 2, Hard: 3
    private String gameBoardType; // Different game board types
    private String gameMode; // Normal or Marathon
    private boolean isGameOver;
    private static Joueur player;
    private int lvl;
    private static Scanner scanner = new Scanner(System.in);


    // Constructor
    public Game() {
        this.lvl =1;
        this.difficultyLevel = 1;
        this.gameBoardType = "Default";
        this.gameMode = "Normal";
        this.isGameOver = false;
        this.player = new Joueur("Joueur", 200, 10);
    }

    public void initializeGame() {
        System.out.println("Welcome to Tower Defense!");

        setDifficultyLevel();
        setGameBoardType();
        setGameMode();


        displayGameState();
    }

    private void setDifficultyLevel() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose the difficulty level: (1) Easy, (2) Medium, (3) Hard");
        this.difficultyLevel = scanner.nextInt();
    }

    private void setGameBoardType() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose the game board type: (Default, Custom, etc.)");
        this.gameBoardType = scanner.nextLine();
    }

    private void setGameMode() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose the game mode: (Normal, Marathon)");
        this.gameMode = scanner.nextLine();
    }

    private void displayGameState() {
        System.out.println("Game initialized with the following parameters:");
        System.out.println("Difficulty Level: " + difficultyLevel);
        System.out.println("Game Board Type: " + gameBoardType);
        System.out.println("Game Mode: " + gameMode);
        System.out.println("Player Resources: " + player.gold);
        System.out.println("Let the Tower Defense begin!");
    }

    private static ArrayList<Mob> listMob(int lvl, int difficultyLevel){
        ArrayList<Mob> res = new ArrayList<Mob>();
        switch(lvl){
            case 1:
                for (int i = 0; i<(100*(lvl/4.0)+difficultyLevel*10); i++){
                    if (i<10){
                        res.add(new Mob(50, 10, 2));
                    }
                    else if(i>=10 && i<45){
                        if (i%10==0){
                            res.add(new Mob(125, 5,8));
                        }
                        else{
                            res.add(new Mob(50, 10, 2));
                        }
                    }
                    else{
                        res.add(new Mob(125, 5,8));
                    }
                }
        }
        return res;
    }

    private static void printMapWithMobs(String[][] map, ArrayList<Mob> mobs) {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (isMobPresentAt(mobs, j, i)) {
                    System.out.print("M ");
                } else {
                    System.out.print(map[j][i] + " ");
                }
            }
            System.out.println();
        }
    }
    private static boolean isMobPresentAt(ArrayList<Mob> mobs, int x, int y) {
        for (Mob mob : mobs) {
            if ((int)mob.Mx == x && (int)mob.My == y) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {

        Game towerDefenseGame = new Game();
        towerDefenseGame.initializeGame();
        String[][] a = Map.makeMap();
        player.map = a;
        ArrayList<Mob> mobs = listMob(towerDefenseGame.difficultyLevel, towerDefenseGame.lvl);
        for (Mob mob : mobs){
            MobMovement.placeMobAtStartPoint(mob, a);
        }
        int step = 0;
        ArrayList<Mob> test = new ArrayList<Mob>();
        int taille = mobs.size();
        while (true) {
            for (int i = 0; i < player.bat.size(); i++) {
                System.out.print("Batiment " + player.bat.get(i).getId() + ": " + player.bat.get(i).etat + "\t");
                System.out.print("Id: " + player.bat.get(i).getId() + "\t");
                System.out.println("Degat " + player.bat.get(i).getId() + ": " + player.bat.get(i).degats);
                player.bat.get(i).attaquePlusAvancer(mobs);
            }

            if(taille!=0){
                if (step<mobs.size()) {
                    test.add(mobs.get(step));
                }
                MobMovement.moveMobs(test, a, mobs);
                MobMovement.printMapWithMobs(a, test);
                System.out.println("-------- Step " + (step + 1) + " --------");
                /*Iterator<Mob> iterator = mobs.iterator();
                while (iterator.hasNext()) {
                    Mob mob = iterator.next();
                    System.out.println("X: " + mob.Mx + "\tY: " + mob.My+"\tHp: "+mob.hp);
                }*/
                step++;
                taille--;
                }

            //Map.afficherMap(a);
            System.out.println("Gold: "+player.gold);
            System.out.println("Entrer votre action (acheter (1), vendre (2), améliorer (3), quitter (x)): ");
            String input = scanner.nextLine();
            if (input.contentEquals("x") || mobs.isEmpty()) break;
            switch (input) {
                case "1":
                    System.out.println("Quel batiment? (Lymphocyte (1),...): ");
                    String achat = scanner.nextLine();
                    switch (achat) {
                        case "1":
                            player.acheter(new Lymphocyte());
                            break;
                    }
                    break;
                case "2":
                    System.out.println("Entrer la coordonnée x du bâtiment à vendre: ");
                    int vendreX = Integer.parseInt(scanner.nextLine());
                    System.out.println("Entrer la coordonéee y du bâtiment à vendre: ");
                    int vendreY = Integer.parseInt(scanner.nextLine());
                    player.vendre(vendreX, vendreY);
                    break;
                case "3" :
                    System.out.println("Entrer la coordonnée x du bâtiment à améliorer: ");
                    int upX = Integer.parseInt(scanner.nextLine());
                    System.out.println("Entrer la coordonéee y du bâtiment à améliorer: ");
                    int upY = Integer.parseInt(scanner.nextLine());
                    Iterator<Batiment> it = player.bat.iterator();
                    while (it.hasNext()) {
                        Batiment b = it.next();
                        if (b.getX() == upX && b.getY() == upY) {
                            b.upgrade();
                            break;
                        }
                    }
                    break;
                default:
            }
        }
        scanner.close();
    }
}


