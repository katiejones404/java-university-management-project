package model.core;

public enum CourseStatus {
  NotTaken,
  InProgress,
  Passed,
  Failed,
  Overriden;

  public String toString() {
    switch (this) {
      case NotTaken:
        return "-";
      case InProgress:
        return "~";
      case Passed:
        return "✓";
      case Failed:
        return "X";
      case Overriden:
        return "O";
      default:
        return "StatusNotFound";
    }
  }
}