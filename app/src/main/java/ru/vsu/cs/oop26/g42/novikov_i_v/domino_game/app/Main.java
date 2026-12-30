package ru.vsu.cs.oop26.g42.novikov_i_v.domino_game.app;

import ru.vsu.cs.oop26.g42.novikov_i_v.domino_game.core.Example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.printf("Enter a: ");
        int a = scan.nextInt();
        System.out.printf("Result is: %d%n", Example.solve(a));
    }
}
