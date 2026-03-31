package model.core;

import java.util.ArrayList;
import java.util.UUID;
import java.util.Optional;

public class Advisors {

  private ArrayList<Advisor> advisors;
  private static Advisors instance;

  private Advisors() {
    advisors = new ArrayList<>();
  }

  public static Advisors getInstance() {
    if (instance == null) {
      instance = new Advisors();
    }
    return instance;
  }

  public ArrayList<Advisor> getAdvisors() {
    return advisors;
  }

  public void addAdvisor(Advisor advisor) {
    advisors.add(advisor);
  }

  public void removeAdvisor(Advisor advisor) {
    advisors.remove(advisor);
  }
  
  public Optional<Advisor> findByUUID(UUID userID) {
    for(int i=0; i<advisors.size(); i++) {
      if (advisors.get(i).getUserId().equals(userID)) {
        return Optional.of(advisors.get(i));
      }
    }
    return Optional.empty();
  }
}
