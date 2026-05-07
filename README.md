# Queue Management System Simulation

This application simulates the flow of customers in a store or service point, monitoring how they are distributed among cashiers in real time. The system is designed to analyze the efficiency of different queuing strategies and provides a clear picture of waiting times through a visual interface and detailed activity logs.

---

## Main Features

### Configuration Panel and Graphical Interface
- Full Control: The user can enter all necessary parameters through the graphical interface: simulation time limit, number of customers, number of cashiers, and the time intervals for processing or arrival.
- Live Visualization: The application features a dynamic window where you can see how customers move every second, who is in line, and which queues are more crowded.
- Strategy Selection: From the visual menu, you can choose the distribution mode: either to the queue with the fewest people or to the queue that clears the fastest.

### Logging and Reporting System
- Detailed Text Journal: In addition to the graphical window, the application automatically writes the exact state of the store for each second of the simulation into a text file (log).
- Queue Monitoring: In the log file, you can see exactly which customer is at each cashier, their remaining processing time, and the list of customers waiting to enter the system.
- Final Statistics: At the end of the simulation, the system automatically calculates the average waiting time, the average service time, and the peak hour (the moment when there were the most people in the store).

---

## Application Workflow

### Phase 1: Configuration via Interface
The user starts the application and fills in the data in the main window. After pressing the start button, the system automatically generates a list of customers with random arrival times within the requested range.

### Phase 2: Simulation and Log Generation
While the graphical interface displays the movement of customers, the output file is generated in the background.

Example of structure in the activity journal:

Time 10
Waiting clients: (5, 11, 3) (6, 12, 4)
Queue 1: (2, 5, 2) (4, 8, 5)
Queue 2: (1, 4, 1)
Queue 3: closed

### Phase 3: Results Analysis
When all customers have been processed, the graphical interface displays a message with the final results, and the log file receives the final lines with the calculated performance indicators.

---

## Implementation and Architecture

The application is built using Java and is based on solid code organization concepts:

- Time Management: The system uses a global clock that advances second by second, synchronizing all activities in the program.
- Multithreading: Each service queue operates as an independent worker, allowing for the simultaneous processing of multiple customers, just like in a real supermarket.
- Data Safety: To avoid errors when multiple parts of the program try to modify the queues at the same time, special data structures were used to guarantee information integrity.
- Flexible Strategies: The code is separated so that the logic for choosing a queue can be easily changed without affecting how customers are drawn on the screen or how reports are written.

---

## How to Use
1. Run the main class of the project.
2. Enter the desired values in the text fields of the window that appears.
3. Choose the distribution strategy from the menu.
4. Press the start button and follow the evolution on the screen.
5. After completion, check the output file generated in the project folder for the full report.