package ru.otus.java.basic.homework5;

import java.util.Arrays;

public class Application {
    public static void main(String[] args) {
        printString(3, "Hello, World!");

        int[] array = {1, 6, 3, 8, 2, 9, 4};
        symElement(array);

        int[] fillArray = new int[5];
        fillArray(7, fillArray);
        System.out.println("Массив после заполнения: " + Arrays.toString(fillArray));

        increaseArray(10, array);
        System.out.println("Массив после увеличения: " + Arrays.toString(array));

        halfArray(array);
    }

    public static void printString(int count, String text) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }

    public static void symElement(int[] array) {
        int sum = 0;
        for (int num : array) {
            if (num > 5) {
                sum += num;
            }
        }
        System.out.println("Сумма элементов больше 5: " + sum);
    }

    public static void fillArray(int number, int[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = number;
        }
    }

    public static void increaseArray(int number, int[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] += number;
        }
    }

    public static void halfArray(int[] array) {
        int middle = array.length / 2;
        int leftSum = 0;
        int rightSum = 0;
        for (int i = 0; i < middle; i++) {
            leftSum += array[i];
        }
        for (int i = middle; i < array.length; i++) {
            rightSum += array[i];
        }

        System.out.println("Сумма левой половины: " + leftSum);
        System.out.println("Сумма правой половины: " + rightSum);

        if (leftSum > rightSum) {
            System.out.println("Сумма левой половины больше (" + leftSum + " > " + rightSum + ")");
        } else if (rightSum > leftSum) {
            System.out.println("Сумма правой половины больше (" + leftSum + " < " + rightSum + ")");
        } else {
            System.out.println("Суммы половин равны (" + leftSum + " = " + rightSum + ")");
        }
    }
}
