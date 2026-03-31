package model.core;

public class FinishedCourse {
  private Course course;
  private Grade grade;
  private Semester semester;

  public FinishedCourse(Course course, Grade grade, Semester semester) {
    this.course = course;
    this.grade = grade;
    this.semester = semester;
  }

  public Grade getGrade() {
    return this.grade;
  }

  public Course getCourse() {
    return this.course;
  }

  public Semester getSemester() {
    return this.semester;
  }

  public void setGrade(Grade grade) {
    this.grade = grade;
  }

  public void setCourse(Course course) {
    this.course = course;
  }

  public void setSemester(Semester semester) {
    this.semester = semester;
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof FinishedCourse)) return false;
    FinishedCourse other = (FinishedCourse) obj;

    return this.course.equals(other.course)
            && this.grade.equals(other.grade)
            && this.semester.equals(other.semester);
  }
}
