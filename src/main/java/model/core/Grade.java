package model.core;

import java.util.Optional;

public enum Grade {
  A,
  A_TR,
  BP,
  BP_TR,
  B,
  B_TR,
  CP,
  CP_TR,
  C,
  DP,
  D,
  WF,
  W,
  FN,
  F;

  public double getGradingPoint() {
    switch (this) {
      case A:
      case A_TR:
        return 4.0;

      case BP:
      case BP_TR:
        return 3.5;
      case B:
      case B_TR:
        return 3.0;
      case CP:
      case CP_TR:
        return 2.5;
      case C:
        return 2.0;
      case DP:
        return 1.5;
      case D:
        return 1.0;
      case F:
      case FN:
      case WF:
        return 0.0;
      case W:
        return -1.0;
    }
    return 0.0;
  }

  public String toString() {
    switch (this) {
      case A:
        return "A";
      case A_TR:
        return "A_TR";
      case BP:
        return "B+";
      case BP_TR:
        return "B+_TR";
      case B:
        return "B";
      case B_TR:
        return "B_TR";
      case CP:
        return "C+";
      case CP_TR:
        return "C+_TR";
      case C:
        return "C";
      case DP:
        return "D+";
      case D:
        return "D";
      case WF:
        return "WF";
      case W:
        return "W";
      case FN:
        return "FN";
      case F:
        return "F";
    }
    return "Grade string not found";
  }

  public int compare(Grade other) {
    double cmp = this.getGradingPoint() - other.getGradingPoint();
    if (cmp > 0.0) return 1;
    else if (cmp == 0.0) return 0;
    return -1;
  }
}
