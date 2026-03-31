package model.test;

import static org.junit.jupiter.api.Assertions.*;

import model.core.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.UUID;

public class CourseRequirementTest {

  ArrayList<RequirementInfo> courses = new ArrayList<>();

  CourseRequirement courseRequirement1 = new CourseRequirement();
  CourseRequirement courseRequirement2 = new CourseRequirement();

  @Test
  void testIsEqualsFalse() {
    Course course = new Course("MATH", "241", "Vector Calculus", "A math class.", 3);
    RequirementInfo requirementInfo = new RequirementInfo(course, null, true, false);
    courses.add(requirementInfo);
    CourseRequirement courseRequirement3 = new CourseRequirement(courses);
    boolean equal = courseRequirement1.equals(courseRequirement3);
    assertFalse(equal);
  }

  @Test
  void testIsEqualsTrue() {
    boolean equal = courseRequirement1.equals(courseRequirement2);
    assertTrue(equal);
  }

  ArrayList<FinishedCourse> finishedCourses = new ArrayList<>();
  ArrayList<Course> currentCourses = new ArrayList<>();
  Student student = new Student("J", "J", "Tea", "Q1738782", "00028373", "jjsTea", UUID.randomUUID(), null, null, finishedCourses, currentCourses, null);

  @Test
  void testIsFulfilled() {
    boolean fulfilled = courseRequirement1.isFulfilled(student);
    assertTrue(fulfilled);
  }

}
