package org.example;

public class Trick_1 {

    public void pattern1(){
        int n=5;
        for(int i=1;i<=n;i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public void pattern2(){
        int n=5;
        for(int i=1;i<=n;i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public void pattern3(){
        int n=5;
        for (int i = 1 ; i <=n; i++) {
            for (int j = 1; j <=n ; j++) {
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
    public void pattern4(){
        int n=5;
        for (int i = 1 ; i <=n; i++) {
            for (int j = 1; j <=n ; j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    public void pattern5(){
        int n=5;
        for(int i=1;i<=n;i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
