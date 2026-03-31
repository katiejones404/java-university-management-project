package model.core;

import java.util.ArrayList;
import java.util.UUID;
import java.util.Optional;

public class Students {
  private ArrayList<Student> students;
  private static Students instance;

  private Students() {
    students = new ArrayList<>();
  }

  public ArrayList<Student> getStudents() {
    return students;
  }

  public static Students getInstance() {
    if (instance == null)
      instance = new Students();

    return instance;
  }

  public Optional<Student> findByUUID(UUID userId) {
    for(int i=0; i<students.size(); i++) {
      if(students.get(i).getUserId().equals(userId)) {
        return Optional.of(students.get(i));
      }
    }
    return Optional.empty();
  }
}