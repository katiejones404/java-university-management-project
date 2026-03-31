package model.core;

import java.util.UUID;

public class Administrator extends User {
  private String adminKey;

  public Administrator(String firstName, String middleName, String lastName, String uscID, String vipID, String userName, UUID userId, String adminKey) {
    super(firstName, middleName, lastName, uscID, vipID, userName, userId);
    this.setAdminKey(adminKey);
  }

  public void setAdminKey(String adminKey) {
    this.adminKey = adminKey;
  }

  public String getAdminKey() {
    return adminKey;
  }
}
