package org.example;
//pyramid pattern
public class Trick_5 {
    public void pattern1(){
        int n=5;
        int loop=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=(2*i)-1;j++){
                System.out.print("* ");
            } System.out.println();
        }
    }

    //inverted pyramid pattern
    public void pattern2(){
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i-1;j++){
                System.out.print("  ");
            }
           for(int j=1;j<=(2*n)-((i*2)-1);j++){
               System.out.print("* ");
           }
            System.out.println();
        }

    }

    public void pattern3(){
        int n=5;
        for(int i=1;i<=(2*n)-1;i++){//9
            if(i<=n){
                for(int j=1;j<=n-i;j++){
                    System.out.print("  ");
                }
                for(int j=1;j<=(2*i)-1;j++){
                    System.out.print("* ");
                }
            }
            else{
                for(int j=1;j<=i-n;j++){
                    System.out.print("  ");
                }
                for(int j=1;j<=(2*((2*n)-i))-1;j++){
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}
