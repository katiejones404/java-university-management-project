package model.core;

import java.util.*;
import java.util.stream.Collectors;

public class AppFacade {
  private User currentUser;
  
  private static AppFacade instance;
  
  public static AppFacade getInstance() {
    if (instance == null) {
      instance = new AppFacade();
    }
    return instance;
  }

  private AppFacade() {
//    DataLoader.loadData();
  }

  public AppFacade(User currentUser) {
    this.currentUser = currentUser;

  }
  
  // Passwords are ignored for now as we do not store passwords
  public boolean loginStudent(String username, String password) {
    Optional<Student> student = Students.getInstance().getStudents()
            .stream()
            .filter(x -> x.getUserName().equals(username))
            .findAny();

    currentUser = student.orElse(null);
    
    
    return student.isPresent();
  }
  
  // Passwords are ignored for now as we do not store passwords
  public boolean loginAdvisor(String username, String password) {
    System.out.println(Advisors.getInstance().getAdvisors().size());
    for (Advisor advisor :
            Advisors.getInstance().getAdvisors()) {
      System.out.println(advisor.getUserName());
    }
    Optional<Advisor> advisor = Advisors.getInstance().getAdvisors()
            .stream()
            .filter(x -> x.getUserName().equals(username))
            .findAny();
    
    currentUser = advisor.orElse(null);

    return advisor.isPresent();
  }

  public void login(String username, String password) {
    // Assume studentsList is a list of Student objects containing user information
    ArrayList<Student> studentsList = Students.getInstance().getStudents();

    for (Student student : studentsList) {
        if (student.getUserName().equals(username)) {
            System.out.println("Login successful!");
            // Perform any additional actions after successful login
            return;
        }
    }

    System.out.println("Invalid username or password. Please try again.");
}

  public User getUser() {
    return currentUser;
  }
  
  public Optional<Student> tryGetStudent() {
    return currentUser instanceof Student ? Optional.of((Student) currentUser) : Optional.empty();
  }
  
  public Optional<Advisor> tryGetAdvisor() {
    return currentUser instanceof Advisor ? Optional.of((Advisor) currentUser) : Optional.empty();
  }

  public void setUser(User user) {
    this.currentUser = user;
  }

  public void logout() {
    this.currentUser = null;
  }

  public boolean tryAddFinishedCourse(Course course, Grade grade, Semester semester) {

    FinishedCourse finishedCourse = new FinishedCourse(course, grade, semester);

    finishedCourse.setCourse(course);
    finishedCourse.setGrade(grade);
    finishedCourse.setSemester(semester);
    // Implementation

    return false;
  }


  public boolean tryCanTakeCourse(Course courseCode) {
    // Implementation
    return false;
  }

  public boolean tryCreateOverride(Student student, Course courseCode) {
    // Implementation
    return false;
  }

  public String getSemesterOffered(Course course) {

    return course.getSeasonsOffered()
            .stream()
            .map(x -> x.toString())
            .collect(Collectors.joining(" "));
  }

  public String printMajorProgress() {
    // Implementation
    Student student = (Student) currentUser;
    String progress = "";
    progress += "Classes taken: ";
    ArrayList<FinishedCourse> takenCourses = student.getTakenCourses();
    for (int i = 0; i < takenCourses.size(); i++) {
      progress += takenCourses.get(i).toString() + "\n";
    }
    progress += "Classes missing: ";
    //reference MissingClasses class in Student after it is finished;

    return progress;


  }

  public Grade getGrade(FinishedCourse course) {
    Student student = (Student) currentUser;
    ArrayList<FinishedCourse> finishedCourses = student.getTakenCourses();

    for (FinishedCourse finishedCourse : finishedCourses) {
      if (finishedCourse.getCourse().equals(course.getCourse())) {
        return finishedCourse.getGrade();
      }
    }


    return null;
  }

  public boolean tryChangeMajor(Major major) {
    Student student = (Student) currentUser;
    if (major == null) {
      return false;
    } else {
      student.changeMajorRequest(major);
      return true;
    }

  }

  public boolean getFailRisk() {
    Student student = (Student) currentUser;
    if ((student.calcMajorGPA() < 2.0) || (student.calcGPA() < 2.0)) {
      return true;
    } else {
      return false;
    }

  }

  public void generate8SemesterPlan() {
    if (currentUser instanceof Student) {
      Student student = (Student) currentUser;
      ArrayList<Course> currentCourses = student.getCurrentCourses();

      // Separate current courses by seasons
      Map<Season, ArrayList<Course>> coursesBySeason = separateCoursesBySeason(currentCourses);

      // Generate the 8-semester plan
      for (int semester = 1; semester <= 4; semester++) {
        System.out.println("Semester " + semester);
        for (Season season : Season.values()) {
          ArrayList<Course> courses = coursesBySeason.get(season);
          if (courses != null && !courses.isEmpty()) {
            System.out.println(season + " " + semester + ": " + courses.get(0).getName());
            courses.remove(0);
          }
        }
      }
    } else {
      System.out.println("Error: Current user is not a student.");
    }
  }

  private Map<Season, ArrayList<Course>> separateCoursesBySeason(ArrayList<Course> courses) {
    Map<Season, ArrayList<Course>> coursesBySeason = new EnumMap<>(Season.class);
    for (Course course : courses) {
      ArrayList<Season> seasonsOffered = course.getSeasonsOffered();
      for (Season season : seasonsOffered) {
        ArrayList<Course> seasonCourses = coursesBySeason.computeIfAbsent(season, k -> new ArrayList<>());
        seasonCourses.add(course);
      }
    }
    return coursesBySeason;
  }

  public String displayDegreeProgress() {
    Student student = (Student) currentUser;
    double degreeProgress = student.calcDegreeProgress();
    return "You are " + degreeProgress + "% done with your degree!";
  }

  public String displayTakenCourses() {
    Student student = (Student) currentUser;
    ArrayList<FinishedCourse> takenCourses = student.getTakenCourses();
    String displayTakenCourses = " ";
    for (int i = 0; i < takenCourses.size(); i++) {
      displayTakenCourses += takenCourses.get(i).toString() + "\n";
      displayTakenCourses += "Grade you earned: ";
      displayTakenCourses += takenCourses.get(i).getGrade() + "\n";
    }
    return displayTakenCourses;
  }

  public void advisorAddNote(Student student, String message) {
    if (message != null) {
      student.addNote(message);
    }
  }

  public Advisor createAdvisorAccount(String firstName, String middleName, String lastName, String uscID, String vipID, String username, UUID advisorUUID, ArrayList<Student> advisees) {
    Advisor newAdvisor = new Advisor(firstName, middleName, lastName, uscID, vipID, username, advisorUUID, advisees);
    Advisors.getInstance().addAdvisor(newAdvisor);
    return newAdvisor;
  }

  public void addAdvisee(Student student) {
    Advisor advisor = (Advisor) currentUser;
    advisor.addAdvisee(student);
  }
}
