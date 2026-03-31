package model.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;

import model.core.*;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class DataWriterTests {

  @BeforeEach
  public void setup() {
    Advisors.getInstance().getAdvisors().clear();
    CourseGroups.getInstance().getCourseGroups().clear();
    Majors.getInstance().getMajors().clear();
    Courses.getInstance().getCourses().clear();
    Students.getInstance().getStudents().clear();
  }

  public static void main(String[] args) {
    new DataWriterTests().writeSimpleCourse();
  }

  @Test
  public void writeNothing() {
    StringWriter coursesWriter = new StringWriter();
    StringWriter courseGroupsWriter = new StringWriter();
    StringWriter majorsWriter = new StringWriter();
    StringWriter studentsWriter = new StringWriter();
    StringWriter advisorsWriter = new StringWriter();
    DataWriter.writeData(coursesWriter, courseGroupsWriter, majorsWriter, studentsWriter, advisorsWriter);

    assertEquals("[]", coursesWriter.toString());
    assertEquals("[]", courseGroupsWriter.toString());
    assertEquals("[]", majorsWriter.toString());
    assertEquals("[]", studentsWriter.toString());
    assertEquals("[]", advisorsWriter.toString());
  }

  @Test
  public void writeSimpleCourse() {
    Course engl101 = new Course(
            UUID.fromString("12224407-e656-4fe7-9078-88f1d9dc8325"),
            "ENGL",
            "101",
            "Critical Reading and Composition",
            "Instruction in strategies for critically reading and analyzing literature and non-literary texts; structured, sustained practice in composing expository and analytical essays.   CL: 2020.",
            3,
            new ArrayList<>(),
            new ArrayList<Season>(Arrays.asList(Season.SPRING, Season.SUMMER, Season.FALL)));

    Courses.getInstance().getCourses().add(engl101);

    StringWriter coursesWriter = new StringWriter();
    StringWriter courseGroupsWriter = new StringWriter();
    StringWriter majorsWriter = new StringWriter();
    StringWriter studentsWriter = new StringWriter();
    StringWriter advisorsWriter = new StringWriter();

    DataWriter.writeData(coursesWriter, courseGroupsWriter, majorsWriter, studentsWriter, advisorsWriter);

    assertEquals("[]", courseGroupsWriter.toString());
    assertEquals("[]", majorsWriter.toString());
    assertEquals("[]", studentsWriter.toString());
    assertEquals("[]", advisorsWriter.toString());

    String coursesJSON = coursesWriter.toString();

    assertTrue(coursesJSON.contains("\"creditHours\":3"));
    assertTrue(coursesJSON.contains("\"requirements\":[]"));
    assertTrue(coursesJSON.contains("\"courseNumber\":\"101\""));
    assertTrue(coursesJSON.contains("\"subject\":\"ENGL\""));
    assertTrue(coursesJSON.contains("\"name\":\"Critical Reading and Composition\""));
    assertTrue(coursesJSON.contains("\"description\":\"Instruction in strategies for critically reading and analyzing literature and non-literary texts; structured, sustained practice in composing expository and analytical essays.   CL: 2020.\""));
    assertTrue(coursesJSON.contains("\"courseId\":\"12224407-e656-4fe7-9078-88f1d9dc8325\""));
  }
}
