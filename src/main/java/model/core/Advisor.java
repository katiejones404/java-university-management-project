package model.core;

import java.util.ArrayList;
import java.util.UUID;

public class Advisor extends User {
  private ArrayList<Student> advisees;
  private static Advisor defaultAdvisor;
  public static Advisor getDefaultAdvisor() {
    if(defaultAdvisor == null) {
      defaultAdvisor = new Advisor("NO", " ", "ADVISOR", 
        "0000", "0000", "defAdvisor", 
        UUID.fromString("bce33434-6c37-4443-a057-54ac39173902"),
        new ArrayList<>());
    }
    return defaultAdvisor;
  }

  public Advisor(String firstName, String middleName, String lastName, String uscID,
  String vipID, String username) {
    super(firstName, middleName, lastName, uscID, vipID, username, UUID.randomUUID());
    advisees = new ArrayList<Student>();
  }

  public Advisor(String firstName, String middleName, String lastName, String uscID,
                 String vipID, String username, UUID userID, ArrayList<Student> advisees) {
    super(firstName, middleName, lastName, uscID, vipID, username, userID);
    this.setAdvisees(advisees);
  }

  public ArrayList<Student> getAdvisees() {
    return this.advisees;
  }

  public void addAdvisee(Student student) {
    advisees.add(student);
  }

  public void removeAdvisee(Student student) {
    advisees.remove(student);
  }

  public void setAdvisees(ArrayList<Student> advisees) {
    this.advisees = advisees;
  }

  public String lookUpStudent(String uscID) {
    for (int i = 0; i < advisees.size(); i++) {
      if (advisees.get(i).getUscID() == uscID) {
        return advisees.get(i).toString();
      }
    }
    return "Student not found.";
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof Advisor)) return false;

    return super.equals(obj);
  }
}
