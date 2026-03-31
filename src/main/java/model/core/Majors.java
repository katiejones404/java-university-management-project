package model.core;

import java.util.ArrayList;
import java.util.UUID;
import java.util.Optional;

// Majors class
public class Majors {
  private ArrayList<Major> majors;
  private static Majors instance;

  private Majors() {
    majors = new ArrayList<>();
  }

  public ArrayList<Major> getMajors() {
    return majors;
  }

  public static Majors getInstance() {
    if (instance == null)
      instance = new Majors();

    return instance;
  }

  public Optional<Major> findByUUID(UUID majorId) {
    for(int i=0; i<majors.size(); i++) {
      if(majors.get(i).getMajorId().equals(majorId)) {
        return Optional.of(majors.get(i));
      }
    }
    return Optional.empty();
  }
}
