/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.todolist;

import java.util.ArrayList;

/**
 *
 * @author ishan
 */
public class ToDoList {

     // sample data list
    static ArrayList<String> tasks = new ArrayList<>();
    static {
        tasks.add("Study");
        tasks.add("Gym");
        tasks.add("Java");
    }
    

    public static void addTask(String task) {
        tasks.add(task);
    }
    public static boolean containsTask(String task) {
        return tasks.contains(task);
    }

    public static boolean updateTask(String oldTask, String newTask) {
//        throw new UnsupportedOperationException("Not supported yet."); 
        int index = tasks.indexOf(oldTask);
        tasks.set(index, newTask);
        return true;
    }

    public static boolean deleteTask(String task) {
//        throw new UnsupportedOperationException("Not supported yet."); 
       return tasks.remove(task);
    }

    public static boolean markComplete(String task) {
//        throw new UnsupportedOperationException("Not supported yet."); 
        int index = tasks.indexOf(task);
 
        tasks.set(index, task + " (Done)");
        return true;
    }
    
  

    
     
}
