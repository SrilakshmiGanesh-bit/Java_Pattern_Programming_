package org.example;

public class Trick_3 {
    public void pattern1(){
        int n=5;
        int printvalie=n;
        for(int i=1;i<=n;i++){
            for(int j=printvalie--;j>=1;j--){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public void pattern2(){
        int n=5;
        int row=1;
        for(int i=1;i<=n*2-1;i++){// loop runs 9 times

             if(i>n){
                 row=n*2-i;
             }
            for(int j=1;j<=row;j++){
                System.out.print("* ");
            }
            row++;
            System.out.println();
        }
    }
    public void pattern3(){
        int n=5;
        for (int i = 1; i <=n; i++) {// outerloop n times
            for(int j=1;j<=n;j++){
                if(n-j<i){//
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
