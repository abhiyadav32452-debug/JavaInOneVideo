/*package com.engineeringdigest.javaInOneVideo;
import java.util.Random;
import java.util.Scanner;

class Game{
    public int number;
    public int inputNumber;
    public int noOfGuesses = 0;

    public int getNoOfGuesses(){
        return noOfGuesses;
        }
        public void setNoOfGuesses(int noOfGuesses) {
        this.noOfGuesses = noOfGuesses;
        }

        Game(){
        Random rand = new Random();
        this.number = rand.nextInt(100);
        }
        void takeUserInput(){
        System.out.println("Guess the number");
        Scanner sc = new Scanner(System.in);
        inputNumber = sc.nextInt();
        }

        boolean isCorrectNumber(){
        if (inputNumber==number){
            System.out.format("Yes you guessed it right, it was %d\n You guessed it in %d attempts",number,);
            return true;
        }

    }

public class cwh_50_ex3sol {
    public static void main(String[] args) {
        Game g = new Game();
        g.takeUserInput();
        boolean b = g.isCorrectNumber();
        System.out.println(b);
    }

    }
}*/
