package model.test;

import model.core.CourseStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CourseStatusTest {

  @Test
  public void testToString() {
    assertEquals("-", CourseStatus.NotTaken.toString());
    assertEquals("~", CourseStatus.InProgress.toString());
    assertEquals("✓", CourseStatus.Passed.toString());
    assertEquals("X", CourseStatus.Failed.toString());
    assertEquals("O", CourseStatus.Overriden.toString());
  }


}
