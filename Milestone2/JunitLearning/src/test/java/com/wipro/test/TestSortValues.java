package com.wipro.test;

import static org.junit.Assert.assertArrayEquals;

import org.junit.Test;

import com.wipro.task.DailyTasks;

public class TestSortValues {

    @Test
    public void testSortValues() {

        DailyTasks d = new DailyTasks();

        int[] input = {5, 2, 8, 1};

        int[] expected = {1, 2, 5, 8};

        assertArrayEquals(expected, d.sortValues(input));
    }
}