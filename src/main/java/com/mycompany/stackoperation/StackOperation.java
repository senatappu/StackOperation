package com.mycompany.stackoperation;

import java.util.Stack;

import java.util.*;

public class StackOperation {

    public static void main(String args[]) {

        Stack s = new Stack();

        int choice, x, y;

        while (true) {

            Scanner sc = new Scanner(System.in);

            System.out.println("-----Stack Operations");

            System.out.println();

            System.out.println("---Menu---");

            System.out.println("1.Create Stack\n2.Push element\n3.Search element\n4.Pop element\n5.Display\n6.Exit");

            System.out.println("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Stack st = new Stack();

                    System.out.println("Stack is Created!!!!");

                    break;

                case 2:
                    System.out.println("Push the element into Stack: ");

                    x = sc.nextInt();

                    s.push(x);

                    System.out.println("Push Stack items are: " + s);

                    break;

                case 3:
                    System.out.println("Search element are ");

                    y = sc.nextInt();

                    System.out.println("Element found at index : " + s.search(y));

                    break;

                case 4:
                    s.pop();

                    System.out.println("Stack items are " + s);

                    break;

                case 5:
                    System.out.println("Stack are " + s);

                    break;

                case 6:
                    System.exit(0);

                    break;

            }

        }

    }

}
