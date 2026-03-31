package model.test;

import model.core.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RequirementInfoTest {

  private Course course;
  private Student student;
  ArrayList<FinishedCourse> takenCourses = new ArrayList<>();
  ArrayList<Course> currentCourses = new ArrayList<>();
  ArrayList<CourseGroup> courseGroups = new ArrayList<>();

  @BeforeEach
  public void setUp() {
    // Initialize the Student object with fake values for testing
    Major major = new Major(null, "Computer Science", "CS", 2, courseGroups);
    Advisor advisor = new Advisor("John Doe", "123456", "Sadie",
            "dwijdewd",
            "XXXXXXXX", "js678", UUID.randomUUID(), null);
    // Initialize a Student object with taken courses and grades
    student = new Student("John", "Lake", "Doe", "60c845b9-f378-409f-8cdc-3f065786d4f5",
            "XXXXXXXX", "jl678", null, major, advisor, takenCourses, currentCourses, null);
    course = new Course("CS101", "Computer Science", "Introduction to Programming", "An introductory course on programming", 3);

    // You may add more setup code as needed
  }

  @AfterEach
  public void tearDown() {
    // Clean up any resources or reset states if necessary
    student = null;
    course = null;
  }

  @Test
  public void testPrerequisiteFulfilled() {
    RequirementInfo reqInfo = new RequirementInfo(course, Optional.of(Grade.B), true, false);
    assertTrue(reqInfo.isFulfilled(student));
  }

  @Test
  public void testCorequisiteFulfilled() {
    RequirementInfo reqInfo = new RequirementInfo(course, Optional.empty(), false, true);
    assertTrue(reqInfo.isFulfilled(student));
  }
}