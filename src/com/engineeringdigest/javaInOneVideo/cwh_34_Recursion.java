package com.engineeringdigest.javaInOneVideo;

public class cwh_34_Recursion {
    static void fibonacci(int N) {
        int n1 = 0 ,n2 = 1;
        for (int i = 0; i < N; i++) {
            //print the number
            System.out.print(n1 + " ");
            // swap
            int n3 = n2 + n1;
            n1 = n2;
            n2 = n3;
        }
    }
      /*  if(n==0 || n==1) {
            return 1;
        }
            else{
                int product = 1;
                for (int i=1;i<n;i++){
                    product *=1;
                }
                return product;
            }
        }
    public static void main(String[] args) {
        int x =5;
        System.out.println("the value of Factorial n is: " + factorial(x));
       // System.out.println("the value of Factorial x is: " + factorial_iterative(x));*/
      public static void main(String[] args) {
          int N =10;
          fibonacci(N);
      }
    }
