package model.test;

import model.core.Season;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SeasonTest {

  @Test
  public void testFromStringValid() {
    assertEquals(Season.FALL, Season.fromString("FALL").orElse(null));
    assertEquals(Season.SPRING, Season.fromString("SPRING").orElse(null));
    assertEquals(Season.SUMMER, Season.fromString("SUMMER").orElse(null));
    assertEquals(Season.WINTER, Season.fromString("WINTER").orElse(null));
  }

  @Test
  public void testFromStringInvalid() {
    assertFalse(Season.fromString("AUTUMN").isPresent());
    assertFalse(Season.fromString("SUMMERTIME").isPresent());
    assertFalse(Season.fromString("SPRINGTIME").isPresent());
    assertFalse(Season.fromString("WINTERTIME").isPresent());
    assertFalse(Season.fromString("").isPresent());
    assertFalse(Season.fromString(null).isPresent());
  }

  @Test
  public void testToString() {
    assertEquals("FALL", Season.FALL.toString());
    assertEquals("SPRING", Season.SPRING.toString());
    assertEquals("SUMMER", Season.SUMMER.toString());
    assertEquals("WINTER", Season.WINTER.toString());
  }
}
