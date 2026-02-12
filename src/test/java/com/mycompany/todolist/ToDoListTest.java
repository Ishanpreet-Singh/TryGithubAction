/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.todolist;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author ishan
 */
public class ToDoListTest {

     @Test
    public void testAddTask() {
        System.out.println("testAddTask");
//        ToDoList td =new ToDoList();
        //assertEquals(true,ToDoList.addTask("Homework"));
        ToDoList.addTask("Homework");
        //assertEquals(true,ToDoList.addTask("Homework"));
        assertEquals(true, ToDoList.containsTask("Homework"));
        
        

    }
    
    @Test
    public void testUpdateTask() {
//        ToDoList td =new ToDoList();
        boolean updated = ToDoList.updateTask("Study", "Study Java");
//        assertEquals(true,ToDoList.updateTask("Study", "Study Java"));
        assertEquals(true, updated);
        assertEquals(true, ToDoList.containsTask("Study Java"));
    }
    
    
    
    @Test
    public void testDeleteTask() {
//          ToDoList td =new ToDoList();
        System.out.println("testDeleteTask");
//        assertEquals(true,ToDoList.deleteTask("Study", "Study Java"));
        boolean deleted = ToDoList.deleteTask("Gym");

        assertEquals(true, deleted);
        assertEquals(false, ToDoList.containsTask("Gym"));
    }

    
    
    @Test
    public void testMarkComplete() {
        System.out.println("testMarkComplete");

        boolean marked = ToDoList.markComplete("Java");
//        assertEquals(true,ToDoList.markcomplete("Java"));
        assertEquals(true, marked);
  
    }
}