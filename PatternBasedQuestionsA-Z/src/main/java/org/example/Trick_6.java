package org.example;

public class Trick_6 {

    public void pattern1() {
        int n = 5;
        //diamond pattern how it works first half and second half
        for (int i = 1; i <= (2 * n) - 1; i++) {
            if (i <= n) {
                for (int j = 1; j <= n - i; j++) {
                    System.out.print("  ");
                }
                for (int j = 1; j <= (2 * i) - 1; j++) {
                    System.out.print("* ");
                }
            } else {
                for (int j = 1; j <= i - n; j++) {//=i-n
                    System.out.print("  ");
                }
                for (int j = 1; j <= 2 * ((2 * n) - i) - 1; j++) {//12-4=8-1;
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }

    public void pattern2() {
        int n = 5;
        for (int i = 1; i <= 2 * n; i++) {
            if (i <= n) {
                for (int j = 1; j <= i - 1; j++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= n - (i - 1); j++) {
                    System.out.print("* ");
                }
            } else {
                for (int j = 1; j <= (2 * n) - i; j++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= i - n; j++) {
                    System.out.print("* ");
                }

            }
            System.out.println();
        }
    }

    public void pattern3() {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= 2 * n - 1; j++) {
                if (j == 1 || j == 2 * i - 1 || i == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    public void pattern4() {
        int n = 5;
        for (int i = 1; i <= 2 * n; i++) {
            if (i <= n) {
                for (int j = 1; j <= 2 * n; j++) {
                    if (((j > n - (i - 1)) && (j < n + i))) {
                        System.out.print("  ");
                    } else {
                        System.out.print("* ");
                    }
                }
            } else {
                for (int j = 1; j <= 2 * n; j++) {
                    if ((j > i - n) && j <= (n + (2 * n - i))) {
                        System.out.print("  ");
                    } else {
                        System.out.print("* ");
                    }
                }

            }
            System.out.println();
        }
    }

    public void pattern5() {
        int n = 5;
        for (int i = 1; i <= 2 * n - 1; i++) {
            for (int j = 1; j <= 2 * n - 1; j++) {
                int top = i;
                int left = j;
                int bottom = 2 * n - i;
                int right = 2 * n - j;
                int value = 0;
                value = Math.min(Math.min(left, right), Math.min(top, bottom));
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }

    public void pattern6() {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (j <= n - i) {
                    System.out.print(" ");
                } else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }

    //butterfly
    public void pattern7() {
        int n = 5;
        for (int i = 1; i <= (2 * n - 1); i++) {//row=9
            if (i <= n) {
                for (int j = 1; j <= 2 * n - 1; j++) {//col==9
                    if (j <= i || j >= 2 * n - i) {
                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }
                }
            } else {
                for (int j = 1; j <= 2 * n - 1; j++) {
                    if (j <= 2 * n - i || j >= i) {
                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }
                }
            }
            System.out.println();
        }

    }
    //hollow diampnd

    public void pattern8(){
        int n=5;
        for(int i=1;i<=2*n-1;i++){
            if (i<=n){
                for(int j=1;j<=2*n-1;j++){
                    if(j<=n-i || j<n+i-1){
                        System.out.print(" ");
                    }
                    else{
                        System.out.print("* ");
                    }

                }
                System.out.println();
            }
        }
    }
}

