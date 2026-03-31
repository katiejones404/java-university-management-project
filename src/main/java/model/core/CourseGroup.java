package model.core;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class CourseGroup {
  private UUID groupId;
  private String name;
  private Optional<Grade> minimumGrade;
  private ArrayList<GroupRequirement> requirements;

  public CourseGroup(String name) {
    this.groupId = UUID.randomUUID();
    this.name = name;
    this.minimumGrade = Optional.empty();
    this.requirements = new ArrayList<>();
  }

  public CourseGroup(UUID groupId, String name, Optional<Grade> minumumGrade, ArrayList<GroupRequirement> courses) {
    this.groupId = groupId;
    this.name = name;
    this.minimumGrade = minumumGrade;
    this.requirements = courses;
  }

  public void setMinimumGrade(Optional<Grade> minimumGrade) {
    this.minimumGrade = minimumGrade;
  }

  public Optional<Grade> getMinGrade() {
    return minimumGrade;
  }

  public UUID getGroupId() {
    return groupId;
  }

  public String getName() {
    return name;
  }

  public ArrayList<GroupRequirement> getRequirements() {
    return requirements;
  }

  public boolean isFulfilled(Student student) {
    return requirements.stream()
            .allMatch(x -> x.isFulfilled(student, minimumGrade.orElse(Grade.D)));
  }

  public CourseStatus getCourseStatus(Student student) {
    if (requirements.isEmpty()) {
      return CourseStatus.Passed;
    }

    ArrayList<CourseStatus> statuses = requirements.stream()
            .map(x -> x.getCourseStatus(student, minimumGrade.orElse(Grade.D)))
            .collect(Collectors.toCollection(ArrayList::new));

    if (statuses.stream()
            .allMatch(x -> x == CourseStatus.Passed)) {
      return CourseStatus.Passed;
    }

    if (statuses.stream()
            .anyMatch(x -> x == CourseStatus.Passed || x == CourseStatus.InProgress)) {
      return CourseStatus.InProgress;
    }

    return CourseStatus.NotTaken;
  }

  public String getCourseGroupStatusString(Student student) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(getCourseStatus(student).toString());
    stringBuilder.append(": " + name);

    for (GroupRequirement requirement : requirements) {
      stringBuilder.append("  ").append(requirement.getRequirementStatusString(student, minimumGrade.orElse(Grade.D))).append("\n");
    }

    return stringBuilder.toString();
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof CourseGroup)) return false;
    CourseGroup other = (CourseGroup) obj;

    return this.groupId.equals(other.groupId)
            && this.name.equals(other.name)
            && this.minimumGrade.equals(other.minimumGrade)
            && this.requirements.equals(other.requirements);
  }

}

