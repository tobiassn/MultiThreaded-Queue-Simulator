package org.example.business_logic;

import org.example.data_model.Server;
import org.example.data_model.Task;

import java.util.List;

public class ConcreteStrategyQueue implements Strategy{
    @Override
    public void addTask(List<Server> servers, Task t) {
        if(servers == null || servers.isEmpty()){
            return;
        }

        Server bestServer= servers.get(0);
        int minQueueSize = bestServer.getTasks().length;

        for(Server s: servers){
            if(s.getTasks().length < minQueueSize){
                minQueueSize = s.getTasks().length;
                bestServer = s;
            }
        }

        bestServer.addTask(t);
    }
}
