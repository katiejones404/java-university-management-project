package model.core;

import java.util.Optional;
import java.util.UUID;

public class RequirementInfo {
  private Course course;
  private Optional<Grade> minimumGrade;
  private boolean isPrereq;
  private boolean isCoreq;

  public RequirementInfo(Course course, Optional<Grade> minimumGrade, boolean isPrereq, boolean isCoreq) {
    this.course = course;
    this.isPrereq = isPrereq;
    this.isCoreq = isCoreq;
    this.minimumGrade = minimumGrade;
  }

  public boolean isFulfilled(Student student) {
    if (this.isPrereq) {
      for (int i = 0; i < student.getTakenCourses().size(); i++) {
        FinishedCourse finishedCourse = student.getTakenCourses().get(i);
        if (finishedCourse.getCourse().getCourseId() == this.course.getCourseId()) {
          if (this.minimumGrade.isPresent()) {
            double takenGrade = finishedCourse.getGrade().getGradingPoint();
            if (takenGrade >= this.minimumGrade.get().getGradingPoint()) {
              return true;
            } else {
              return false;
            }
          } else {
            return true;
          }
        }
      }
    } else if (this.isCoreq) {
      for (int i = 0; i < student.getCurrentCourses().size(); i++) {
        Course currentCourse = student.getCurrentCourses().get(i);
        if (currentCourse.getCourseId() == this.course.getCourseId()) {
          return true;
        }
      }
    }
    return false;
  }

  public Optional<Grade> getMinimumGrade() {
    return this.minimumGrade;
  }

  public boolean getIsPrereq() {
    return this.isPrereq;
  }

  public boolean getIsCoreq() {
    return this.isCoreq;
  }

  public Course getCourse() {
    return course;
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof RequirementInfo)) return false;
    RequirementInfo other = (RequirementInfo) obj;
    return this.course.equals(other.course)
            && this.minimumGrade.equals(other.minimumGrade)
            && this.isPrereq == other.isPrereq
            && this.isCoreq == other.isCoreq;
  }
}
