package model.core;

import java.util.UUID;
import java.util.ArrayList;
import java.util.Optional;

public class CourseGroups {
  private ArrayList<CourseGroup> courseGroups;
  private static CourseGroups instance;

  private CourseGroups() {
    courseGroups = new ArrayList<>();
  }

  public static CourseGroups getInstance() {
    if (instance == null) {
      instance = new CourseGroups();
    }
    return instance;
  }

  public ArrayList<CourseGroup> getCourseGroups() {
    return courseGroups;
  }

  public Optional<CourseGroup> findByUUID(UUID groupId) {
    for(int i=0; i<courseGroups.size(); i++) {
      if(courseGroups.get(i).getGroupId().equals(groupId)) {
        return Optional.of(courseGroups.get(i));
      }
    }
    return Optional.empty();
  }
}
