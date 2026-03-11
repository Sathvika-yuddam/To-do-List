import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

  class TodoListApp {
        JFrame frame;
        JTextField taskField;
        JButton addButton;
        JPanel topPanel,bottomPanel;
        DefaultListModel<String> taskModel;
        JList<String> taskList;
        JScrollPane scrollPane;
        JButton deleteButton;
        JButton clearButton;
        TodoListApp(){
         frame= new JFrame("To-Do List");
         frame.setSize(400, 400);
         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         frame.setLayout(new BorderLayout());
        // Task input
         taskField = new JTextField();
         addButton = new JButton("Add Task");
         topPanel = new JPanel(new BorderLayout());
         topPanel.add(taskField, BorderLayout.CENTER);
         topPanel.add(addButton, BorderLayout.EAST);
        // Task list
         taskModel = new DefaultListModel<>();
         taskList = new JList<>(taskModel);
         scrollPane = new JScrollPane(taskList);
        // Buttons panel
         deleteButton = new JButton("Delete Task");
         clearButton = new JButton("Clear All");
         bottomPanel = new JPanel();
         bottomPanel.add(deleteButton);
         bottomPanel.add(clearButton);
        // Add task action
         addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String task = taskField.getText().trim();

                if (!task.isEmpty()) {
                    taskModel.addElement(task);
                    taskField.setText("");
                } else {
                    JOptionPane.showMessageDialog(frame, "Enter a task!");
                }
            }
          });

        // Delete task action
         deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = taskList.getSelectedIndex();

                if (selectedIndex != -1) {
                    taskModel.remove(selectedIndex);
                } else {
                    JOptionPane.showMessageDialog(frame, "Select a task to delete");
                }
            }
         });

        // Clear all tasks
          clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                taskModel.clear();
            }
         });

        // Add components to frame
         frame.add(topPanel, BorderLayout.NORTH);
         frame.add(scrollPane, BorderLayout.CENTER);
         frame.add(bottomPanel, BorderLayout.SOUTH);

         frame.setVisible(true);
    
        }

     public static void main(String x[]){
        new  TodoListApp();
      }
    }