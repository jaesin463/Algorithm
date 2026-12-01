import java.util.*;

import java.io.*;

public class Main{

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        String result = "";

        if (num >= 620)

            result = "Red";

        else if ( num >= 590 )

            result = "Orange";

        else if ( num >= 570 )

            result = "Yellow";

        else if ( num >= 495 )

            result = "Green";

        else if ( num >= 450 )

            result = "Blue";

        else if ( num >= 425 )

            result = "Indigo";

        else if ( num >= 380 )

            result = "Violet";

       System.out.println(result);
        }
    }