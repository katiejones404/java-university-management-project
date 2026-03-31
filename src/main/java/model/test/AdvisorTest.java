package model.test;

import model.core.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AdvisorTest {
  private Students students = Students.getInstance();
  private ArrayList<Student> advisees = students.getStudents();

  @Test
  void testLookUpStudentTrue() {
    advisees.clear();
    Advisor advisor = new Advisor("Main", "Street", "Cola", "iufhwe", "siuvh", "msc", UUID.randomUUID(), advisees);
    ArrayList<CourseGroup> courseGroups = new ArrayList<>();
    Major compsci = new Major(UUID.randomUUID(), "Computer Science", "College of Engineering and Computing", 2.0, courseGroups);
    ArrayList<Course> currentCourses = new ArrayList<>();
    ArrayList<FinishedCourse> finishedCourses = new ArrayList<>();
    ArrayList<String> notes = new ArrayList<>();
    Student student = new Student("J", "J", "Tea", "Q1738782", "00028373", "jjsTea", UUID.randomUUID(), compsci, advisor, finishedCourses, currentCourses, notes);
    ;
    advisees.add(student);

    String lookup = advisor.lookUpStudent("Q1738782");
    assertEquals(lookup, student.toString());
  }

  @Test
  void testLookUpStudentFalse() {
    Advisor advisor = new Advisor("Main", "Street", "Cola", "iufhwe", "siuvh", "msc", UUID.randomUUID(), advisees);
    String lookup = advisor.lookUpStudent("ggeehd");
    assertEquals(lookup, "Student not found.");
  }
}
