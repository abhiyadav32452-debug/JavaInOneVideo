package com.engineeringdigest.javaInOneVideo;

public class cwh_29_Practice_Set_6 {
    public static void main(String[] args) {
        // practice problem 01
       /* float [] marks = {45.7f,78.9f, 65.7f, 55.4f, 44.8f};
        float sum = 0;
        for(float element:marks) {
            sum = sum + element;
        }
        System.out.println("the value of sum is " +sum);*/

        // practice problem 02
        /*float [] marks = {45.7f,78.9f, 65.7f, 55.4f, 44.8f};
        float num = 44.8f;
        boolean isInArray = false;
        for(float element:marks) {
            if(num==element){
            isInArray = true;
            break;
        }
        }
        if(isInArray)

    {
        System.out.println("the value is present in the array");
    }else{
            System.out.println("the value is not present in the array");
        }*/


        // practice problem 03

        //float [] marks = {45.3f,47.8f,98.7f,87.4f};
        //float sum = 0;
        //for(float element:marks){
          //  sum = sum + element;
        //}
        //System.out.println("the value of average marks is" + sum/marks.length);


        // problem 04
       /* int [][] mat1 = {{1, 2, 3},{4 , 5,6}};
        int [][] mat2 =  {{2,6,13},{3,7,1}};
        int [][] result = {{0,0,0},{0,0,0}};

        for (int i=0;i<mat1.length;i++){
            for(int j=0; i<mat1[i].length;j++){
                System.out.format("setting value for i=%dand j=%d", i,j);
                result[i][j] = mat1[i][j] + mat2[i][j];
            }
        }*/

        // problem 05
        /*int[] arr ={1,2,3,4,5,6};
        int l =arr.length;
        int n = Math.floorDiv(l,2);
        int temp;

        for(int i=0; i<n; i++){
            //swap a[i] and a[l-1-i[
            //a b temp
            // |4| |3| ||
            temp = arr[i];
            arr[i] = arr[l-i-1];
            arr[l-i-1]= temp;
        }
for (int element:arr){
    System.out.println(element +"");
}*/


// question 6
       /* int []arr ={1,2100,354,567,900,5600};
int max = 0;
for(int e: arr){
    if(e>max){
        max= e;
    }
}
        System.out.println("the value of the minimum element is:"+ max);*/

//question problem 07

        boolean isSorted = true;
        int [] arr = {1,12,3,44,5,67,888};
        for(int i=0;i<arr.length-1;i++){
            if(arr[i] > arr[i+1]){
                    isSorted = false;
                    break;
                }
            }
            if(isSorted){
                System.out.println("The array is sorted");
            }
            else{
                System.out.println("the array is not sorted");
            }
        }
        }



