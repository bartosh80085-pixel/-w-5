public class Student {
  private String firstName;
  private String lastName;
  private int age;
  private String birthDate;

  public Student(String firstName, String lastName, int age, String birthDate) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.age = age;
    this.birthDate = birthDate;
  }

  public String getFirstName() {
    return firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public int getAge() {
    return age;
  }

  public String getBirthDate() {
    return birthDate;
  }

  public void setAge(int age) {
    this.age = age;
  }

  @Override
  public String toString() {
    return firstName + ";" + lastName + ";" + age + ";" + birthDate;
  }

  public static Student fromString(String line) {
    String[] parts = line.split(";");
    return new Student(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3]);
  }
}