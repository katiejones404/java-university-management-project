package model.test;

import static org.junit.jupiter.api.Assertions.*;

import model.core.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FinishedCourseTest {
  Course course = new Course("MATH", "241", "Vector Calculus", "A math class.", 3);
  Semester semester = new Semester(Season.FALL, 2022);
  Grade aGrade = Grade.A;
  Semester badSemester = new Semester(Season.SPRING, 2096);

  @Test
  void testConstructorGood() {
    FinishedCourse finishedCourse = new FinishedCourse(course, aGrade, semester);
    assertEquals(finishedCourse.getCourse(), course);
    assertEquals(finishedCourse.getGrade(), aGrade);
    assertEquals(finishedCourse.getSemester(), semester);
  }

  @Test
  void testConstructorBad() {
    FinishedCourse finishedCourse = new FinishedCourse(course, aGrade, badSemester);
    assertEquals(finishedCourse.getCourse(), course);
    assertEquals(finishedCourse.getGrade(), aGrade);
    assertNotEquals(finishedCourse.getSemester(), semester);
  }

}
