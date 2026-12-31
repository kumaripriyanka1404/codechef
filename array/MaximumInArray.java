import java.util.*;
import java.lang.*;
import java.io.*;

public class MaximumInArray {
        public static void main (String[] args) throws java.lang.Exception
        {
            Scanner scanner = new Scanner(System.in);

            int numberOfTower = scanner.nextInt();

            while (numberOfTower-- > 0){

                int maxHeight = 0;
                int numberOfElement = scanner.nextInt();
                int[] mountainHeights = new int[numberOfElement];

                for (int i = 0; i< numberOfElement; i++){
                    mountainHeights[i] = scanner.nextInt();

                    if(mountainHeights[i] > maxHeight){
                        maxHeight = mountainHeights[i];
                    }
                }

                System.out.println(maxHeight);

            }


        }
    }

