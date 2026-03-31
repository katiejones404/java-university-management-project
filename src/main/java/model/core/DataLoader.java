package model.core;

import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class DataLoader extends DataConstants {

  public static void loadData() {
    try {
      loadData(
              new FileReader(COURSES_JSON),
              new FileReader(COURSE_GROUPS_JSON),
              new FileReader(MAJORS_JSON),
              new FileReader(STUDENTS_JSON),
              new FileReader(ADVISORS_JSON));
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public static void loadData(
          Reader coursesReader,
          Reader courseGroupsReader,
          Reader majorsReader,
          Reader studentsReader,
          Reader advisorsReader) {
    try {
      HashMap<UUID, Object> uuidToObjectMap = new HashMap<>();
      // Step 1: Create initial objects and add their uuid to the map

      // really this should just be a List<(JSONObject, Course)> but java doesn't have
      // tuples built in...
      HashMap<JSONObject, Course> unfinishedCourses = new HashMap<>();
      for (Object obj : (JSONArray) new JSONParser().parse(coursesReader)) {
        JSONObject jsonObject = (JSONObject) obj;
        Course course = createUnfinishedCourse(jsonObject);
        unfinishedCourses.put(jsonObject, course);
        uuidToObjectMap.put(course.getCourseId(), course);
      }

      HashMap<JSONObject, CourseGroup> unfinishedCourseGroups = new HashMap<>();
      for (Object obj : (JSONArray) new JSONParser().parse(courseGroupsReader)) {
        JSONObject jsonObject = (JSONObject) obj;
        CourseGroup courseGroup = createUnfinishedCourseGroup(jsonObject);
        unfinishedCourseGroups.put(jsonObject, courseGroup);
        uuidToObjectMap.put(courseGroup.getGroupId(), courseGroup);
      }

      HashMap<JSONObject, Major> unfinishedMajors = new HashMap<>();
      for (Object obj : (JSONArray) new JSONParser().parse(majorsReader)) {
        JSONObject jsonObject = (JSONObject) obj;
        Major major = createUnfinishedMajor(jsonObject);
        unfinishedMajors.put(jsonObject, major);
        uuidToObjectMap.put(major.getMajorId(), major);
      }

      HashMap<JSONObject, Student> unfinishedStudents = new HashMap<>();
      for (Object obj : (JSONArray) new JSONParser().parse(studentsReader)) {
        JSONObject jsonObject = (JSONObject) obj;
        Student student = createUnfinishedStudent(jsonObject);
        unfinishedStudents.put(jsonObject, student);
        uuidToObjectMap.put(student.getUserId(), student);
      }

      HashMap<JSONObject, Advisor> unfinishedAdvisors = new HashMap<>();
      for (Object obj : (JSONArray) new JSONParser().parse(advisorsReader)) {
        JSONObject jsonObject = (JSONObject) obj;
        Advisor advisor = createUnfinishedAdvisor(jsonObject);
        unfinishedAdvisors.put(jsonObject, advisor);
        uuidToObjectMap.put(advisor.getUserId(), advisor);
      }

      // Step 2: "Finish" the objects by filling in their references, and add them to
      // the singleton lists
      for (Map.Entry<JSONObject, Course> entry : unfinishedCourses.entrySet()) {
        finishCourse(entry.getValue(), entry.getKey(), uuidToObjectMap);
        Courses.getInstance().getCourses().add(entry.getValue());
      }

      for (Map.Entry<JSONObject, CourseGroup> entry : unfinishedCourseGroups.entrySet()) {
        finishCourseGroup(entry.getValue(), entry.getKey(), uuidToObjectMap);
        CourseGroups.getInstance().getCourseGroups().add(entry.getValue());
      }

      for (Map.Entry<JSONObject, Major> entry : unfinishedMajors.entrySet()) {
        finishMajor(entry.getValue(), entry.getKey(), uuidToObjectMap);
        Majors.getInstance().getMajors().add(entry.getValue());
      }

      for (Map.Entry<JSONObject, Student> entry : unfinishedStudents.entrySet()) {
        finishStudent(entry.getValue(), entry.getKey(), uuidToObjectMap);
        Students.getInstance().getStudents().add(entry.getValue());
      }

      for (Map.Entry<JSONObject, Advisor> entry : unfinishedAdvisors.entrySet()) {
        finishAdvisor(entry.getValue(), entry.getKey(), uuidToObjectMap);
        Advisors.getInstance().getAdvisors().add(entry.getValue());
      }

    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  private static Course createUnfinishedCourse(JSONObject jsonObject) {
    UUID courseId = UUID.fromString((String) jsonObject.get(COURSE_ID));
    String subject = (String) jsonObject.get(COURSE_SUBJECT);
    String courseNumber = (String) jsonObject.get(COURSE_NUMBER);
    String name = (String) jsonObject.get(COURSE_NAME);
    String description = (String) jsonObject.get(COURSE_DESCRIPTION);
    int creditHours = Math.toIntExact((long) jsonObject.get(COURSE_CREDIT_HOURS));
    // Wait to add requirements until second pass when all courses are initialized
    // JSONArray courseReqJSON = (JSONArray)jsonObject.get(COURSE_REQUIREMENTS);
    JSONArray seasonsOffered = (JSONArray) jsonObject.get(COURSE_SEASONS);
    ArrayList<Season> seasons = new ArrayList<>();
    for (Object obj : seasonsOffered) {
      seasons.add(Season.valueOf((String) obj));
    }

    return new Course(courseId, subject, courseNumber, name, description, creditHours, new ArrayList<>(), seasons);
  }

  private static void finishCourse(Course course, JSONObject jsonObject, HashMap<UUID, Object> uuidToObjectMap) {
    for (Object requirement : (JSONArray) jsonObject.get(COURSE_REQUIREMENTS)) {
      ArrayList<RequirementInfo> courses = new ArrayList<>();
      for (Object courseReq : (JSONArray) ((JSONObject) requirement).get(COURSE_REQUIREMENT_COURSES)) {
        JSONObject reqInfo = (JSONObject) courseReq;

        UUID courseId = UUID.fromString((String) reqInfo.get(REQUIREMENT_INFO_COURSE_ID));
        // Note: the step that requires we wait
        Course courseRef = (Course) uuidToObjectMap.get(courseId);
        String minGradeStr = (String) reqInfo.get(REQUIREMENT_INFO_MINIMUM_GRADE);
        Optional<Grade> minimumGrade;
        if (minGradeStr == null) {
          minimumGrade = Optional.empty();
        } else {
          minimumGrade = Optional.of(Grade.valueOf(minGradeStr));
        }
        boolean isPrereq = (boolean) reqInfo.get(REQUIREMENT_INFO_IS_PREREQ);
        boolean isCoreq = (boolean) reqInfo.get(REQUIREMENT_INFO_IS_COREQ);

        RequirementInfo finalInfo = new RequirementInfo(courseRef, minimumGrade, isPrereq, isCoreq);
        courses.add(finalInfo);
      }
      course.addCourseRequirement(new CourseRequirement(courses));
    }
  }

  private static CourseGroup createUnfinishedCourseGroup(JSONObject jsonObject) {
    UUID groupId = UUID.fromString((String) jsonObject.get(COURSE_GROUP_ID));
    String name = (String) jsonObject.get(COURSE_GROUP_NAME);
    Optional<Grade> minimumGrade = Optional.ofNullable((String) jsonObject.get(COURSE_GROUP_MIN_GRADE))
            .map(x -> Grade.valueOf(x));

    // wait to add courses until all courses are initialized
    return new CourseGroup(groupId, name, minimumGrade, new ArrayList<>());
  }

  private static void finishCourseGroup(CourseGroup courseGroup, JSONObject jsonObject,
                                        HashMap<UUID, Object> uuidToObjectMap) {
    for (Object groupReqObj : (JSONArray) jsonObject.get(COURSE_GROUP_REQS)) {
      JSONObject groupReqJSON = (JSONObject) groupReqObj;
      int amountNeeded = Math.toIntExact((long) groupReqJSON.get(GROUP_REQ_AMT_NEEDED));

      ArrayList<ArrayList<Course>> courses = new ArrayList<>();
      for (Object obj : (JSONArray) groupReqJSON.get(GROUP_REQ_COURSES)) {
        ArrayList<Course> innerCourses = new ArrayList<>();
        for (Object uuid : (JSONArray) obj) {
          innerCourses.add((Course) uuidToObjectMap.get(UUID.fromString((String) uuid)));
        }
        courses.add(innerCourses);
      }

      courseGroup.getRequirements().add(new GroupRequirement(amountNeeded, courses));
    }
  }

  private static Major createUnfinishedMajor(JSONObject jsonObject) {
    UUID majorId = UUID.fromString((String) jsonObject.get(MAJOR_ID));
    String name = (String) jsonObject.get(MAJOR_NAME);
    String school = (String) jsonObject.get(MAJOR_SCHOOL);
    double minGPA = (double) jsonObject.get(MAJOR_MIN_GPA);
    return new Major(majorId, name, school, minGPA, new ArrayList<>());
  }

  private static void finishMajor(Major major, JSONObject jsonObject, HashMap<UUID, Object> uuidToObjectMap) {
    // for (Object courseUUID : (JSONArray)jsonObject.get(MAJOR_COURSES)) {
    // major.addCourse((Course)uuidToObjectMap.get(UUID.fromString((String)courseUUID)));
    // }

    for (Object courseGroupUUID : (JSONArray) jsonObject.get(MAJOR_COURSE_GROUPS)) {
      major.addCourseGroup((CourseGroup) uuidToObjectMap.get(UUID.fromString((String) courseGroupUUID)));
    }
  }

  private static Student createUnfinishedStudent(JSONObject jsonObject) {
    String firstName = (String) jsonObject.get(USER_FIRST_NAME);
    String middleName = (String) jsonObject.get(USER_MIDDLE_NAME);
    String lastName = (String) jsonObject.get(USER_LAST_NAME);
    String uscId = (String) jsonObject.get(USER_USC_ID);
    String vipId = (String) jsonObject.get(USER_VIP_ID);
    String userName = (String) jsonObject.get(USER_USER_NAME);
    UUID userId = UUID.fromString((String) jsonObject.get(USER_ID));
    ArrayList<String> notes = new ArrayList<>();
    for (Object note : (JSONArray) jsonObject.get(STUDENT_NOTES)) {
      notes.add((String) note);
    }
    return new Student(firstName, middleName, lastName, uscId, vipId, userName, userId, null, null, new ArrayList<>(),
            new ArrayList<>(), notes);
  }

  private static void finishStudent(Student student, JSONObject jsonObject, HashMap<UUID, Object> uuidToObjectMap) {
    student.setMajor((Major) uuidToObjectMap.get(UUID.fromString((String) jsonObject.get(STUDENT_MAJOR))));
    String advisorUUID = (String) jsonObject.get(STUDENT_ADVISOR);
    if (advisorUUID != null)
      student.setAdvisor((Advisor) uuidToObjectMap.get(UUID.fromString(advisorUUID)));

    for (Object obj : (JSONArray) jsonObject.get(STUDENT_TAKEN_COURSES)) {
      JSONObject finishedCourseJSON = (JSONObject) obj;
      Course course = (Course) uuidToObjectMap
              .get(UUID.fromString((String) finishedCourseJSON.get(FINISHED_COURSE_COURSE_ID)));
      Grade grade = Grade.valueOf((String) finishedCourseJSON.get(FINISHED_COURSE_GRADE));
      JSONObject semester = (JSONObject) finishedCourseJSON.get(FINISHED_COURSE_SEMESTER);
      Season season = Season.valueOf((String) semester.get(SEMESTER_SEASON));
      int year = Math.toIntExact((long) semester.get(SEMESTER_YEAR));

      FinishedCourse finishedCourse = new FinishedCourse(course, grade, new Semester(season, year));
      student.addTakenCourse(finishedCourse);
    }

    for (Object course : (JSONArray) jsonObject.get(STUDENT_CURRENT_COURSES)) {
      student.addCurrentCourse((Course) uuidToObjectMap.get(UUID.fromString((String) course)));
    }
  }

  private static Advisor createUnfinishedAdvisor(JSONObject jsonObject) {
    String firstName = (String) jsonObject.get(USER_FIRST_NAME);
    String middleName = (String) jsonObject.get(USER_MIDDLE_NAME);
    String lastName = (String) jsonObject.get(USER_LAST_NAME);
    String uscId = (String) jsonObject.get(USER_USC_ID);
    String vipId = (String) jsonObject.get(USER_VIP_ID);
    String userName = (String) jsonObject.get(USER_USER_NAME);
    UUID userId = UUID.fromString((String) jsonObject.get(USER_ID));
    // add advisees after other objects are initialized
    return new Advisor(firstName, middleName, lastName, uscId, vipId, userName, userId, new ArrayList<>());
  }

  private static void finishAdvisor(Advisor advisor, JSONObject jsonObject, HashMap<UUID, Object> uuidToObjectMap) {
    for (Object adviseeUUID : (JSONArray) jsonObject.get(ADVISOR_ADVISEES)) {
      advisor.addAdvisee((Student) uuidToObjectMap.get(UUID.fromString((String) adviseeUUID)));
    }
  }
}
