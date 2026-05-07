package org.example.data_model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ServerTest {

    @Test
    public void testAddTaskIncreasesWaitingPeriod() {
        Server server = new Server();
        Task client1 = new Task(1, 0, 5);
        Task client2 = new Task(2, 0, 3);

        server.addTask(client1);
        server.addTask(client2);

        assertEquals(8, server.getWaitingPeriod(), "Total waiting time should be the sum of the service times");
    }
}