package org.example;

public class Trick_4 {
    public void pattern1(){
        int n=5;
        for(int i=1;i<=n;i++){
            int printedvalue=(i%2==0)?0:1;
            for(int j=1;j<=i;j++){
                System.out.print(printedvalue);
                printedvalue=printedvalue==0?1:0;
            }
            System.out.println();
        }
    }
    public void pattern2(){
        int n=5;
        int printedvalue=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if(printedvalue>9){
                    System.out.print(printedvalue+" ");
                }
                else {
                    System.out.print(printedvalue+"  ");
                }
                printedvalue++;
            }
            System.out.println();
        }
    }

    public void pattern3(){
            int n=5;
            //int m=n;
            for(int i=1;i<=n;i++) {
                for (int j = 1; j<=n-(i-1); j++) {// OR ELSE KEEP METHOD NAME LIKE THIS for(int j=1;j<=(n-(row-1));i++;
                    System.out.print("* ");
                }
                System.out.println();
                //m--;
            }
        }
    public void pattern4(){
        int n=5;
        int m=n;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-(i-1);j++){
                System.out.print(m);
            }
            System.out.println();
            m--;
        }
    }

    public void pattern5(){
        int n=5;
        for(int i=1;i<=n;i++){
            int m=1;
            for(int j=1;j<=n-(i-1);j++){
                System.out.print(m++);
            }
            System.out.println();

        }
    }

    public void pattern6() {
        int n=5;
        for(int i=1;i<=(n*2)-1;i++){
            if(i>n){
                for(int j=1;j<=(n*2)-i;j++){
                    System.out.print("* ");
                }
            }
            else{
                for(int j=1;j<=i;j++){
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
    public void pattern7() {
        int n = 5;
        for (int i = 1; i <= (n * 2) - 1; i++) {
            int rowchange=(i>n)?(n*2)-i:i;
            for(int j=1;j<=rowchange;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public void pattern8() {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for(int j=1;j<=n;j++){
                if(j<=n-i){
                    System.out.print("  ");
                }
                else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }

    public void pattern9() {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for(int j=1;j<=n;j++){
                if(j>n-i+1){
                    System.out.print("  ");
                }
                else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }

}
