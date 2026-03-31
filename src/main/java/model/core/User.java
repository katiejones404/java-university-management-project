package model.core;

import java.util.UUID;

public abstract class User {
  private String firstName;
  private String middleName;
  private String lastName;
  private String uscID;
  private String vipID;
  private String userName;
  private UUID userId;

  public User(String firstName, String middleName, String lastName, String uscID, String vipID, String userName,
              UUID userId) {
    this.setFirstName(firstName);
    this.setMiddleName(middleName);
    this.setLastName(lastName);
    this.setUscID(uscID);
    this.setVipID(vipID);
    this.setUserName(userName);
    this.setUserId(userId);
  }

  // Getters
  public String getFirstName() {
    return this.firstName;
  }

  public String getMiddleName() {
    return this.middleName;
  }

  public String getLastName() {
    return this.lastName;
  }

  public String getUscID() {
    return this.uscID;
  }

  public String getVipID() {
    return this.vipID;
  }

  public String getUserName() {
    return this.userName;
  }

  public UUID getUserId() {
    return this.userId;
  }

  // Setters
  public void setFirstName(String firstName) {
    if (firstName.length() > 1) {
      this.firstName = firstName;
    }
  }

  public void setMiddleName(String middleName) {
    if (middleName.length() > 1) {
      this.middleName = middleName;
    }
  }

  public void setLastName(String lastName) {
    if (lastName.length() > 1) {
      this.lastName = lastName;
    }
  }

  public void setUscID(String uscID) {
    if (uscID.length() > 1) {
      this.uscID = uscID;
    }
  }

  public void setVipID(String vipID) {
    if (vipID.length() == 8) {
      this.vipID = vipID;
    }
  }

  public void setUserName(String username) {
    if (username.length() > 2) {
      this.userName = username;
    }
  }

  public void setUserId(UUID userId) {
    this.userId = userId;
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof User)) return false;

    User other = (User) obj;

    return this.firstName.equals(other.firstName)
            && this.middleName.equals(other.middleName)
            && this.lastName.equals(other.lastName)
            && this.uscID.equals(other.uscID)
            && this.vipID.equals(other.vipID)
            && this.userName.equals(other.userName)
            && this.userId.equals(other.userId);
  }
}
