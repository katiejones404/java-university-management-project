package model.core;

import java.util.ArrayList;

public class CourseRequirement {
  private ArrayList<RequirementInfo> courses;

  public CourseRequirement() {
    this.courses = new ArrayList<>();
  }

  public CourseRequirement(ArrayList<RequirementInfo> courses) {
    this.setCourses(courses);
  }

  public boolean isFulfilled(Student student) {
    for (int i = 0; i < courses.size(); i++) {
      if (courses.get(i).isFulfilled(student) == false) {
        return false;
      }
    }
    return true;
  }

  public ArrayList<RequirementInfo> getCourses() {
    return courses;
  }

  public void setCourses(ArrayList<RequirementInfo> courses) {
    this.courses = courses;
  }

  public void addCourse(RequirementInfo requirementInfo) {
    courses.add(requirementInfo);
  }

  public void removeCourse(RequirementInfo requirementInfo) {
    courses.remove(requirementInfo);
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof CourseRequirement)) return false;
    CourseRequirement other = (CourseRequirement) obj;
    return this.courses.equals(other.courses);
  }
}
