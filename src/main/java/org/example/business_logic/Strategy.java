package org.example.business_logic;

import org.example.data_model.Server;
import org.example.data_model.Task;

import java.util.List;

public interface Strategy {

    public void addTask(List<Server> servers, Task t);

}
