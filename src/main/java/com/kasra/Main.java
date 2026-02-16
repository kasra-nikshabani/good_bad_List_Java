package com.kasra;
import java.util.ArrayList;
import java.util.Scanner;

class ClassManager {
    private ArrayList<String> good;
    private ArrayList<String> bad;

    public ClassManager(){
        good = new ArrayList<>();
        bad = new ArrayList<>();
    }
    public void addGood(String name){
        good.add(name);
    }
    public void addBad(String name){
        bad.add(name);
    }
    public void printGoodCount(){
        System.out.println(good.size());
    }
    public void printBadCount(){
        System.out.println(bad.size());
    }
    public void clearGood(){
        good.clear();
    }
    public void clearBad(){
        bad.clear();
    }
    public void printGood(int n){
        if (n > good.size()){
            System.out.println("not available!");
        }else {
            System.out.println(good.get(n - 1));
        }
    }
    public void printBad(int n){
        if (n > bad.size()){
            System.out.println("not available!");
        }else {
            System.out.println(bad.get(n - 1));
        }
    }

    public boolean execute(String line){
        String[] parts = line.split(" ");
        int cmd = Integer.parseInt(parts[0]);

        switch (cmd){
            case 1:
                addGood(parts[1]);
                break;
            case 2:
                addBad(parts[1]);
                break;
            case 3:
                printGoodCount();
                break;
            case 4:
                printBadCount();
                break;
            case 5:
                clearGood();
                break;

            case 6:
                clearBad();
                break;

            case 7:
                printGood(Integer.parseInt(parts[1]));
                break;

            case 8:
                printBad(Integer.parseInt(parts[1]));
                break;

            case 9:
                return false;
        }
        return true;
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ClassManager manager = new ClassManager();

        while (true) {

            String line = sc.nextLine().trim();

            if (!manager.execute(line)) {
                break;
            }
        }

        sc.close();
    }
}
