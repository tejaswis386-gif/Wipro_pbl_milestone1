package com.wipro.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.wipro.task.DailyTasks;

public class TestStringConcat {

    @Test
    public void testDoStringConcat() {

        DailyTasks d = new DailyTasks();

        String result = d.doStringConcat("Hello", "World");

        assertEquals("Hello World", result);
    }
}