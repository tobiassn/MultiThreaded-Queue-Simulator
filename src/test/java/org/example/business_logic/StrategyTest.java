package org.example.business_logic;

import org.example.data_model.Server;
import org.example.data_model.Task;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StrategyTest {

    @Test
    public void testTimeStrategyPicksServerWithMinimumWaitingTime() {
        List<Server> servers = new ArrayList<>();
        Server server1 = new Server();
        Server server2 = new Server();
        Server server3 = new Server();

        server1.addTask(new Task(1, 0, 10));
        server2.addTask(new Task(2, 0, 2));
        server3.addTask(new Task(3, 0, 5));

        servers.add(server1);
        servers.add(server2);
        servers.add(server3);

        ConcreteStrategyTime timeStrategy = new ConcreteStrategyTime();
        Task taskNou = new Task(4, 1, 3);

        timeStrategy.addTask(servers, taskNou);

        assertEquals(5, server2.getWaitingPeriod(), "The task should be added to the server with the minimum waiting time");
    }

    @Test
    public void testQueueStrategyPicksServerWithMinimumClients() {
        List<Server> servers = new ArrayList<>();
        Server server1 = new Server();
        Server server2 = new Server();
        Server server3 = new Server();

        server1.addTask(new Task(1, 0, 2));
        server1.addTask(new Task(2, 0, 2));

        server3.addTask(new Task(3, 0, 5));

        servers.add(server1);
        servers.add(server2);
        servers.add(server3);

        ConcreteStrategyQueue queueStrategy = new ConcreteStrategyQueue();
        Task taskNou = new Task(4, 1, 3);

        queueStrategy.addTask(servers, taskNou);

        assertEquals(1, server2.getTasks().length, "The task should be added to the server with the shortest queue");
    }
}