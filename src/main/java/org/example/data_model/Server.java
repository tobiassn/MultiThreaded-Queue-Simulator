package org.example.data_model;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Server implements Runnable {

    private BlockingQueue<Task> tasks;
    private AtomicInteger waitingPeriod;

    public Server() {
        this.tasks = new LinkedBlockingQueue<>();
        this.waitingPeriod = new AtomicInteger(0);
    }

    public int getWaitingPeriod() {
        return this.waitingPeriod.get();
    }

    public void addTask(Task newTask) {
        this.tasks.add(newTask);
        this.waitingPeriod.addAndGet(newTask.getServiceTime());
    }

    public void run() {
        while (true) {
            try {
                Task currentTask = tasks.peek();

                if (currentTask != null) {

                    currentTask.setServiceTime(currentTask.getServiceTime() - 1);

                    this.waitingPeriod.decrementAndGet();

                    if (currentTask.getServiceTime() <= 0) {
                        tasks.take();
                    }
                    Thread.sleep(1000L);
                } else {
                    Thread.sleep(1000L);
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public Task[] getTasks() {
        return tasks.toArray(new Task[0]);
    }
}