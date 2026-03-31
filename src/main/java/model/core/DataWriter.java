package model.core;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;
import java.util.UUID;

import org.json.simple.*;

@SuppressWarnings("unchecked")
public class DataWriter extends DataConstants {
  public static void writeData() {
    try {
      writeData(
              new FileWriter(COURSES_JSON),
              new FileWriter(COURSE_GROUPS_JSON),
              new FileWriter(MAJORS_JSON),
              new FileWriter(STUDENTS_JSON),
              new FileWriter(ADVISORS_JSON));
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public static void writeData(
          Writer coursesWriter,
          Writer courseGroupsWriter,
          Writer majorsWriter,
          Writer studentsWriter,
          Writer advisorsWriter) {
    HashMap<Object, UUID> objectToUUIDMap = new HashMap<>();

    for (Course course : Courses.getInstance().getCourses()) {
      objectToUUIDMap.put(course, course.getCourseId());
    }
    for (Student student : Students.getInstance().getStudents()) {
      objectToUUIDMap.put(student, student.getUserId());
    }
    for (Advisor advisor : Advisors.getInstance().getAdvisors()) {
      objectToUUIDMap.put(advisor, advisor.getUserId());
    }
    for (CourseGroup courseGroup : CourseGroups.getInstance().getCourseGroups()) {
      objectToUUIDMap.put(courseGroup, courseGroup.getGroupId());
    }
    for (Major major : Majors.getInstance().getMajors()) {
      objectToUUIDMap.put(major, major.getMajorId());
    }

    try {
      JSONArray courses = createCoursesJSON(objectToUUIDMap);
      courses.writeJSONString(coursesWriter);
      coursesWriter.flush();
    } catch (IOException e) {
      e.printStackTrace();
    }

    try {
      JSONArray majors = createMajorsJSON(objectToUUIDMap);
      majors.writeJSONString(majorsWriter);
      majorsWriter.flush();
    } catch (IOException e) {
      e.printStackTrace();
    }

    try {
      JSONArray courseGroups = createCourseGroupsJSON(objectToUUIDMap);
      courseGroups.writeJSONString(courseGroupsWriter);
      courseGroupsWriter.flush();
    } catch (IOException e) {
      e.printStackTrace();
    }

    try {
      JSONArray students = createStudentsJSON(objectToUUIDMap);
      students.writeJSONString(studentsWriter);
      studentsWriter.flush();
    } catch (IOException e) {
      e.printStackTrace();
    }

    try {
      JSONArray advisors = createAdvisorsJSON(objectToUUIDMap);
      advisors.writeJSONString(advisorsWriter);
      advisorsWriter.flush();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  // #region Courses
  private static JSONArray createCoursesJSON(HashMap<Object, UUID> objectToUUIDMap) {
    JSONArray output = new JSONArray();
    for (Course course : Courses.getInstance().getCourses()) {
      output.add(createCourseJSON(course, objectToUUIDMap));
    }

    return output;
  }

  private static JSONObject createCourseJSON(Course course, HashMap<Object, UUID> objectToUUIDMap) {
    JSONObject courseObject = new JSONObject();
    courseObject.put(COURSE_ID, course.getCourseId().toString());
    courseObject.put(COURSE_SUBJECT, course.getSubject());
    courseObject.put(COURSE_NAME, course.getName());
    courseObject.put(COURSE_DESCRIPTION, course.getDescription());
    courseObject.put(COURSE_NUMBER, course.getCourseNumber());
    courseObject.put(COURSE_CREDIT_HOURS, course.getCreditHours());

    JSONArray requirements = new JSONArray();
    for (CourseRequirement requirement : course.getRequirements()) {
      requirements.add(createCourseRequirementJSON(requirement, objectToUUIDMap));
    }
    courseObject.put(COURSE_REQUIREMENTS, requirements);

    return courseObject;
  }

  private static JSONObject createCourseRequirementJSON(CourseRequirement courseRequirement,
                                                        HashMap<Object, UUID> objectToUUIDMap) {
    JSONObject requirementObject = new JSONObject();

    JSONArray courses = new JSONArray();
    for (RequirementInfo requirementInfo : courseRequirement.getCourses()) {
      courses.add(createRequirementInfoJSON(requirementInfo, objectToUUIDMap));
    }
    requirementObject.put(COURSE_REQUIREMENT_COURSES, courses);

    return requirementObject;
  }

  private static JSONObject createRequirementInfoJSON(RequirementInfo requirementInfo,
                                                      HashMap<Object, UUID> objectToUUIDMap) {
    JSONObject requirementObject = new JSONObject();

    requirementObject.put(REQUIREMENT_INFO_COURSE_ID, objectToUUIDMap.get(requirementInfo.getCourse()).toString());

    requirementObject.put(REQUIREMENT_INFO_MINIMUM_GRADE,
            requirementInfo.getMinimumGrade().map((x) -> x.name()).orElse(null));

    requirementObject.put(REQUIREMENT_INFO_IS_PREREQ, requirementInfo.getIsPrereq());
    requirementObject.put(REQUIREMENT_INFO_IS_COREQ, requirementInfo.getIsCoreq());

    return requirementObject;
  }
  // #endregion

  // #region Majors
  private static JSONArray createMajorsJSON(HashMap<Object, UUID> objectToUUIDMap) {
    JSONArray majors = new JSONArray();

    for (Major major : Majors.getInstance().getMajors()) {
      majors.add(createMajorJSON(major, objectToUUIDMap));
    }

    return majors;
  }

  private static JSONObject createMajorJSON(Major major, HashMap<Object, UUID> objectToUUIDMap) {
    JSONObject majorJSON = new JSONObject();

    majorJSON.put(MAJOR_ID, major.getMajorId().toString());
    majorJSON.put(MAJOR_NAME, major.getName());
    majorJSON.put(MAJOR_SCHOOL, major.getSchool());
    majorJSON.put(MAJOR_MIN_GPA, major.getMinGPA());

    JSONArray courseGroups = new JSONArray();
    for (CourseGroup courseGroup : major.getCourseGroups()) {
      courseGroups.add(objectToUUIDMap.get(courseGroup).toString());
    }
    majorJSON.put(MAJOR_COURSE_GROUPS, courseGroups);

    return majorJSON;
  }
  // #endregion

  // #region CourseGroup
  private static JSONArray createCourseGroupsJSON(HashMap<Object, UUID> objectToUUIDMap) {
    JSONArray courseGroups = new JSONArray();

    for (CourseGroup courseGroup : CourseGroups.getInstance().getCourseGroups()) {
      courseGroups.add(createCourseGroupJSON(courseGroup, objectToUUIDMap));
    }

    return courseGroups;
  }

  private static JSONObject createCourseGroupJSON(CourseGroup courseGroup, HashMap<Object, UUID> objectToUUIDMap) {
    JSONObject courseGroupJSON = new JSONObject();

    courseGroupJSON.put(COURSE_GROUP_ID, courseGroup.getGroupId().toString());
    courseGroupJSON.put(COURSE_GROUP_NAME, courseGroup.getName());
    courseGroupJSON.put(COURSE_GROUP_MIN_GRADE, courseGroup.getMinGrade().map(x -> x.name()).orElse(null));

    JSONArray requirements = new JSONArray();
    for (GroupRequirement groupRequirement : courseGroup.getRequirements()) {
      requirements.add(createGroupRequirement(groupRequirement, objectToUUIDMap));
    }
    courseGroupJSON.put(COURSE_GROUP_REQS, requirements);

    return courseGroupJSON;
  }

  // #endregion
  // #region GroupRequirement
  private static JSONObject createGroupRequirement(GroupRequirement groupRequirement,
                                                   HashMap<Object, UUID> objectToUUIDMap) {
    JSONObject groupReqJSON = new JSONObject();

    groupReqJSON.put(GROUP_REQ_AMT_NEEDED, groupRequirement.getAmountNeeded());
    JSONArray courses = new JSONArray();
    for (ArrayList<Course> innerCourses : groupRequirement.getCourses()) {
      JSONArray innerCoursesJSON = new JSONArray();
      for (Course course : innerCourses) {
        innerCoursesJSON.add(objectToUUIDMap.get(course).toString());
      }
      courses.add(innerCoursesJSON);
    }
    groupReqJSON.put(GROUP_REQ_COURSES, courses);

    return groupReqJSON;
  }

  // #endregion
  // #region User
  private static JSONObject createUserJSON(User user) {
    JSONObject userJSON = new JSONObject();

    userJSON.put(USER_ID, user.getUserId().toString());
    userJSON.put(USER_FIRST_NAME, user.getFirstName());
    userJSON.put(USER_MIDDLE_NAME, user.getMiddleName());
    userJSON.put(USER_LAST_NAME, user.getLastName());
    userJSON.put(USER_USC_ID, user.getUscID());
    userJSON.put(USER_VIP_ID, user.getVipID());
    userJSON.put(USER_USER_NAME, user.getUserName());

    return userJSON;
  }
  // #endregion

  // #region Student
  private static JSONArray createStudentsJSON(HashMap<Object, UUID> objectToUUIDMap) {
    JSONArray students = new JSONArray();

    for (Student student : Students.getInstance().getStudents()) {
      students.add(createStudentJSON(student, objectToUUIDMap));
    }

    return students;
  }

  private static JSONObject createStudentJSON(Student student, HashMap<Object, UUID> objectToUUIDMap) {
    JSONObject studentJSON = createUserJSON(student);

    studentJSON.put(STUDENT_MAJOR, objectToUUIDMap.get(student.getMajor()).toString());
    studentJSON.put(STUDENT_ADVISOR, objectToUUIDMap.get(student.getAdvisor()).toString());

    JSONArray takenCourses = new JSONArray();
    for (FinishedCourse finishedCourse : student.getTakenCourses()) {
      takenCourses.add(createFinishedCourseJSON(finishedCourse, objectToUUIDMap));
    }
    studentJSON.put(STUDENT_TAKEN_COURSES, takenCourses);

    JSONArray currentCourses = new JSONArray();
    for (Course course : student.getCurrentCourses()) {
      currentCourses.add(objectToUUIDMap.get(course).toString());
    }
    studentJSON.put(STUDENT_CURRENT_COURSES, currentCourses);

    return studentJSON;
  }

  private static JSONObject createFinishedCourseJSON(FinishedCourse course, HashMap<Object, UUID> objectToUUIDMap) {
    JSONObject jsonObject = new JSONObject();

    jsonObject.put(FINISHED_COURSE_COURSE_ID, objectToUUIDMap.get(course.getCourse()).toString());
    jsonObject.put(FINISHED_COURSE_GRADE, course.getGrade().name());
    jsonObject.put(FINISHED_COURSE_SEMESTER, createSemesterJSON(course.getSemester()));

    return jsonObject;
  }

  private static JSONObject createSemesterJSON(Semester semester) {
    JSONObject jsonObject = new JSONObject();

    jsonObject.put(SEMESTER_SEASON, semester.getSeason().name());
    jsonObject.put(SEMESTER_YEAR, semester.getYear());

    return jsonObject;
  }
  // #endregion Student

  // #region Advisor
  private static JSONArray createAdvisorsJSON(HashMap<Object, UUID> objectToUUIDMap) {
    JSONArray advisors = new JSONArray();

    for (Advisor advisor : Advisors.getInstance().getAdvisors()) {
      advisors.add(createAdvisorJSON(advisor, objectToUUIDMap));
    }

    return advisors;
  }

  private static JSONObject createAdvisorJSON(Advisor advisor, HashMap<Object, UUID> objectToUUIDMap) {
    JSONObject studentJSON = createUserJSON(advisor);

    JSONArray advisees = new JSONArray();
    for (Student student : advisor.getAdvisees()) {
      advisees.add(objectToUUIDMap.get(student).toString());
    }
    studentJSON.put(ADVISOR_ADVISEES, advisees);

    return studentJSON;
  }
  // #endregion Advisor
}
