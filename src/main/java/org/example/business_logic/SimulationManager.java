package org.example.business_logic;

import org.example.data_model.Server;
import org.example.data_model.Task;
import org.example.gui.MainFrame;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class SimulationManager implements Runnable {

    public int timeLimit = 100;
    public int maxProcessingTime = 10;
    public int minProcessingTime = 2;
    public int minArrivalTime = 2;
    public int maxArrivalTime = 30;
    public int numberOfServers = 3;
    public int numberOfClients = 100;
    public SelectionPolicy selectionPolicy = SelectionPolicy.SHORTEST_TIME;

    private Scheduler scheduler;
    private MainFrame frame;
    private List<Task> generatedTasks;
    private String outputFileName;

    private int totalServiceTime = 0;
    private double totalWaitingTime = 0.0;
    private int peakHour = 0;
    private int maxClientsInSystem = 0;

    public SimulationManager(int timeLimit, int minProcessingTime, int maxProcessingTime,
                             int minArrivalTime, int maxArrivalTime,
                             int numberOfServers, int numberOfClients, String outputFileName) {

        this.timeLimit = timeLimit;
        this.minProcessingTime = minProcessingTime;
        this.maxProcessingTime = maxProcessingTime;
        this.minArrivalTime = minArrivalTime;
        this.maxArrivalTime = maxArrivalTime;
        this.numberOfServers = numberOfServers;
        this.numberOfClients = numberOfClients;
        this.outputFileName = outputFileName;

        this.scheduler = new Scheduler(numberOfServers, numberOfClients);
        this.scheduler.changeStrategy(selectionPolicy);

        this.generatedTasks = new ArrayList<>();
        this.generateNRandomTasks();

        try {
            new FileWriter(outputFileName, false).close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setFrame(MainFrame frame) {
        this.frame = frame;
    }

    private void generateNRandomTasks() {
        Random random = new Random();

        for (int i = 1; i <= numberOfClients; i++) {
            int processingTime = random.nextInt(maxProcessingTime - minProcessingTime + 1) + minProcessingTime;
            int arrivalTime = random.nextInt(maxArrivalTime - minArrivalTime + 1) + minArrivalTime;

            Task task = new Task(i, arrivalTime, processingTime);
            generatedTasks.add(task);

            totalServiceTime += processingTime;
        }

        generatedTasks.sort((task1, task2) -> Integer.compare(task1.getArrivalTime(), task2.getArrivalTime()));
    }

    private void writeLogForCurrentTime(int currentTime) {
        StringBuilder log = new StringBuilder();
        log.append("Time ").append(currentTime).append("\n");

        log.append("Waiting clients: ");
        if (generatedTasks.isEmpty()) {
            log.append("0");
        } else {
            for (Task t : generatedTasks) {
                log.append(t.toString()).append(" ");
            }
        }
        log.append("\n");

        int queueNumber = 1;
        for (Server server : scheduler.getServers()) {
            log.append("Queue ").append(queueNumber).append(": ");
            Task[] tasks = server.getTasks();

            if (tasks.length == 0) {
                log.append("closed");
            } else {
                for (Task t : tasks) {
                    log.append(t.toString()).append(" ");
                }
            }
            log.append("\n");
            queueNumber++;
        }
        log.append("\n");

        try (FileWriter writer = new FileWriter(outputFileName, true)) {
            writer.write(log.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        int currentTime = 0;

        while (currentTime < timeLimit) {
            Iterator<Task> iterator = generatedTasks.iterator();

            while (iterator.hasNext()) {
                Task task = iterator.next();
                if (task.getArrivalTime() == currentTime) {
                    scheduler.dispatchTask(task);
                    iterator.remove();
                } else if (task.getArrivalTime() > currentTime) {
                    break;
                }
            }
            int currentClientsInSystem = 0;
            for (Server server : scheduler.getServers()) {
                int queueSize = server.getTasks().length;

                currentClientsInSystem += queueSize;

                if (queueSize > 1) {
                    totalWaitingTime += (queueSize - 1);
                }
            }

            if (generatedTasks.isEmpty() && currentClientsInSystem == 0) {
                writeLogForCurrentTime(currentTime);
                if (frame != null) {
                    frame.updateLiveUI(currentTime, generatedTasks, scheduler.getServers());
                }
                break;
            }

            if (currentClientsInSystem > maxClientsInSystem) {
                maxClientsInSystem = currentClientsInSystem;
                peakHour = currentTime;
            }

            writeLogForCurrentTime(currentTime);
            if (frame != null) {
                frame.updateLiveUI(currentTime, generatedTasks, scheduler.getServers());
            }

            currentTime++;
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        scheduler.stopServers();

        double averageServiceTime = (double) totalServiceTime / numberOfClients;
        double averageWaitingTime = totalWaitingTime / numberOfClients;

        //apelez metoda din interfata pentru a trimite statisticile calculate
        if (frame != null) {
            frame.displayFinalStats(averageWaitingTime, averageServiceTime, peakHour);
        }

        StringBuilder stats = new StringBuilder();
        stats.append("Average waiting time: ").append(String.format("%.2f", averageWaitingTime)).append("\n");
        stats.append("Average service time: ").append(String.format("%.2f", averageServiceTime)).append("\n");
        stats.append("Peak hour: ").append(peakHour).append("\n");

        try (FileWriter writer = new FileWriter(outputFileName, true)) {
            writer.write(stats.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}