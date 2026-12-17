package console;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Map {

    public static void afficherMap(String[][] map) {
        for (String[] row : map) {
            for (String cell : row) {
                System.out.print(cell + "\t");
            }
            System.out.println();
        }
    }
    
    public static String [][] txtToGrid(String url){
        String[][] res = new String[10][10];
        int index = 0;

        try {
            FileReader fileReader = new FileReader(url);
            BufferedReader reader = new BufferedReader(fileReader);

            String line = reader.readLine();

            while (line != null) {
                for (int i =0; i<line.length(); i++) {
                    res[index][i] = String.valueOf(Character.getNumericValue(line.charAt(i)));
                }
                index ++;
                line = reader.readLine();
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return res;
    }
    
    public static String[][] makeMap(){
        return txtToGrid("console/ressources/Map1.txt");
    }

    public static void main(String[] args) {
        afficherMap(makeMap());
    }

}
