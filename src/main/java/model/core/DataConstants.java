package model.core;

public class DataConstants {
  //#region File
  public static final String COURSES_JSON = "src/main/data/courses.json";
  public static final String COURSE_GROUPS_JSON = "src/main/data/courseGroups.json";
  public static final String MAJORS_JSON = "src/main/data/majors.json";
  public static final String STUDENTS_JSON = "src/main/data/students.json";
  public static final String ADVISORS_JSON = "src/main/data/advisors.json";
  //#endregion File
  //#region Course
  public static final String COURSE_ID = "courseId";
  public static final String COURSE_SUBJECT = "subject";
  public static final String COURSE_NUMBER = "courseNumber";
  public static final String COURSE_NAME = "name";
  public static final String COURSE_DESCRIPTION = "description";
  public static final String COURSE_CREDIT_HOURS = "creditHours";
  public static final String COURSE_REQUIREMENTS = "requirements";
  public static final String COURSE_SEASONS = "seasonsOffered";
  //#endregion Course
  //#region CourseRequirement
  public static final String COURSE_REQUIREMENT_COURSES = "courses";
  //#endregion CourseRequirement
  //#region RequirementInfo
  public static final String REQUIREMENT_INFO_COURSE_ID = "courseId";
  public static final String REQUIREMENT_INFO_MINIMUM_GRADE = "minimumGrade";
  public static final String REQUIREMENT_INFO_IS_PREREQ = "isPrereq";
  public static final String REQUIREMENT_INFO_IS_COREQ = "isCoreq";
  //#endregion RequirementInfo
  //#region Major
  public static final String MAJOR_ID = "majorId";
  public static final String MAJOR_NAME = "name";
  public static final String MAJOR_SCHOOL = "school";
  public static final String MAJOR_MIN_GPA = "minGPA";
  public static final String MAJOR_COURSES = "courses";
  public static final String MAJOR_COURSE_GROUPS = "requiredCourseGroups";
  //#endregion Major
  //#region CourseGroup
  public static final String COURSE_GROUP_ID = "groupId";
  public static final String COURSE_GROUP_NAME = "name";
  public static final String COURSE_GROUP_MIN_GRADE = "minimumGrade";
  public static final String COURSE_GROUP_REQS = "requirements";
  //#endregion CourseGroup
  //#region GroupRequirement
  public static final String GROUP_REQ_AMT_NEEDED = "amountNeeded";
  public static final String GROUP_REQ_COURSES = "courses";
  //#endregion GroupRequirement
  //#region User
  public static final String USER_ID = "userId";
  public static final String USER_FIRST_NAME = "firstName";
  public static final String USER_MIDDLE_NAME = "middleName";
  public static final String USER_LAST_NAME = "lastName";
  public static final String USER_USC_ID = "uscId";
  public static final String USER_VIP_ID = "vipId";
  public static final String USER_USER_NAME = "userName";
  //#endregion User
  //#region Student
  public static final String STUDENT_MAJOR = "majorId";
  public static final String STUDENT_ADVISOR = "advisor";
  public static final String STUDENT_TAKEN_COURSES = "takenCourses";
  public static final String STUDENT_CURRENT_COURSES = "currentCourses";
  public static final String STUDENT_NOTES = "notes";
  //#endregion
  //#region FinishedCourse
  public static final String FINISHED_COURSE_COURSE_ID = "courseId";
  public static final String FINISHED_COURSE_GRADE = "grade";
  public static final String FINISHED_COURSE_SEMESTER = "semester";
  //#endregion FinishedCourse
  //#region Semester
  public static final String SEMESTER_SEASON = "season";
  public static final String SEMESTER_YEAR = "year";
  //#endregion
  //#region Advisor
  public static final String ADVISOR_ADVISEES = "advisees";
  //#endregion Advisor
}
