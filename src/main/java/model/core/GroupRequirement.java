package model.core;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class GroupRequirement {
  private int amountNeeded;
  private ArrayList<ArrayList<Course>> courses;

  public GroupRequirement() {
    this.courses = new ArrayList<>();
  }

  public GroupRequirement(int amountNeeded, ArrayList<ArrayList<Course>> courses) {
    this.amountNeeded = amountNeeded;
    this.courses = courses;
  }

  public int getAmountNeeded() {
    return amountNeeded;
  }

  public ArrayList<ArrayList<Course>> getCourses() {
    return courses;
  }

  public boolean isFulfilled(Student student, Grade passGrade) {
    return courses.stream()
            .filter(innerGroup -> innerGroup.stream()
                    .map(course -> student.getCourseStatus(course, passGrade))
                    .allMatch(status -> {
                      switch (status) {
                        case Overriden:
                        case Passed:
                          return true;
                        default:
                          return false;
                      }
                    })
            ).count() >= amountNeeded;
  }

  public ArrayList<ArrayList<Course>> getFulfillingGroups(Student student, Grade passGrade) {
    return courses.stream()
            .filter(innerGroup -> innerGroup.stream()
                    .map(course -> student.getCourseStatus(course, passGrade))
                    .allMatch(status -> {
                      switch (status) {
                        case Overriden:
                        case Passed:
                          return true;
                        default:
                          return false;
                      }
                    })
            ).limit(amountNeeded).collect(Collectors.toCollection(ArrayList::new));
  }

  public CourseStatus getCourseStatus(Student student, Grade passGrade) {
    if (isFulfilled(student, passGrade))
      return CourseStatus.Passed;

    ArrayList<CourseStatus> statuses = courses.stream()
            .map(innerGroup -> innerGroupStatus(innerGroup, student, passGrade))
            .collect(Collectors.toCollection(ArrayList::new));

    if (statuses.stream()
            .allMatch(x -> x == CourseStatus.Passed || x == CourseStatus.Overriden)) {
      return CourseStatus.Passed;
    }

    if (statuses.stream().anyMatch(x -> {
      switch (x) {
        case InProgress:
        case Overriden:
        case Passed:
          return true;
        default:
          return false;
      }
    })) {
      return CourseStatus.InProgress;
    }

    return CourseStatus.NotTaken;
  }

  public String getRequirementStatusString(Student student, Grade passGrade) {
    StringBuilder stringBuilder = new StringBuilder();

    ArrayList<ArrayList<Course>> fulfillingCourses = getFulfillingGroups(student, passGrade);
    stringBuilder.append(amountNeeded);
    stringBuilder.append(" of:\n");

    for (ArrayList<Course> group : fulfillingCourses) {
      stringBuilder.append("  "); // Add two spaces for indentation
      stringBuilder.append(CourseStatus.Passed.toString()).append(" ");
      stringBuilder.append(group.stream()
              .map(x -> x.subjectNumberName())
              .collect(Collectors.joining(", ")));
      stringBuilder.append("\n");
    }

    if (fulfillingCourses.size() == amountNeeded) return stringBuilder.toString();

    for (ArrayList<Course> group : courses) {
      if (fulfillingCourses.contains(group)) continue;

      stringBuilder.append("  "); // Two spaces for indentation
      stringBuilder.append(innerGroupStatus(group, student, passGrade).toString()).append("\n");

      for (Course course : group) {
        stringBuilder.append("    "); // Four spaces for indentation
        stringBuilder.append(student.getCourseStatus(course, passGrade).toString()).append(course.subjectNumberName()).append("\n");
      }

    }

    return stringBuilder.toString();
  }

  private CourseStatus innerGroupStatus(ArrayList<Course> innerGroup, Student student, Grade passGrade) {
    if (innerGroup.isEmpty()) return CourseStatus.Passed;

    ArrayList<CourseStatus> innerStatuses = new ArrayList<>(innerGroup.stream()
            .map(course -> student.getCourseStatus(course, passGrade))
            .collect(Collectors.toList())); // Changed Collectors.toList() here

    if (innerStatuses.stream()
            .allMatch(x -> x == CourseStatus.Passed || x == CourseStatus.Overriden)) {
      return CourseStatus.Passed;
    }

    if (innerStatuses.stream().anyMatch(x -> {
      switch (x) {
        case InProgress:
        case Overriden:
        case Passed:
          return true;
        default:
          return false;
      }
    })) {
      return CourseStatus.InProgress;
    }

    return CourseStatus.NotTaken;
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof GroupRequirement)) return false;

    GroupRequirement other = (GroupRequirement) obj;

    return this.amountNeeded == other.amountNeeded
            && this.courses.equals(other.courses);
  }

}