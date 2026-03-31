package model.core;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

public class Courses {
  private ArrayList<Course> courses;
  private static Courses instance;

  public Courses() {
    this.courses = new ArrayList<>();
  }

  public ArrayList<Course> getCourses() {
    return this.courses;
  }

  public static Courses getInstance() {
    if (instance == null) {
      instance = new Courses();
    }
    return instance;
  }

  public Optional<Course> findByUUID(UUID courseId) {
    for(int i=0; i<courses.size(); i++) {
      if(courses.get(i).getCourseId().equals(courseId)) {
        return Optional.of(courses.get(i));
      }
    }
    return Optional.empty();
  }
}
