package model.test;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;

import model.core.*;
import org.junit.Test;

public class CourseGroupTests {

  @Test
  public void testEmptyCourseGroupStatus() {
    CourseGroup empty = new CourseGroup("Empty");

    Course engl101 = new Course(
            UUID.fromString("12224407-e656-4fe7-9078-88f1d9dc8325"),
            "ENGL",
            "101",
            "Critical Reading and Composition",
            "Instruction in strategies for critically reading and analyzing literature and non-literary texts; structured, sustained practice in composing expository and analytical essays.   CL: 2020.",
            3,
            new ArrayList<>(),
            new ArrayList<Season>(Arrays.asList(Season.SPRING, Season.SUMMER, Season.FALL)));

    Course engl102 = new Course(
            UUID.fromString("980e1056-4ed2-4459-b0e7-56d78eca5d73"),
            "ENGL",
            "102",
            "Rhetoric and Composition",
            "Instruction and intensive practice in researching, analyzing, and composing written arguments about academic and public issues.   FS: 12/7/2016.   CL: 2020.",
            3,
            new ArrayList<>(
                    Arrays.asList(
                            new CourseRequirement(new ArrayList<>(Arrays.asList(
                                    new RequirementInfo(engl101, Optional.of(Grade.C), true, false)))))),
            new ArrayList<Season>(Arrays.asList(Season.SPRING, Season.SUMMER, Season.FALL)));

    Student nia = new Student(
            "Nia",
            "Francis",
            "Sparacino",
            "fc92333c-143b-4162-abae-36a0ab54eee9",
            "XXXXXXXX",
            "niafs",
            UUID.fromString("9345e0ad-bfe0-4ab1-b981-ec1d6e0c725c"),
            null,
            null,
            new ArrayList<>(Arrays.asList(
                    new FinishedCourse(engl101, Grade.BP, new Semester(Season.FALL, 2022)),
                    new FinishedCourse(engl102, Grade.C, new Semester(Season.SPRING, 2023)))),
            new ArrayList<>(Arrays.asList()),
            new ArrayList<>(Arrays.asList("Test note")));

    assertEquals(CourseStatus.Passed, empty.getCourseStatus(nia));
  }

  @Test
  public void testGetCourseStatusPassed() {
    Course engl101 = new Course(
            UUID.fromString("12224407-e656-4fe7-9078-88f1d9dc8325"),
            "ENGL",
            "101",
            "Critical Reading and Composition",
            "Instruction in strategies for critically reading and analyzing literature and non-literary texts; structured, sustained practice in composing expository and analytical essays.   CL: 2020.",
            3,
            new ArrayList<>(),
            new ArrayList<Season>(Arrays.asList(Season.SPRING, Season.SUMMER, Season.FALL)));

    Course engl102 = new Course(
            UUID.fromString("980e1056-4ed2-4459-b0e7-56d78eca5d73"),
            "ENGL",
            "102",
            "Rhetoric and Composition",
            "Instruction and intensive practice in researching, analyzing, and composing written arguments about academic and public issues.   FS: 12/7/2016.   CL: 2020.",
            3,
            new ArrayList<>(
                    Arrays.asList(
                            new CourseRequirement(new ArrayList<>(Arrays.asList(
                                    new RequirementInfo(engl101, Optional.of(Grade.C), true, false)))))),
            new ArrayList<Season>(Arrays.asList(Season.SPRING, Season.SUMMER, Season.FALL)));

    CourseGroup ccCMW = new CourseGroup(
            UUID.fromString("6205e9f9-1f2e-4637-abf4-2400bd86dfc5"),
            "Carolina Core CMW",
            Optional.of(Grade.C),
            new ArrayList<>(Arrays.asList(
                    new GroupRequirement(2, new ArrayList<>(Arrays.asList(
                            new ArrayList<>(Arrays.asList(engl101)),
                            new ArrayList<>(Arrays.asList(engl102))))))));

    Student nia = new Student(
            "Nia",
            "Francis",
            "Sparacino",
            "fc92333c-143b-4162-abae-36a0ab54eee9",
            "XXXXXXXX",
            "niafs",
            UUID.fromString("9345e0ad-bfe0-4ab1-b981-ec1d6e0c725c"),
            null,
            null,
            new ArrayList<>(Arrays.asList(
                    new FinishedCourse(engl101, Grade.BP, new Semester(Season.FALL, 2022)),
                    new FinishedCourse(engl102, Grade.C, new Semester(Season.SPRING, 2023)))),
            new ArrayList<>(Arrays.asList()),
            new ArrayList<>(Arrays.asList("Test note")));


    assertEquals(CourseStatus.Passed, ccCMW.getCourseStatus(nia));
  }

  @Test
  public void testGetCourseStatusInProgress() {
    Course engl101 = new Course(
            UUID.fromString("12224407-e656-4fe7-9078-88f1d9dc8325"),
            "ENGL",
            "101",
            "Critical Reading and Composition",
            "Instruction in strategies for critically reading and analyzing literature and non-literary texts; structured, sustained practice in composing expository and analytical essays.   CL: 2020.",
            3,
            new ArrayList<>(),
            new ArrayList<Season>(Arrays.asList(Season.SPRING, Season.SUMMER, Season.FALL)));

    Course engl102 = new Course(
            UUID.fromString("980e1056-4ed2-4459-b0e7-56d78eca5d73"),
            "ENGL",
            "102",
            "Rhetoric and Composition",
            "Instruction and intensive practice in researching, analyzing, and composing written arguments about academic and public issues.   FS: 12/7/2016.   CL: 2020.",
            3,
            new ArrayList<>(
                    Arrays.asList(
                            new CourseRequirement(new ArrayList<>(Arrays.asList(
                                    new RequirementInfo(engl101, Optional.of(Grade.C), true, false)))))),
            new ArrayList<Season>(Arrays.asList(Season.SPRING, Season.SUMMER, Season.FALL)));

    CourseGroup ccCMW = new CourseGroup(
            UUID.fromString("6205e9f9-1f2e-4637-abf4-2400bd86dfc5"),
            "Carolina Core CMW",
            Optional.of(Grade.C),
            new ArrayList<>(Arrays.asList(
                    new GroupRequirement(2, new ArrayList<>(Arrays.asList(
                            new ArrayList<>(Arrays.asList(engl101)),
                            new ArrayList<>(Arrays.asList(engl102))))))));

    Student nia = new Student(
            "Nia",
            "Francis",
            "Sparacino",
            "fc92333c-143b-4162-abae-36a0ab54eee9",
            "XXXXXXXX",
            "niafs",
            UUID.fromString("9345e0ad-bfe0-4ab1-b981-ec1d6e0c725c"),
            null,
            null,
            new ArrayList<>(Arrays.asList(
                    new FinishedCourse(engl101, Grade.BP, new Semester(Season.FALL, 2022)))),
            new ArrayList<>(Arrays.asList(engl102)),
            new ArrayList<>(Arrays.asList("Test note")));

    assertEquals(CourseStatus.InProgress, ccCMW.getCourseStatus(nia));
  }

  @Test
  public void testGetCourseStatusNotTaken() {
    Course engl101 = new Course(
            UUID.fromString("12224407-e656-4fe7-9078-88f1d9dc8325"),
            "ENGL",
            "101",
            "Critical Reading and Composition",
            "Instruction in strategies for critically reading and analyzing literature and non-literary texts; structured, sustained practice in composing expository and analytical essays.   CL: 2020.",
            3,
            new ArrayList<>(),
            new ArrayList<Season>(Arrays.asList(Season.SPRING, Season.SUMMER, Season.FALL)));

    Course engl102 = new Course(
            UUID.fromString("980e1056-4ed2-4459-b0e7-56d78eca5d73"),
            "ENGL",
            "102",
            "Rhetoric and Composition",
            "Instruction and intensive practice in researching, analyzing, and composing written arguments about academic and public issues.   FS: 12/7/2016.   CL: 2020.",
            3,
            new ArrayList<>(
                    Arrays.asList(
                            new CourseRequirement(new ArrayList<>(Arrays.asList(
                                    new RequirementInfo(engl101, Optional.of(Grade.C), true, false)))))),
            new ArrayList<Season>(Arrays.asList(Season.SPRING, Season.SUMMER, Season.FALL)));

    CourseGroup ccCMW = new CourseGroup(
            UUID.fromString("6205e9f9-1f2e-4637-abf4-2400bd86dfc5"),
            "Carolina Core CMW",
            Optional.of(Grade.C),
            new ArrayList<>(Arrays.asList(
                    new GroupRequirement(2, new ArrayList<>(Arrays.asList(
                            new ArrayList<>(Arrays.asList(engl101))))))));

    Student nia = new Student(
            "Nia",
            "Francis",
            "Sparacino",
            "fc92333c-143b-4162-abae-36a0ab54eee9",
            "XXXXXXXX",
            "niafs",
            UUID.fromString("9345e0ad-bfe0-4ab1-b981-ec1d6e0c725c"),
            null,
            null,
            new ArrayList<>(Arrays.asList(
                    new FinishedCourse(engl102, Grade.BP, new Semester(Season.FALL, 2022)))),
            new ArrayList<>(),
            new ArrayList<>(Arrays.asList("Test note")));

    assertEquals(CourseStatus.NotTaken, ccCMW.getCourseStatus(nia));
  }
}
