package org.example.gui;

import org.example.business_logic.SelectionPolicy;
import org.example.business_logic.SimulationManager;
import org.example.data_model.Server;
import org.example.data_model.Task;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainFrame extends JFrame {

    private JPanel mainPanel;

    private JTextField timeLimitField;
    private JTextField minProcTimeField;
    private JTextField maxProcTimeField;
    private JTextField minArrTimeField;
    private JTextField maxArrTimeField;
    private JTextField noServersField;
    private JTextField noClientsField;

    private JComboBox<SelectionPolicy> policyComboBox;
    private JButton startButton;

    private JLabel timeLabel;
    private JPanel waitingClientsPanel;
    private JPanel queuesPanel;

    private JLabel avgWaitingLabel;
    private JLabel avgServiceLabel;
    private JLabel peakHourLabel;

    public MainFrame() {
        super("Market Queue Simulator");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1000, 700);
        this.setLocationRelativeTo(null);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        initControlPanel();
        initDisplayPanel();

        setupListeners();

        this.add(mainPanel);
        this.setVisible(true);
    }

    private void initControlPanel() {
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(9, 2, 10, 10));

        leftPanel.setBorder(BorderFactory.createTitledBorder("Simulation Settings"));

        leftPanel.add(new JLabel("Time Limit:"));
        timeLimitField = new JTextField("60");
        leftPanel.add(timeLimitField);

        leftPanel.add(new JLabel("Min Processing Time:"));
        minProcTimeField = new JTextField("2");
        leftPanel.add(minProcTimeField);

        leftPanel.add(new JLabel("Max Processing Time:"));
        maxProcTimeField = new JTextField("4");
        leftPanel.add(maxProcTimeField);

        leftPanel.add(new JLabel("Min Arrival Time:"));
        minArrTimeField = new JTextField("2");
        leftPanel.add(minArrTimeField);

        leftPanel.add(new JLabel("Max Arrival Time:"));
        maxArrTimeField = new JTextField("30");
        leftPanel.add(maxArrTimeField);

        leftPanel.add(new JLabel("Number of Servers:"));
        noServersField = new JTextField("2");
        leftPanel.add(noServersField);

        leftPanel.add(new JLabel("Number of Clients:"));
        noClientsField = new JTextField("4");
        leftPanel.add(noClientsField);

        leftPanel.add(new JLabel("Selection Policy:"));
        policyComboBox = new JComboBox<>(SelectionPolicy.values());
        leftPanel.add(policyComboBox);

        leftPanel.add(new JLabel("Ready?"));
        startButton = new JButton("Start Simulation");
        leftPanel.add(startButton);

        mainPanel.add(leftPanel, BorderLayout.WEST);
    }

    private void initDisplayPanel() {
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createTitledBorder("Live Simulation Visuals"));

        JPanel topInfoPanel = new JPanel();
        topInfoPanel.setLayout(new BorderLayout());

        timeLabel = new JLabel("Time: 0");
        timeLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 5, 0));
        topInfoPanel.add(timeLabel, BorderLayout.NORTH);

        waitingClientsPanel = new JPanel();
        waitingClientsPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        waitingClientsPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 20, 5));

        JScrollPane waitingScroll = new JScrollPane(waitingClientsPanel);
        waitingScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        waitingScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        waitingScroll.setBorder(BorderFactory.createEmptyBorder());

        waitingScroll.setPreferredSize(new java.awt.Dimension(0, 70));

        topInfoPanel.add(waitingScroll, BorderLayout.CENTER);

        rightPanel.add(topInfoPanel, BorderLayout.NORTH);

        queuesPanel = new JPanel();
        queuesPanel.setLayout(new BoxLayout(queuesPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(queuesPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new GridLayout(1, 3));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Final Statistics"));

        avgWaitingLabel = new JLabel("Avg Waiting: -");
        avgServiceLabel = new JLabel("Avg Service: -");
        peakHourLabel = new JLabel("Peak Hour: -");

        statsPanel.add(avgWaitingLabel);
        statsPanel.add(avgServiceLabel);
        statsPanel.add(peakHourLabel);

        rightPanel.add(statsPanel, BorderLayout.SOUTH);

        mainPanel.add(rightPanel, BorderLayout.CENTER);
    }

    private void setupListeners() {
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int timeLimit = Integer.parseInt(timeLimitField.getText());
                    int minProcTime = Integer.parseInt(minProcTimeField.getText());
                    int maxProcTime = Integer.parseInt(maxProcTimeField.getText());
                    int minArrTime = Integer.parseInt(minArrTimeField.getText());
                    int maxArrTime = Integer.parseInt(maxArrTimeField.getText());
                    int noServers = Integer.parseInt(noServersField.getText());
                    int noClients = Integer.parseInt(noClientsField.getText());

                    if (minProcTime > maxProcTime || minArrTime > maxArrTime) {
                        JOptionPane.showMessageDialog(MainFrame.this, "Timpul minim nu poate fi mai mare decat cel maxim!");
                        return;
                    }

                    startButton.setEnabled(false);

                    avgWaitingLabel.setText("Avg Waiting: -");
                    avgServiceLabel.setText("Avg Service: -");
                    peakHourLabel.setText("Peak Hour: -");

                    SimulationManager manager = new SimulationManager(
                            timeLimit, minProcTime, maxProcTime,
                            minArrTime, maxArrTime, noServers, noClients, "log_gui.txt"
                    );

                    manager.setFrame(MainFrame.this);
                    ExecutorService executor = Executors.newSingleThreadExecutor();
                    executor.execute(manager);
                    JOptionPane.showMessageDialog(MainFrame.this, "Simularea a inceput in fundal! Poti verifica fisierul log_gui.txt");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(MainFrame.this, "Te rog sa introduci doar numere in casute!");
                }
            }
        });
    }

    public void updateLiveUI(int currentTime, List<Task> waitingTasks, List<Server> servers) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                timeLabel.setText("Time: " + currentTime);

                waitingClientsPanel.removeAll();
                for (Task t : waitingTasks) {
                    JLabel taskLabel = new JLabel(t.toString());
                    taskLabel.setBorder(BorderFactory.createLineBorder(java.awt.Color.BLACK));
                    waitingClientsPanel.add(taskLabel);
                }

                queuesPanel.removeAll();
                int qId = 1;
                for (Server server : servers) {
                    JPanel singleQueuePanel = new JPanel();
                    singleQueuePanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
                    singleQueuePanel.setBorder(BorderFactory.createTitledBorder("Queue " + qId));

                    Task[] tasks = server.getTasks();
                    if (tasks.length == 0) {
                        singleQueuePanel.add(new JLabel("Closed"));
                    } else {
                        for (Task t : tasks) {
                            JLabel taskLabel = new JLabel(t.toString());
                            taskLabel.setBorder(BorderFactory.createLineBorder(java.awt.Color.BLUE));
                            singleQueuePanel.add(taskLabel);
                        }
                    }
                    queuesPanel.add(singleQueuePanel);
                    qId++;
                }

                waitingClientsPanel.revalidate();
                waitingClientsPanel.repaint();
                queuesPanel.revalidate();
                queuesPanel.repaint();
            }
        });
    }

    public void displayFinalStats(double avgWait, double avgSer, int peak) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                avgWaitingLabel.setText("Avg Waiting: " + String.format("%.2f", avgWait));
                avgServiceLabel.setText("Avg Service: " + String.format("%.2f", avgSer));
                peakHourLabel.setText("Peak Hour: " + peak);

                startButton.setEnabled(true);
            }
        });
    }
}