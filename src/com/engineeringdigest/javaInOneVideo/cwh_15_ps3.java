package com.engineeringdigest.javaInOneVideo;

public class cwh_15_ps3 {
    public static void main(String[] args) {
        //problem 1
        String name = "JACK PARKER";
        name = name.toLowerCase();
        System.out.println(name);

        //problem2

        String text = "To My   Friend";
        text = text.replace(" ", "_");
        System.out.println(text);

        // problem 3
        String letter = "Dear <|name|>, thanks a lot!";
        letter = letter.replace("<|name|>", "Abhinav");
        System.out.println(letter);

        // problem 4

        String mystring = "this string contains double and triple spaces";
        System.out.println(mystring.indexOf(" "));
       // System.out.println(myString.indexof("  "));

        //problem 5
        String myletter = " Dear Abhinav,\n\t this java Course is nice.\nThanks!";
        System.out.println(myletter);





    }
}
