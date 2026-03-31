package model.test;


import static org.junit.jupiter.api.Assertions.*;

import model.core.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.UUID;

public class CourseTest {
  Course course = new Course("MATH", "241", "Vector Calculus", "A math class.", 3);

  // test Course constructor (without ArrayList parameters)
  @Test
  void testCourseConstructorWithValidInput() {
    assertEquals(course.getSubject(), "MATH");
    assertEquals(course.getCourseNumber(), "241");
    assertEquals(course.getName(), "Vector Calculus");
    assertEquals(course.getDescription(), "A math class.");
    assertEquals(course.getCreditHours(), 3);
  }

  @Test
  void testCourseConstructorWithInvalidInput() {
    Course badCourse = new Course("MATH", "241", "Vector Calculus", "A math class.", 89);
    assertEquals(badCourse.getSubject(), "MATH");
    assertEquals(badCourse.getCourseNumber(), "241");
    assertEquals(badCourse.getName(), "Vector Calculus");
    assertEquals(badCourse.getDescription(), "A math class.");
    // should be the default value, 3, and not 89 credits
    assertEquals(badCourse.getCreditHours(), 3);
  }

  // test Course constructor (with ArrayList parameters)
  @Test
  void testCourseConstructor2WithValidInput() {
    ArrayList<CourseRequirement> courseRequirements = new ArrayList<>();
    ArrayList<Season> seasons = new ArrayList<>();
    Course newCourse = new Course(UUID.randomUUID(), "MATH", "241", "Vector Calculus", "A math class.", 3, courseRequirements, seasons);
    assertEquals(newCourse.getSubject(), "MATH");
    assertEquals(newCourse.getCourseNumber(), "241");
    assertEquals(newCourse.getName(), "Vector Calculus");
    assertEquals(newCourse.getDescription(), "A math class.");
    assertEquals(newCourse.getCreditHours(), 3);
    assertEquals(newCourse.getRequirements(), courseRequirements);
    assertEquals(newCourse.getSeasonsOffered(), seasons);
  }

  @Test
  void testCourseConstructor2WithInvalidInput() {
    ArrayList<CourseRequirement> courseRequirements = new ArrayList<>();
    ArrayList<Season> seasons = new ArrayList<>();
    UUID id = UUID.randomUUID();
    Course courseInvalid = new Course(id, "MATH", "241", "Vector Calculus", "A math class.", 110, courseRequirements, seasons);
    assertEquals(courseInvalid.getSubject(), "MATH");
    assertEquals(courseInvalid.getCourseNumber(), "241");
    assertEquals(courseInvalid.getName(), "Vector Calculus");
    assertEquals(courseInvalid.getDescription(), "A math class.");
    assertEquals(3, courseInvalid.getCreditHours());
    assertEquals(courseInvalid.getRequirements(), courseRequirements);
    assertEquals(courseInvalid.getSeasonsOffered(), seasons);
  }

  // test canTakeCourse
  ArrayList<FinishedCourse> finishedCourses = new ArrayList<>();
  ArrayList<Course> currentCourses = new ArrayList<>();
  Student student = new Student("J", "J", "Tea", "Q1738782", "00028373", "jjsTea", UUID.randomUUID(), null, null, finishedCourses, currentCourses, null);

  @Test
  void testCanTakeCourseTrue() {
    boolean canTake = course.canTakeCourse(student);
    assertTrue(canTake);
  }

  @Test
  void testCanTakeCourseFalse() {
    Course prereq = new Course("MATH", "142", "Calculus II", "A math class.", 4);
    ArrayList<Course> classes = new ArrayList<>();
    classes.add(prereq);
    CourseRequirement required = new CourseRequirement();
    ArrayList<CourseRequirement> requirements = new ArrayList<>();
    requirements.add(required);
    ArrayList<Season> seasons = new ArrayList<>();
    Course math = new Course(UUID.randomUUID(), "MATH", "241", "Vector Calculus", "A math class.", 3, requirements, seasons);
    boolean canTake = math.canTakeCourse(student);
    assertFalse(canTake);
  }

  // test subjectNumberName
  @Test
  void testSubjectNumberName() {
    String courseSub = course.subjectNumberName();
    assertEquals(courseSub, "MATH 241");
  }

  // test toString
  @Test
  void testToString() {
    String courseString = "MATH 241 Vector Calculus\n A math class. 3 credit hours.";
    assertEquals(courseString, course.toString());
  }

  // test equals
  @Test
  void testEqualsTrue() {
    Course courseCopy = new Course("MATH", "241", "Vector Calculus", "A math class.", 3);
    boolean equal = course.equals(courseCopy);
    assertTrue(equal);
  }

  @Test
  void testEqualsFalse() {
    Course badCourse = new Course("MATH", "241", "Vector Calculus", "A math class.", 89);
    boolean equal = course.equals(badCourse);
    assertFalse(equal);
  }

}
