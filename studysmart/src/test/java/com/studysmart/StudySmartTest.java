package com.studysmart;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class StudySmartTest 
{
    //Test 1: High priority when deadline is within 2 days
    @Test
    public void testHighPriorityDeadline()
    {
        assertEquals("High", StudySmart.calculatePriority(1, 1));
    }

    //Test 2: High priority when task takes 3 hours
    @Test
    public void testHighPriorityTimeTaken()
    {
        assertEquals("High", StudySmart.calculatePriority(10, 3));
    }

    //Test 3: Medium priority when deadline is within 7 days
    @Test
    public void testMediumPriorityDeadline()
    {
        assertEquals("Medium", StudySmart.calculatePriority(5, 1));
    }

    //Test 4: Medium priority when task takes 2 hours
    @Test
    public void testMediumPriorityTimeTaken()
    {
        assertEquals("Medium", StudySmart.calculatePriority(10, 2));
    }

    //Test 5: Low priority when deadline is more than 7 days and task takes less than 2 hours
    @Test
    public void testLowPriority()
    {
        assertEquals("Low", StudySmart.calculatePriority(10, 1));
    }

    //test 6: Boundary test, exactly 2 days
    @Test
    public void testDeadlineExactlyTwoDays()
    {
        assertEquals("High", StudySmart.calculatePriority(2, 1));
    }

    //test 7: Boundary test, exactly 7 days
    @Test
    public void testDeadlineExactlySevenDays()
    {
        assertEquals("Medium", StudySmart.calculatePriority(7, 1));
    }

    // Test 10: Time taken just below 3 hours
    @Test
    public void testTimeJustBelowThreeHours()
    {
        assertEquals("Medium", StudySmart.calculatePriority(10, 2.99));
    }

    // Test 11: Time taken just below 2 hours
    @Test
    public void testTimeJustBelowTwoHours()
    {
        assertEquals("Low", StudySmart.calculatePriority(10, 1.99));
    }

}
