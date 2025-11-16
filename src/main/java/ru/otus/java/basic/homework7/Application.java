package ru.otus.java.basic.homework7;

public class Application {
    public static void main(String[] args) {
        char[][] size = new char[5][5];
        int[][] array = {{1, 6, -1, 5}, {4, 8, 12, 120, -50}};


        sumOfPositiveElements();
        squareFigure(size);
        diagonalSquare(size);

        int maxValue = findMax(array);
        System.out.println(maxValue);

        int value = sumMassive();
        System.out.println(value);
    }


    public static void sumOfPositiveElements() {
        int[][] array = {{1, 2, 3}, {2, 5, 8}};
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] > 0) {
                    sum += array[i][j];
                }
            }
        }
        System.out.println(sum);
    }

    public static void squareFigure(char[][] size) {
        for (char i = 0; i < size.length; i++) {
            for (char j = 0; j < size[i].length; j++) {
                size[i][j] = '*';
                System.out.print(size[i][j]);
            }
            System.out.println();
        }
    }

    public static void diagonalSquare(char[][] size) {
        for (int i = 0; i < size.length; i++) {
            for (int j = 0; j < size[i].length; j++) {
                size[i][j] = 'O';
                if (i == j) {
                    size[i][j] = 'X';
                }
                System.out.print(size[i][j]);
            }
            System.out.println();
        }
    }

    public static int findMax(int[][] array) {
        int max = array[0][0];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] > max) {
                    max = array[i][j];
                }
            }
        }
        return max;
    }

    public static int sumMassive() {
        int[][] abs = {{1, 6, 3, 2, 5, 3}, {1, 2}, {1, 4, 5, 2, 1, 1}};
        if (abs.length < 2) {
            return -1;
        }
        int sum = 0;
        for (int j = 0; j < abs[1].length; j++) {
            sum += abs[1][j];
        }
        return (sum);
    }
}
