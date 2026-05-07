package org.example.business_logic;

import org.example.data_model.Server;
import org.example.data_model.Task;

import java.util.List;

public class ConcreteStrategyTime implements Strategy {
    @Override
    public void addTask(List<Server> servers, Task t) {
        if(servers == null || servers.isEmpty()){
            return;
        }

        Server bestServer = servers.get(0);
        int minWaitTime = bestServer.getWaitingPeriod();

        for(Server s: servers){
            if(s.getWaitingPeriod() < minWaitTime){
                minWaitTime = s.getWaitingPeriod();
                bestServer = s;
            }
        }

        bestServer.addTask(t);

    }
}
