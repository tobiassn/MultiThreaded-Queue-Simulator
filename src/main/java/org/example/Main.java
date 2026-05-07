package org.example;

import org.example.business_logic.SimulationManager;
import org.example.gui.MainFrame;

public class Main {
    public static void main(String[] args) {

        new MainFrame();

       /** System.out.println("Incepem rularea testelor...");

        //Test 1
        //timeLimit = 60, minProc = 2, maxProc = 4, minArr = 2, maxArr = 30, servers = 2, clients = 4
        SimulationManager test1 = new SimulationManager(60, 2, 4, 2, 30, 2, 4, "log_test1.txt");
        Thread t1 = new Thread(test1);
        t1.start();

        //Ca sa nu se amestece fisierele si rezultatele, asteptam sa se termine testul 1 inainte sa incepem testul 2
        try {
            t1.join();
            System.out.println("Test 1 finalizat! Rezultatul este in log_test1.txt");

            //Test 2
            //timeLimit = 60, minProc = 1, maxProc = 7, minArr = 2, maxArr = 40, servers = 5, clients = 50
            SimulationManager test2 = new SimulationManager(60, 1, 7, 2, 40, 5, 50, "log_test2.txt");
            Thread t2 = new Thread(test2);
            t2.start();
            t2.join();
            System.out.println("Test 2 finalizat! Rezultatul este in log_test2.txt");

            //Test 3
            //timeLimit = 200, minProc = 3, maxProc = 9, minArr = 10, maxArr = 100, servers = 20, clients = 1000
            SimulationManager test3 = new SimulationManager(200, 3, 9, 10, 100, 20, 1000, "log_test3.txt");
            Thread t3 = new Thread(test3);
            t3.start();
            t3.join();
            System.out.println("Test 3 finalizat! Rezultatul este in log_test3.txt");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Toate testele au fost generate cu succes!");*/
    }
}