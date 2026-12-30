package org.example;

public class Trick_2 {
    public void pattern1(){
        int printvalue=1;
        int n=5;
        for(int i=1;i<=n;i++){
            printvalue=i%2==0 ? 0:1;// if row iseven meanns print 0
            for(int j=1;j<=i;j++){
                System.out.print(printvalue+" ");// now invert the value
                printvalue=printvalue==0?1:0;
            }
            System.out.println();
        }
    }
    public void pattern2(){
        int n=5;
        int printvalue=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(printvalue++ +" ");

            }
            System.out.println();
        }
    }
}
