package model.core;

public class Semester {
  private Season season;
  private int year;

  // Constructor with parameters
  public Semester(Season season, int year) {
    this.season = season;
    this.year = year;
  }


  public Season getSeason() {
    return this.season;
  }

  public int getYear() {
    return this.year;
  }

  public void setSeason(Season season) {
    this.season = season;
  }

  public void setYear(int year) {
    if (year > 2000 && year < 2050) {
      this.year = year;
    }
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof Semester)) return false;

    Semester other = (Semester) obj;
    return this.season == other.season
            && this.year == other.year;
  }
}
