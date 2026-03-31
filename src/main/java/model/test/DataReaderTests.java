package model.test;

// package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;

import model.core.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DataReaderTests {
  @BeforeEach
  public void setup() {

  }

  @AfterEach
  public void tearDown() {
    Advisors.getInstance().getAdvisors().clear();
    CourseGroups.getInstance().getCourseGroups().clear();
    Majors.getInstance().getMajors().clear();
    Courses.getInstance().getCourses().clear();
    Students.getInstance().getStudents().clear();
  }

  @Test
  public void testLoadNothing() {
    StringReader advisors = new StringReader("[]");
    StringReader student = new StringReader("[]");
    StringReader courses = new StringReader("[]");
    StringReader courseGroups = new StringReader("[]");
    StringReader majors = new StringReader("[]");

    DataLoader.loadData(courses, courseGroups, majors, student, advisors);

    assert (Advisors.getInstance().getAdvisors().isEmpty());
    assert (Students.getInstance().getStudents().isEmpty());
    assert (Courses.getInstance().getCourses().isEmpty());
    assert (CourseGroups.getInstance().getCourseGroups().isEmpty());
    assert (Majors.getInstance().getMajors().isEmpty());
  }

  @Test
  public void testLoadCourse() {
    StringReader advisors = new StringReader("[]");
    StringReader student = new StringReader("[]");
    StringReader courseGroups = new StringReader("[]");
    StringReader courses = new StringReader("[{\r\n" + //
            "    \"courseId\": \"554472ab-c7cb-4ac6-bf69-0d8b58a99d3d\",\r\n" + //
            "    \"subject\": \"ACCT\",\r\n" + //
            "    \"courseNumber\": \"222\",\r\n" + //
            "    \"name\": \"Survey of Accounting\",\r\n" + //
            "    \"description\": \"Survey of accounting topics related to business decisions including financial reporting, managerial accounting, and other special topics.   FS: 09/10/2014.   CL: 2020.\",\r\n"
            + //
            "    \"creditHours\": 3,\r\n" + //
            "    \"requirements\": [],\r\n" + //
            "    \"seasonsOffered\": [\r\n" + //
            "      \"SPRING\",\r\n" + //
            "      \"SUMMER\",\r\n" + //
            "      \"FALL\"\r\n" + //
            "    ]\r\n" + //
            "  }]");
    StringReader majors = new StringReader("[]");

    DataLoader.loadData(courses, courseGroups, majors, student, advisors);

    Course course = new Course(
            UUID.fromString("554472ab-c7cb-4ac6-bf69-0d8b58a99d3d"),
            "ACCT",
            "222",
            "Survey of Accounting",
            "Survey of accounting topics related to business decisions including financial reporting, managerial accounting, and other special topics.   FS: 09/10/2014.   CL: 2020.",
            3,
            new ArrayList<>(),
            new ArrayList<Season>(Arrays.asList(new Season[]{Season.SPRING, Season.SUMMER, Season.FALL})));

    assertTrue(Advisors.getInstance().getAdvisors().isEmpty());
    assertTrue(Students.getInstance().getStudents().isEmpty());
    assertTrue(CourseGroups.getInstance().getCourseGroups().isEmpty());
    assertTrue(Majors.getInstance().getMajors().isEmpty());

    assertTrue(Courses.getInstance().getCourses().size() == 1);
    assertEquals(course, Courses.getInstance().getCourses().get(0));
  }

  @Test
  public void testCourseCoreq() {
    StringReader advisors = new StringReader("[]");
    StringReader student = new StringReader("[]");
    StringReader courseGroups = new StringReader("[]");
    StringReader courses = new StringReader("[{\r\n" + //
            "    \"courseId\": \"2e2ebf3f-c4d3-4dae-956b-d8afa7fca627\",\r\n" + //
            "    \"subject\": \"CSCE\",\r\n" + //
            "    \"courseNumber\": \"145\",\r\n" + //
            "    \"name\": \"Algorithmic Design I\",\r\n" + //
            "    \"description\": \"Problem-solving, algorithmic design, and programming. Three lectures and two laboratory hours per week.   FS: 12/04/2013.   CL: 2020.\",\r\n"
            + //
            "    \"creditHours\": 4,\r\n" + //
            "    \"requirements\": [],\r\n" + //
            "    \"seasonsOffered\": [\r\n" + //
            "      \"SPRING\",\r\n" + //
            "      \"SUMMER\",\r\n" + //
            "      \"FALL\"\r\n" + //
            "    ]\r\n" + //
            "  },\r\n" + //
            "  {\r\n" + //
            "    \"courseId\": \"3cca9c4e-a195-4759-a761-cfe09adb20b8\",\r\n" + //
            "    \"subject\": \"CSCE\",\r\n" + //
            "    \"courseNumber\": \"190\",\r\n" + //
            "    \"name\": \"Computing in the Modern World\",\r\n" + //
            "    \"description\": \"An introduction to the field of computing: trends in computing technology, the profession, and careers; subdisciplines in computing; the nature of research and development.   CL: 2020.\",\r\n"
            + //
            "    \"creditHours\": 1,\r\n" + //
            "    \"requirements\": [{\r\n" + //
            "      \"courses\": [{\r\n" + //
            "        \"courseId\": \"2e2ebf3f-c4d3-4dae-956b-d8afa7fca627\",\r\n" + //
            "        \"minimumGrade\": null,\r\n" + //
            "        \"isPrereq\": false,\r\n" + //
            "        \"isCoreq\": true\r\n" + //
            "      }]\r\n" + //
            "    }],\r\n" + //
            "    \"seasonsOffered\": [\r\n" + //
            "      \"SPRING\",\r\n" + //
            "      \"SUMMER\",\r\n" + //
            "      \"FALL\"\r\n" + //
            "    ]\r\n" + //
            "  }\r\n" + //
            "]");
    StringReader majors = new StringReader("[]");

    DataLoader.loadData(courses, courseGroups, majors, student, advisors);

    Course csce145 = new Course(
            UUID.fromString("2e2ebf3f-c4d3-4dae-956b-d8afa7fca627"),
            "CSCE",
            "145",
            "Algorithmic Design I",
            "Problem-solving, algorithmic design, and programming. Three lectures and two laboratory hours per week.   FS: 12/04/2013.   CL: 2020.",
            4,
            new ArrayList<>(),
            new ArrayList<Season>(Arrays.asList(new Season[]{Season.SPRING, Season.SUMMER, Season.FALL})));

    Course csce190 = new Course(
            UUID.fromString("3cca9c4e-a195-4759-a761-cfe09adb20b8"),
            "CSCE",
            "190",
            "Computing in the Modern World",
            "An introduction to the field of computing: trends in computing technology, the profession, and careers; subdisciplines in computing; the nature of research and development.   CL: 2020.",
            1,
            new ArrayList<CourseRequirement>(Arrays.asList(
                    new CourseRequirement(
                            new ArrayList<RequirementInfo>(Arrays.asList(
                                    new RequirementInfo(csce145, Optional.empty(), false, true)))))),
            new ArrayList<Season>(Arrays.asList(Season.SPRING, Season.SUMMER, Season.FALL)));

    assertTrue(Advisors.getInstance().getAdvisors().isEmpty());
    assertTrue(Students.getInstance().getStudents().isEmpty());
    assertTrue(CourseGroups.getInstance().getCourseGroups().isEmpty());
    assertTrue(Majors.getInstance().getMajors().isEmpty());

    assertTrue(Courses.getInstance().getCourses().size() == 2);
    assertEquals(csce145, Courses.getInstance().getCourses().get(0));
    assertEquals(csce190, Courses.getInstance().getCourses().get(1));
  }

  @Test
  public void loadCourseGroup() {
    StringReader advisors = new StringReader("[]");
    StringReader student = new StringReader("[]");
    StringReader courses = new StringReader("[{\r\n" + //
            "    \"courseId\": \"12224407-e656-4fe7-9078-88f1d9dc8325\",\r\n" + //
            "    \"subject\": \"ENGL\",\r\n" + //
            "    \"courseNumber\": \"101\",\r\n" + //
            "    \"name\": \"Critical Reading and Composition\",\r\n" + //
            "    \"description\": \"Instruction in strategies for critically reading and analyzing literature and non-literary texts; structured, sustained practice in composing expository and analytical essays.   CL: 2020.\",\r\n"
            + //
            "    \"creditHours\": 3,\r\n" + //
            "    \"requirements\": [],\r\n" + //
            "    \"seasonsOffered\": [\r\n" + //
            "      \"SPRING\",\r\n" + //
            "      \"SUMMER\",\r\n" + //
            "      \"FALL\"\r\n" + //
            "    ]\r\n" + //
            "  },\r\n" + //
            "  {\r\n" + //
            "    \"courseId\": \"980e1056-4ed2-4459-b0e7-56d78eca5d73\",\r\n" + //
            "    \"subject\": \"ENGL\",\r\n" + //
            "    \"courseNumber\": \"102\",\r\n" + //
            "    \"name\": \"Rhetoric and Composition\",\r\n" + //
            "    \"description\": \"Instruction and intensive practice in researching, analyzing, and composing written arguments about academic and public issues.   FS: 12/7/2016.   CL: 2020.\",\r\n"
            + //
            "    \"creditHours\": 3,\r\n" + //
            "    \"requirements\": [\r\n" + //
            "      {\r\n" + //
            "        \"courses\": [\r\n" + //
            "          {\r\n" + //
            "            \"courseId\": \"12224407-e656-4fe7-9078-88f1d9dc8325\",\r\n" + //
            "            \"minimumGrade\": \"C\",\r\n" + //
            "            \"isPrereq\": true,\r\n" + //
            "            \"isCoreq\": false\r\n" + //
            "          }\r\n" + //
            "        ]\r\n" + //
            "      }\r\n" + //
            "    ],\r\n" + //
            "    \"seasonsOffered\": [\r\n" + //
            "      \"SPRING\",\r\n" + //
            "      \"SUMMER\",\r\n" + //
            "      \"FALL\"\r\n" + //
            "    ]\r\n" + //
            "  }]");

    StringReader courseGroups = new StringReader("[{\r\n" + //
            "        \"groupId\":\"6205e9f9-1f2e-4637-abf4-2400bd86dfc5\",\r\n" + //
            "        \"name\":\"Carolina Core CMW\",\r\n" + //
            "        \"minimumGrade\":\"C\",\r\n" + //
            "        \"requirements\":[\r\n" + //
            "            {\r\n" + //
            "                \"amountNeeded\":2,\r\n" + //
            "                \"courses\":[\r\n" + //
            "                        [\"12224407-e656-4fe7-9078-88f1d9dc8325\"],\r\n" + //
            "                        [\"980e1056-4ed2-4459-b0e7-56d78eca5d73\"]\r\n" + //
            "                ]\r\n" + //
            "            }\r\n" + //
            "        ]\r\n" + //
            "    }]");

    StringReader majors = new StringReader("[]");

    DataLoader.loadData(courses, courseGroups, majors, student, advisors);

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
                            new ArrayList<>(Arrays.asList(engl102))
                    )))
            )));

    assertTrue(Advisors.getInstance().getAdvisors().isEmpty());
    assertTrue(Students.getInstance().getStudents().isEmpty());
    assertTrue(Majors.getInstance().getMajors().isEmpty());

    assertEquals(Courses.getInstance().getCourses().size(), 2);
    assertEquals(engl101, Courses.getInstance().getCourses().get(0));
    assertEquals(engl102, Courses.getInstance().getCourses().get(1));

    assertEquals(CourseGroups.getInstance().getCourseGroups().size(), 1);
    assertEquals(ccCMW, CourseGroups.getInstance().getCourseGroups().get(0));
  }

  @Test
  public void testLoadMajor() {

    StringReader advisors = new StringReader("[]");
    StringReader student = new StringReader("[]");
    StringReader courses = new StringReader("[{\r\n" + //
            "    \"courseId\": \"12224407-e656-4fe7-9078-88f1d9dc8325\",\r\n" + //
            "    \"subject\": \"ENGL\",\r\n" + //
            "    \"courseNumber\": \"101\",\r\n" + //
            "    \"name\": \"Critical Reading and Composition\",\r\n" + //
            "    \"description\": \"Instruction in strategies for critically reading and analyzing literature and non-literary texts; structured, sustained practice in composing expository and analytical essays.   CL: 2020.\",\r\n"
            + //
            "    \"creditHours\": 3,\r\n" + //
            "    \"requirements\": [],\r\n" + //
            "    \"seasonsOffered\": [\r\n" + //
            "      \"SPRING\",\r\n" + //
            "      \"SUMMER\",\r\n" + //
            "      \"FALL\"\r\n" + //
            "    ]\r\n" + //
            "  },\r\n" + //
            "  {\r\n" + //
            "    \"courseId\": \"980e1056-4ed2-4459-b0e7-56d78eca5d73\",\r\n" + //
            "    \"subject\": \"ENGL\",\r\n" + //
            "    \"courseNumber\": \"102\",\r\n" + //
            "    \"name\": \"Rhetoric and Composition\",\r\n" + //
            "    \"description\": \"Instruction and intensive practice in researching, analyzing, and composing written arguments about academic and public issues.   FS: 12/7/2016.   CL: 2020.\",\r\n"
            + //
            "    \"creditHours\": 3,\r\n" + //
            "    \"requirements\": [\r\n" + //
            "      {\r\n" + //
            "        \"courses\": [\r\n" + //
            "          {\r\n" + //
            "            \"courseId\": \"12224407-e656-4fe7-9078-88f1d9dc8325\",\r\n" + //
            "            \"minimumGrade\": \"C\",\r\n" + //
            "            \"isPrereq\": true,\r\n" + //
            "            \"isCoreq\": false\r\n" + //
            "          }\r\n" + //
            "        ]\r\n" + //
            "      }\r\n" + //
            "    ],\r\n" + //
            "    \"seasonsOffered\": [\r\n" + //
            "      \"SPRING\",\r\n" + //
            "      \"SUMMER\",\r\n" + //
            "      \"FALL\"\r\n" + //
            "    ]\r\n" + //
            "  }]");

    StringReader courseGroups = new StringReader("[{\r\n" + //
            "        \"groupId\":\"6205e9f9-1f2e-4637-abf4-2400bd86dfc5\",\r\n" + //
            "        \"name\":\"Carolina Core CMW\",\r\n" + //
            "        \"minimumGrade\":\"C\",\r\n" + //
            "        \"requirements\":[\r\n" + //
            "            {\r\n" + //
            "                \"amountNeeded\":2,\r\n" + //
            "                \"courses\":[\r\n" + //
            "                        [\"12224407-e656-4fe7-9078-88f1d9dc8325\"],\r\n" + //
            "                        [\"980e1056-4ed2-4459-b0e7-56d78eca5d73\"]\r\n" + //
            "                ]\r\n" + //
            "            }\r\n" + //
            "        ]\r\n" + //
            "    }]");

    StringReader majors = new StringReader("[{\r\n" + //
            "  \"majorId\": \"8b6e42ed-4f60-4720-b97f-f576f8a9aaa5\",\r\n" + //
            "  \"name\": \"Bachelor of Science in Computer Science\",\r\n" + //
            "  \"school\": \"College of Engineering and Computing\",\r\n" + //
            "  \"minGPA\": 2.0,\r\n" + //
            "  \"requiredCourseGroups\": [\r\n" + //
            "    \"6205e9f9-1f2e-4637-abf4-2400bd86dfc5\"\r\n" + //
            "  ]\r\n" + //
            "}]");

    DataLoader.loadData(courses, courseGroups, majors, student, advisors);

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
                            new ArrayList<>(Arrays.asList(engl102))
                    )))
            )));


    Major bsCS = new Major(
            UUID.fromString("8b6e42ed-4f60-4720-b97f-f576f8a9aaa5"),
            "Bachelor of Science in Computer Science",
            "College of Engineering and Computing",
            2.0,
            new ArrayList<CourseGroup>(Arrays.asList(ccCMW)));

    assertTrue(Advisors.getInstance().getAdvisors().isEmpty());
    assertTrue(Students.getInstance().getStudents().isEmpty());

    assertEquals(Courses.getInstance().getCourses().size(), 2);
    assertEquals(engl101, Courses.getInstance().getCourses().get(0));
    assertEquals(engl102, Courses.getInstance().getCourses().get(1));

    assertEquals(CourseGroups.getInstance().getCourseGroups().size(), 1);
    assertEquals(ccCMW, CourseGroups.getInstance().getCourseGroups().get(0));

    assertEquals(Majors.getInstance().getMajors().size(), 1);
    assertEquals(bsCS, Majors.getInstance().getMajors().get(0));
  }

  @Test
  public void loadStudentAdvisor() {

    StringReader advisors = new StringReader("[{\r\n" + //
            "  \"userId\": \"0eef0a3e-db13-429c-8693-b74cacfefe01\",\r\n" + //
            "  \"firstName\": \"Osbert\",\r\n" + //
            "  \"middleName\": \"Leon\",\r\n" + //
            "  \"lastName\": \"Odden\",\r\n" + //
            "  \"uscId\": \"226c3e82-a01a-4238-afcf-f45c233f5e16\",\r\n" + //
            "  \"vipId\": \"XXXXXXXX\",\r\n" + //
            "  \"userName\": \"OOdden\",\r\n" + //
            "  \"advisees\": [\r\n" + //
            "    \"9345e0ad-bfe0-4ab1-b981-ec1d6e0c725c\"\r\n" + //
            "  ]\r\n" + //
            "}]");
    StringReader student = new StringReader("[{\r\n" + //
            "  \"userId\": \"9345e0ad-bfe0-4ab1-b981-ec1d6e0c725c\",\r\n" + //
            "  \"firstName\": \"Nia\",\r\n" + //
            "  \"middleName\": \"Francis\",\r\n" + //
            "  \"lastName\": \"Sparacino\",\r\n" + //
            "  \"uscId\": \"fc92333c-143b-4162-abae-36a0ab54eee9\",\r\n" + //
            "  \"vipId\": \"XXXXXXXX\",\r\n" + //
            "  \"userName\": \"niafs\",\r\n" + //
            "  \"majorId\": \"8b6e42ed-4f60-4720-b97f-f576f8a9aaa5\",\r\n" + //
            "  \"advisor\": \"0eef0a3e-db13-429c-8693-b74cacfefe01\",\r\n" + //
            "  \"takenCourses\": [{\r\n" + //
            "    \"courseId\": \"12224407-e656-4fe7-9078-88f1d9dc8325\",\r\n" + //
            "    \"grade\": \"BP\",\r\n" + //
            "    \"semester\": {\r\n" + //
            "      \"season\": \"FALL\",\r\n" + //
            "      \"year\": 2022\r\n" + //
            "    }\r\n" + //
            "  }],\r\n" + //
            "  \"currentCourses\": [\r\n" + //
            "    \"980e1056-4ed2-4459-b0e7-56d78eca5d73\"\r\n" + //
            "  ],\r\n" + //
            "  \"notes\": [\r\n" + //
            "    \"Test note\"\r\n" + //
            "  ]\r\n" + //
            "}]");
    StringReader courses = new StringReader("[{\r\n" + //
            "    \"courseId\": \"12224407-e656-4fe7-9078-88f1d9dc8325\",\r\n" + //
            "    \"subject\": \"ENGL\",\r\n" + //
            "    \"courseNumber\": \"101\",\r\n" + //
            "    \"name\": \"Critical Reading and Composition\",\r\n" + //
            "    \"description\": \"Instruction in strategies for critically reading and analyzing literature and non-literary texts; structured, sustained practice in composing expository and analytical essays.   CL: 2020.\",\r\n"
            + //
            "    \"creditHours\": 3,\r\n" + //
            "    \"requirements\": [],\r\n" + //
            "    \"seasonsOffered\": [\r\n" + //
            "      \"SPRING\",\r\n" + //
            "      \"SUMMER\",\r\n" + //
            "      \"FALL\"\r\n" + //
            "    ]\r\n" + //
            "  },\r\n" + //
            "  {\r\n" + //
            "    \"courseId\": \"980e1056-4ed2-4459-b0e7-56d78eca5d73\",\r\n" + //
            "    \"subject\": \"ENGL\",\r\n" + //
            "    \"courseNumber\": \"102\",\r\n" + //
            "    \"name\": \"Rhetoric and Composition\",\r\n" + //
            "    \"description\": \"Instruction and intensive practice in researching, analyzing, and composing written arguments about academic and public issues.   FS: 12/7/2016.   CL: 2020.\",\r\n"
            + //
            "    \"creditHours\": 3,\r\n" + //
            "    \"requirements\": [\r\n" + //
            "      {\r\n" + //
            "        \"courses\": [\r\n" + //
            "          {\r\n" + //
            "            \"courseId\": \"12224407-e656-4fe7-9078-88f1d9dc8325\",\r\n" + //
            "            \"minimumGrade\": \"C\",\r\n" + //
            "            \"isPrereq\": true,\r\n" + //
            "            \"isCoreq\": false\r\n" + //
            "          }\r\n" + //
            "        ]\r\n" + //
            "      }\r\n" + //
            "    ],\r\n" + //
            "    \"seasonsOffered\": [\r\n" + //
            "      \"SPRING\",\r\n" + //
            "      \"SUMMER\",\r\n" + //
            "      \"FALL\"\r\n" + //
            "    ]\r\n" + //
            "  }]");

    StringReader courseGroups = new StringReader("[{\r\n" + //
            "        \"groupId\":\"6205e9f9-1f2e-4637-abf4-2400bd86dfc5\",\r\n" + //
            "        \"name\":\"Carolina Core CMW\",\r\n" + //
            "        \"minimumGrade\":\"C\",\r\n" + //
            "        \"requirements\":[\r\n" + //
            "            {\r\n" + //
            "                \"amountNeeded\":2,\r\n" + //
            "                \"courses\":[\r\n" + //
            "                        [\"12224407-e656-4fe7-9078-88f1d9dc8325\"],\r\n" + //
            "                        [\"980e1056-4ed2-4459-b0e7-56d78eca5d73\"]\r\n" + //
            "                ]\r\n" + //
            "            }\r\n" + //
            "        ]\r\n" + //
            "    }]");

    StringReader majors = new StringReader("[{\r\n" + //
            "  \"majorId\": \"8b6e42ed-4f60-4720-b97f-f576f8a9aaa5\",\r\n" + //
            "  \"name\": \"Bachelor of Science in Computer Science\",\r\n" + //
            "  \"school\": \"College of Engineering and Computing\",\r\n" + //
            "  \"minGPA\": 2.0,\r\n" + //
            "  \"requiredCourseGroups\": [\r\n" + //
            "    \"6205e9f9-1f2e-4637-abf4-2400bd86dfc5\"\r\n" + //
            "  ]\r\n" + //
            "}]");

    DataLoader.loadData(courses, courseGroups, majors, student, advisors);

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
                            new ArrayList<>(Arrays.asList(engl102))
                    )))
            )));


    Major bsCS = new Major(
            UUID.fromString("8b6e42ed-4f60-4720-b97f-f576f8a9aaa5"),
            "Bachelor of Science in Computer Science",
            "College of Engineering and Computing",
            2.0,
            new ArrayList<CourseGroup>(Arrays.asList(ccCMW)));

    Advisor osbert = new Advisor(
            "Osbert",
            "Leon",
            "Odden",
            "226c3e82-a01a-4238-afcf-f45c233f5e16",
            "XXXXXXXX",
            "OOdden",
            UUID.fromString("0eef0a3e-db13-429c-8693-b74cacfefe01"),
            new ArrayList<>());

    Student nia = new Student(
            "Nia",
            "Francis",
            "Sparacino",
            "fc92333c-143b-4162-abae-36a0ab54eee9",
            "XXXXXXXX",
            "niafs",
            UUID.fromString("9345e0ad-bfe0-4ab1-b981-ec1d6e0c725c"),
            bsCS,
            osbert,
            new ArrayList<>(Arrays.asList(
                    new FinishedCourse(engl101, Grade.BP, new Semester(Season.FALL, 2022))
            )),
            new ArrayList<>(Arrays.asList(engl102)),
            new ArrayList<>(Arrays.asList("Test note")));

    osbert.addAdvisee(nia);


    assertEquals(Courses.getInstance().getCourses().size(), 2);
    assertEquals(engl101, Courses.getInstance().getCourses().get(0));
    assertEquals(engl102, Courses.getInstance().getCourses().get(1));

    assertEquals(CourseGroups.getInstance().getCourseGroups().size(), 1);
    assertEquals(ccCMW, CourseGroups.getInstance().getCourseGroups().get(0));

    assertEquals(Majors.getInstance().getMajors().size(), 1);
    assertEquals(bsCS, Majors.getInstance().getMajors().get(0));

    assertEquals(Students.getInstance().getStudents().size(), 1);
    Student other = Students.getInstance().getStudents().get(0);
    assertEquals(other.getAdvisor(), nia.getAdvisor());
    assertEquals(other.getCurrentCourses(), nia.getCurrentCourses());
    assertEquals(other.getMajor(), nia.getMajor());
    assertEquals(other.getAdvisor(), nia.getAdvisor());
    assertEquals(other.getTakenCourses(), nia.getTakenCourses());

    // only checks uuid's and user data
    assertEquals(other, nia);

    assertEquals(Advisors.getInstance().getAdvisors().size(), 1);
    assertEquals(Advisors.getInstance().getAdvisors().get(0), osbert);
  }
}
