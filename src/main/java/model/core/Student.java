package model.core;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

public class Student extends User {
  private Major major;
  private Advisor advisor;
  private ArrayList<FinishedCourse> takenCourses;
  private ArrayList<Course> currentCourses;
  private ArrayList<String> notes;

  public Student(String firstName, String middleName, String lastName, String uscID,
  String vipID, String username, Major major) {
    super(firstName, middleName, lastName, uscID, vipID, username, UUID.randomUUID());
    this.setMajor(major);
    this.setAdvisor(Advisor.getDefaultAdvisor());
    takenCourses = new ArrayList<FinishedCourse>();
    currentCourses = new ArrayList<Course>();
    notes = new ArrayList<String>();
  }

  public Student(String firstName, String middleName, String lastName, String uscID,
                 String vipID, String username, UUID userId, Major major, Advisor advisor,
                 ArrayList<FinishedCourse> takenCourses, ArrayList<Course> currentCourses, ArrayList<String> notes) {
    super(firstName, middleName, lastName, uscID, vipID, username, userId);
    this.setAdvisor(advisor);
    this.setMajor(major);
    this.setTakenCourses(takenCourses);
    this.setCurrentCourses(currentCourses);
    this.setNotes(notes);
  }

  public void overrideRequest(String courseNumber) {

  }

  public void gpaRisk(double majorGPA) {

    if (majorGPA < 2.0) {
      System.out.println("Your major GPA is below 2.0, indicating a failing risk.");
    } else {
      System.out.println("Your major GPA is above or equal to 2.0");
    }
  }

  public void changeMajorRequest(Major newMajor) {
    if (newMajor != null) {
      setMajor(newMajor);
    } else {
      System.out.println("Invalid major provided.");
    }
  }

  public double calcDegreeProgress() {
    // Calculate the total number of courses required for the major
    int totalRequiredCourses = major.getNumCourses();

    // Calculate the number of completed courses by the student
    int completedCourses = takenCourses.size();

    // Calculate the degree progress as a percentage
    double degreeProgress = (double) completedCourses / totalRequiredCourses * 100.0;

    return degreeProgress;
  }

  public double calcNonMajorDegreeProgress(String major) {
    return 0.0;
  }

  public boolean failRisk() {
    double gpa = calcGPA();
    return gpa < 2.0; // GPA failure risk 
  }

  public double calcGPA() {
    if (takenCourses.isEmpty()) {
      return 0.0; // Assuming GPA is 0 if no courses are taken
    }

    double totalPoints = 0.0;
    int totalCourses = 0;

    for (FinishedCourse course : takenCourses) {
      Grade grade = course.getGrade();
      double gradePoints = grade.getGradingPoint();

      totalPoints += gradePoints;
      totalCourses++;
    }

    if (totalCourses == 0) {
      return 0.0; // Avoid division by zero
    }

    return totalPoints / totalCourses;
  }


  public double calcMajorGPA() {
    if (takenCourses.isEmpty()) {
      return 0.0; // Assuming GPA is 0 if no courses are taken
    }

    double totalPoints = 0.0;
    int totalCourses = 0;

    for (FinishedCourse course : takenCourses) {
      if (course.getCourse().getCourseId().equals(" ")) {
        Grade grade = course.getGrade();
        double gradePoints = grade.getGradingPoint();
        if (grade == Grade.W) {
          continue; //Skip withdrawn courses
        } else if (grade == Grade.WF) {

        }
        totalPoints += gradePoints;
        totalCourses++;
      }
    }

    if (totalCourses == 0) {
      return 0.0; // Avoid division by zero
    }

    return totalPoints / totalCourses;
  }


  public Major getMajor() {
    return this.major;
  }

  public void setMajor(Major major) {
    this.major = major;
  }

  public Advisor getAdvisor() {
    return this.advisor;
  }

  public void setAdvisor(Advisor advisor) {
    this.advisor = advisor;
  }

  public ArrayList<FinishedCourse> getTakenCourses() {
    return this.takenCourses;
  }

  public void setTakenCourses(ArrayList<FinishedCourse> takenCourses) {
    this.takenCourses = takenCourses;
  }

  public void addTakenCourse(FinishedCourse takenCourse) {
    takenCourses.add(takenCourse);
  }

  public void removeTakenCourse(FinishedCourse takenCourse) {
    takenCourses.remove(takenCourse);
  }

  public ArrayList<Course> getCurrentCourses() {
    return this.currentCourses;
  }

  public void setCurrentCourses(ArrayList<Course> currentCourses) {
    this.currentCourses = currentCourses;
  }

  public void addCurrentCourse(Course course) {
    currentCourses.add(course);
  }

  public void removeCurrentCourse(Course course) {
    currentCourses.remove(course);
  }

  public CourseStatus getCourseStatus(Course course) {
    return getCourseStatus(course, Grade.D);
  }

  public void setNotes(ArrayList<String> notes) {
    this.notes = notes;
  }

  public ArrayList<String> getNotes() {
    return this.notes;
  }

  public void addNote(String note) {
    this.notes.add(note);
  }

  public void removeNote(String note) {
    this.notes.remove(note);
  }

  public CourseStatus getCourseStatus(Course course, Grade passGrade) {
    if (currentCourses.contains(course))
      return CourseStatus.InProgress;
    Optional<FinishedCourse> takenCourse = takenCourses.stream()
            .filter(x -> x.getCourse().equals(course))
            .findFirst();

    if (!takenCourse.isPresent())
      return CourseStatus.NotTaken;

    return takenCourse.get().getGrade().compare(passGrade) >= 0 ? CourseStatus.Passed : CourseStatus.Failed;
  }

  public String getMajorStatus(Major major) {
    StringBuilder stringBuilder = new StringBuilder();

    stringBuilder.append(major.getName());
    stringBuilder.append('\n');

    for (CourseGroup group : major.getCourseGroups()) {
      stringBuilder.append("  "); // Add two spaces for indentation
      stringBuilder.append(group.getCourseGroupStatusString(this)).append("\n");
    }

    return stringBuilder.toString();
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof Student)) return false;
    Student other = (Student) obj;

    return super.equals(other);
  }
}
