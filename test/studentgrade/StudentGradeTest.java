package studentgrade;

import org.junit.Test;
import static org.junit.Assert.*;

public class StudentGradeTest {

    @Test
    public void testGetGrade() {
        assertEquals("A", StudentGrade.getGrade(95));
        assertEquals("B", StudentGrade.getGrade(85));
        assertEquals("F", StudentGrade.getGrade(75));
    }
    
    @Test
    public void testBoundaryValues() {
        assertEquals("A", StudentGrade.getGrade(90));
        assertEquals("B", StudentGrade.getGrade(80));
    }
}