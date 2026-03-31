package model.test;

import model.core.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.UUID;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class StudentTest {
  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
  private final PrintStream originalOut = System.out;
  private AppFacade appFacade;
  private Student student;
  ArrayList<FinishedCourse> takenCourses = new ArrayList<>();
  ArrayList<Course> currentCourses = new ArrayList<>();
  ArrayList<CourseGroup> courseGroups = new ArrayList<>();


  @BeforeEach
  public void setUp() {
    appFacade = AppFacade.getInstance();
    DataLoader.loadData();
    // Initialize the Student object with fake values for testing
    Major major = new Major(null, "Computer Science", "CS", 2, courseGroups);
    Advisor advisor = new Advisor("John Doe", "123456", "Sadie",
            "dwijdewd",
            "XXXXXXXX", "js678", UUID.randomUUID(), null);

    // Create the Student object using the constructor with fake values
    student = new Student("John", "Lake", "Doe", "60diejd",
            "XXXXXXXX", "jl678", UUID.randomUUID(), major, advisor, takenCourses, currentCourses, null);

  }


  @AfterEach
  public void restoreSystemOutStream() {

    // Restore System.out after the test
    System.setOut(originalOut);
  }

  @Test
  public void testGPALessThan2() {
    // Redirect System.out to outContent
    System.setOut(new PrintStream(outContent));

    // Call the gpaRisk() method
    student.gpaRisk(1.8);


    // Use assertTrue to check if the output contains the expected message
    assertTrue(outContent.toString().contains("Your major GPA is below 2.0, indicating a failing risk."));
  }

  @Test
  public void testGPAEqualOrGreaterThan2() {

    // Redirect System.out to outContent
    System.setOut(new PrintStream(outContent));

    // Call the gpaRisk() method
    student.gpaRisk(3.5);


    // Use assertTrue to check if the output contains the expected message
    assertTrue(outContent.toString().contains("Your major GPA is above or equal to 2.0"));
  }

  @Test


  public void testGPAInvalidInput() {


    // Redirect System.out to outContent
    System.setOut(new PrintStream(outContent));

    student.gpaRisk(-3.0);

    // Check if the output contains the expected message for nonsensical input
    assertTrue(outContent.toString().contains("Invalid GPA value. Please enter a valid GPA."));
  }


  @Test
  public void testCalcGPAEmptyCourses() {
    // Call calcGPA() when no courses are taken
    double gpa = student.calcGPA();

    // Check if the GPA is 0.0 when no courses are taken
    assertEquals(0.0, gpa);
  }

  @Test
  public void testCalcGPA() {
    // Create a fake finished course with a grade
    Course course = new Course("CSCE", "101", "Computer Learning", "blbla", 3);
    FinishedCourse finishedCourse = new FinishedCourse(course, Grade.A, null);

    // Add the finished course to the student's taken courses
    student.addTakenCourse(finishedCourse);

    // Call calcGPA() after adding a course
    double gpa = student.calcGPA();

    // Check if the calculated GPA matches the expected GPA
    assertEquals(4.0, gpa);
  }

  @Test
  public void testCalcDegreeProgress() {
    // Create fake finished courses with grades
    Course course1 = new Course("CSCE", "101", "Computer Learning", "blbla", 3);
    FinishedCourse finishedCourse1 = new FinishedCourse(course1, Grade.A, null);

    Course course2 = new Course("CSCE", "102", "Advanced Programming", "blbla", 3);
    FinishedCourse finishedCourse2 = new FinishedCourse(course2, Grade.B, null);

    // Add the finished courses to the student's taken courses
    student.addTakenCourse(finishedCourse1);
    student.addTakenCourse(finishedCourse2);

    // Call calcDegreeProgress() after adding courses
    double degreeProgress = student.calcDegreeProgress();

    // Check if the calculated degree progress matches the expected degree progress
    assertEquals(6.0, degreeProgress);
  }


  @Test
  public void testChangeMajorRequestValidMajor() {
    // Create a new major for the request
    Major newMajor = new Major(null, "Electrical Engineering", "EE", 2, courseGroups);

    // Call changeMajorRequest with the valid major
    student.changeMajorRequest(newMajor);

    // Check if the student's major is updated to the new major
    assertEquals(newMajor, student.getMajor());
  }


}


    


