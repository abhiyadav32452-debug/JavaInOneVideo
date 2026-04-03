package com.engineeringdigest.javaInOneVideo;

public class cwh_28_multidimension {
    public static void main(String[] args) {
        int[] marks; //A 1-d Array
        int [][] flats; // A 2-D array
        flats = new int [2][3];
        flats[0][0] = 101;
        flats[0][1] = 102;
        flats[0][2] = 103;
        flats[1][0] = 204;
        flats[1][1] = 205;
        flats[1][2] = 206;
        //Displaying the 2-D Array (for loop)
        System.out.println("Printing using for loops");
        for(int i=0;i<flats.length;i++){
            for(int j=0;j<flats[i].length;j++) {
                System.out.print(flats[i][j]);
                System.out.print(" ");
            }
            System.out.println("");
        }
    }
}
