package model.core;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

public class Major {
  private UUID majorId;
  private String name;
  private String school;
  private double minGPA;
  private ArrayList<CourseGroup> courseGroups;

  public Major(UUID majorId, String name, String school, double minGPA, ArrayList<CourseGroup> courseGroups) {
    this.majorId = majorId;
    this.name = name;
    this.school = school;
    this.minGPA = minGPA;
    this.courseGroups = courseGroups;
  }

  // Getters
  public String getName() {
    return this.name;
  }

  public String getSchool() {
    return this.school;
  }

  public double getMinGPA() {
    return this.minGPA;
  }

  public UUID getMajorId() {
    return this.majorId;
  }

  public ArrayList<CourseGroup> getCourseGroups() {
    return this.courseGroups;
  }

  // Setters
  public void setName(String name) {
    if (name != null) {
      this.name = name;
    }
  }

  public void setSchool(String school) {
    if (school != null) {
      this.school = school;
    }
  }

  public void setCourseGroups(ArrayList<CourseGroup> courseGroups) {
    this.courseGroups = courseGroups;
  }

  public void setMinGPA(double minGPA) {
    if (minGPA > 0) {
      this.minGPA = minGPA;
    }
  }

  public void setMajorId(UUID uuid) {
    this.majorId = uuid;
  }

  public void addCourseGroup(CourseGroup courseGroup) {
    this.courseGroups.add(courseGroup);
  }

  public void removeCourseGroup(CourseGroup courseGroup) {
    this.courseGroups.remove(courseGroup);
  }

  public int getNumCourses() {
    UUID targetMajorId = this.majorId; // Use this major's ID for number of courses
    Majors majors = Majors.getInstance(); // Assuming Majors is a singleton
    Optional<Major> optionalMajor = majors.findByUUID(targetMajorId);
    if (optionalMajor.isPresent()) {
        Major major = optionalMajor.get();
        switch (major.getMajorId().toString()) {
            case "8b6e42ed-4f60-4720-b97f-f576f8a9aaa5":
                return 47; //CS
            case "5ed4cf0e-aebd-410f-81a8-e61a86b499dd":
                return 44; //CIS
            default:
                return 0; // Default value if major ID is not recognized
        }
    } else {
        return 0; // Return 0 if major ID is not found
    }
}

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof Major)) return false;
    Major other = (Major) obj;

    return this.majorId.equals(other.majorId)
            && this.name.equals(other.name)
            && this.school.equals(other.school)
            && this.minGPA == other.minGPA
            && this.courseGroups.equals(other.courseGroups);
  }

}
