package model.test;

import model.core.Grade;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GradeTest {

  @Test
  public void testGetGradingPoint() {
    Assertions.assertEquals(4.0, Grade.A.getGradingPoint());
    assertEquals(3.5, Grade.BP_TR.getGradingPoint());
    assertEquals(2.0, Grade.C.getGradingPoint());
    assertEquals(1.0, Grade.D.getGradingPoint());
    assertEquals(0.0, Grade.F.getGradingPoint());
    assertEquals(-1.0, Grade.W.getGradingPoint());
  }

  @Test
  public void testToString() {
    assertEquals("A", Grade.A.toString());
    assertEquals("B+_TR", Grade.BP_TR.toString());
    assertEquals("C", Grade.C.toString());
    assertEquals("D", Grade.D.toString());
    assertEquals("F", Grade.F.toString());
    assertEquals("W", Grade.W.toString());
  }

  @Test
  public void testCompare() {
    assertTrue(Grade.A.compare(Grade.BP) > 0);
    assertTrue(Grade.C.compare(Grade.CP) < 0);
    assertEquals(0, Grade.F.compare(Grade.FN));
  }
}
