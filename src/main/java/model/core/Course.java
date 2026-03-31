package model.core;

import java.util.ArrayList;
import java.util.UUID;

public class Course {
  private UUID courseId;
  private String subject;
  private String courseNumber;
  private String name;
  private String description;
  private int creditHours;
  private ArrayList<CourseRequirement> courseRequirements;
  private ArrayList<Season> seasonsOffered;

  public Course(
          String subject,
          String courseNumber,
          String name,
          String description,
          int creditHours) {
    this.courseId = UUID.randomUUID();
    this.subject = subject;
    this.courseNumber = courseNumber;
    this.name = name;
    this.description = description;
    this.creditHours = creditHours;
    this.courseRequirements = new ArrayList<>();
    this.seasonsOffered = new ArrayList<>();
  }

  public Course(
          UUID courseId,
          String subject,
          String courseNumber,
          String name,
          String description,
          int creditHours,
          ArrayList<CourseRequirement> courseRequirements,
          ArrayList<Season> semestersOffered) {
    this.courseId = courseId;
    this.subject = subject;
    this.courseNumber = courseNumber;
    this.name = name;
    this.description = description;
    this.creditHours = creditHours;
    this.courseRequirements = courseRequirements;
    this.seasonsOffered = semestersOffered;
  }

  public boolean canTakeCourse(Student student) {
    for(int i=0; i<courseRequirements.size(); i++) {
      if(!courseRequirements.get(i).isFulfilled(student)) {
        return false;
      }
    }
    return true;
  }

  public UUID getCourseId() {
    return courseId;
  }

  public String getSubject() {
    return subject;
  }

  public String getCourseNumber() {
    return courseNumber;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public int getCreditHours() {
    return creditHours;
  }

  public ArrayList<CourseRequirement> getRequirements() {
    return courseRequirements;
  }

  public void addCourseRequirement(CourseRequirement courseRequirement) {
    courseRequirements.add(courseRequirement);
  }

  public void removeCourseRequirement(CourseRequirement courseRequirement) {
    courseRequirements.remove(courseRequirement);
  }

  public ArrayList<Season> getSeasonsOffered() {
    return seasonsOffered;
  }

  public void addSeasonOffered(Season season) {
    if (!seasonsOffered.contains(season)) {
      seasonsOffered.add(season);
    }
  }

  public void removeSeasonOffered(Season season) {
    seasonsOffered.remove(season);
  }

  public String subjectNumberName() {
    return subject + " " + courseNumber;
  }

  public String toString() {
    return this.subject + this.courseNumber + " " + this.name + "\n" + this.description + "\nCredit Hours: " + this.creditHours;
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof Course)) return false;
    Course other = (Course) obj;

    return this.courseId.equals(other.courseId);
  }
}
