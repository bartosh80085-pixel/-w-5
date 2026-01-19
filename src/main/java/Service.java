import java.io.*;
import java.util.*;

public class Service {
  private static final String DB_FILE = "db.txt";

  public void saveStudent(Student student) {
    try (FileWriter fw = new FileWriter(DB_FILE, true);
        BufferedWriter bw = new BufferedWriter(fw)) {
      bw.write(student.toString());
      bw.newLine();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public List<Student> loadStudents() {
    List<Student> students = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(DB_FILE))) {
      String line;
      while ((line = br.readLine()) != null) {
        students.add(Student.fromString(line));
      }
    } catch (IOException e) {

    }
    return students;
  }

  public List<Student> findStudentByName(String name) {
    List<Student> result = new ArrayList<>();
    for (Student s : loadStudents()) {
      if (s.getFirstName().equalsIgnoreCase(name)) {
        result.add(s);
      }
    }
    return result;
  }

  public void deleteStudent(String firstName, String lastName) {
    List<Student> students = loadStudents();
    students.removeIf(s -> s.getFirstName().equalsIgnoreCase(firstName)
        && s.getLastName().equalsIgnoreCase(lastName));
    saveAll(students);
  }

  public void updateStudentAge(String firstName, String lastName, int newAge) {
    List<Student> students = loadStudents();
    for (Student s : students) {
      if (s.getFirstName().equalsIgnoreCase(firstName)
          && s.getLastName().equalsIgnoreCase(lastName)) {
        s.setAge(newAge);
      }
    }
    saveAll(students);
  }

  private void saveAll(List<Student> students) {
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(DB_FILE))) {
      for (Student s : students) {
        bw.write(s.toString());
        bw.newLine();
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}