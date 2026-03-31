package model.core;

import java.util.Optional;

public enum Season {
  FALL,
  SPRING,
  SUMMER,
  WINTER;


  public String toString() {
    return name();
  }

  public static Optional<Season> fromString(String str) {
    for (Season season : Season.values()) {
      if (season.toString().equals(str)) {
        return Optional.of(season);
      }
    }
    return Optional.empty();

  }

}
