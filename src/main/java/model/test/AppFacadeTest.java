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

public class AppFacadeTest {

  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
  private final PrintStream originalOut = System.out;
  private Student student;


  @BeforeEach
  public void setUp() {
    appFacade = AppFacade.getInstance();
    DataLoader.loadData();

    // Initialize the Student object with fake values for testing
    //UUID majorId, String name, String school, double minGPA, ArrayList<CourseGroup> courseGroups
    Major major = new Major(null, "Computer Science", "College of Engineering and Computing", 2, null);
    Advisor advisor = new Advisor("John Doe", "123456", "Sadie",
            null, null, null, null, null);

    // Create empty lists for taken courses and current courses
    ArrayList<FinishedCourse> takenCourses = new ArrayList<>();
    ArrayList<Course> currentCourses = new ArrayList<>();

    // Create the Student object using the constructor with fake values
    student = new Student("John", "Lake", "Doe", "60c845b9-f378-409f-8cdc-3f065786d4f5",
            "XXXXXXXX", "jl678", null, major, advisor, takenCourses, currentCourses, null);
    System.setOut(new PrintStream(outContent));
  }


  @AfterEach
  public void restoreSystemOutStream() {
    // Restore original System.out stream after each test
    System.setOut(originalOut);
  }

  // Creating an instance of AppFacade
  AppFacade appFacade = AppFacade.getInstance();

  Course course = new Course("CSCE", "211", "Digital Logic Design", "Number systems, Boolean algebra, logic design, sequential machines.   CL: 2020.", 3);
  Grade grade = Grade.A;
  Semester semester = new Semester(Season.FALL, 2024);

  public void testTryAddFinishedCourse() {
    // Testing tryAddFinishedCourse method
    boolean added = appFacade.tryAddFinishedCourse(course, grade, semester);
    System.out.println("Course added: " + added);


  }


  @Test
  public void testTryCanTakeCourse() {
    // Testing tryCanTakeCourse method
    Course courseToTake = new Course("CSCE", "211", "Digital Logic Design", "Number systems, Boolean algebra, logic design, sequential machines.   CL: 2020.", 3);
    boolean canTake = appFacade.tryCanTakeCourse(courseToTake);
    System.out.println("Can take course: " + canTake);
    // assertTrue(outContent.toString().contains(canTake));

  }

  @Test
  public void testTryCreateOverride() {
    // Testing tryCreateOverride method

  }

  @Test
  public void testGetSemesterOffered() {
    // Testing getSemesterOffered method
    String semesterOffered = appFacade.getSemesterOffered(course);
    System.out.println("Semester offered: " + semesterOffered);

  }

  @Test
  public void testPrintMajorProgress() {
    // Testing printMajorProgress method
    String majorProgress = appFacade.printMajorProgress();
    System.out.println("Major progress: \n" + majorProgress);

  }


  @Test
  public void testTryChangeMajor() {
    // Testing tryChangeMajor method
    Major major = new Major(null, "Computer Science", "College of Engineering and Computing", 2, null);
    boolean majorChanged = appFacade.tryChangeMajor(major);
    System.out.println("Major changed: " + majorChanged);
  }

  @Test
  public void TestGetFailRisk() {
    // Testing getFailRisk method
    boolean failRisk = appFacade.getFailRisk();
    System.out.println("Fail risk: " + failRisk);

  }

  @Test
  public void testGenerate8SemesterPlan() {
    // Testing generate8SemesterPlan method
    appFacade.generate8SemesterPlan();
  }

  @Test
  public void testDisplayDegreeProgress() {
    // Testing displayDegreeProgress method
    String degreeProgress = appFacade.displayDegreeProgress();
    System.out.println("Degree progress: \n" + degreeProgress);
  }

  @Test
  public void testDisplayTakenCourses() {
    // Testing displayTakenCourses method
    String takenCourses = appFacade.displayTakenCourses();
    System.out.println("Taken courses: \n" + takenCourses);
  }

  @Test
  public void testAdvisorAddNote() {
    // Testing advisorAddNote method
    appFacade.advisorAddNote(student, "This is a note for the student.");
  }

  @Test
  public void testCreateAdvisorAccount() {
    // Testing createAdvisorAccount method
    Advisor advisor = appFacade.createAdvisorAccount("Alice", "Smith", "asmith789", "VIP123", "asmith", "x", UUID.randomUUID(), new ArrayList<>());
    System.out.println("New advisor created: " + advisor.getFirstName());
  }

  @Test
  public void testDisplayAdvisorOptions() {
    // Testing displayAdvisorOptions method
//    String advisorOptions = appFacade.displayAdvisorOptions();
//    System.out.println("Advisor options: \n" + advisorOptions);
  }

  @Test
  public void testAddAdvisee() {
    // Testing addAdvisee method
    appFacade.addAdvisee(student);

  }

  @Test
  public void testStudentHomePage() {

    // Testing displayStudentHomePage method
//    appFacade.displayStudentHomePage();

  }

  @Test
  public void testAdvisorHomePage() {
    // Testing displayAdvisorHomePage method
    Advisor advisor = appFacade.createAdvisorAccount("Alice", "Smith", "asmith789", "VIP123", "asmith", "x", UUID.randomUUID(), new ArrayList<>());
//    appFacade.displayAdvisorHomePage();
    assertTrue(outContent.toString().contains("Welcome Alice!"));


  }

  public void testPrintMethods() {


    // Testing displayAccountOptions method
//    appFacade.displayAccountOptions();


    // Testing displayAdvisorToStudent method
//    appFacade.displayAdvisorToStudent();

    // Testing displayStudentOptions method
//    appFacade.displayStudentOptions();

    // Testing displayApplicationAreas method
//    appFacade.displayApplicationAreas();

  }

}
