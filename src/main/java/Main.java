import java.util.*;

public class Main {
  private static Scanner scanner = new Scanner(System.in);
  private static Service service = new Service();

  public static void main(String[] args) {
    while (true) {
      System.out.println("\nMENU");
      System.out.println("1. Dodaj studenta");
      System.out.println("2. Wypisz wszystkich studentów");
      System.out.println("3. Usuń studenta");
      System.out.println("4. Zaktualizuj wiek studenta");
      System.out.println("5. Znajdź studenta po imieniu");
      System.out.println("0. Wyjście");
      System.out.print("Wybierz opcję: ");

      String choice = scanner.nextLine();

      switch (choice) {
        case "1":
          addStudent();
          break;
        case "2":
          listStudents();
          break;
        case "3":
          deleteStudent();
          break;
        case "4":
          updateStudent();
          break;
        case "5":
          findStudent();
          break;
        case "0":
          System.out.println("Koniec programu.");
          return;
        default:
          System.out.println("Niepoprawna opcja!");
      }
    }
  }

  private static void addStudent() {
    System.out.print("Imię: ");
    String firstName = scanner.nextLine();
    System.out.print("Nazwisko: ");
    String lastName = scanner.nextLine();
    System.out.print("Wiek: ");
    int age = Integer.parseInt(scanner.nextLine());
    System.out.print("Data urodzenia: ");
    String birthDate = scanner.nextLine();

    Student student = new Student(firstName, lastName, age, birthDate);
    service.saveStudent(student);
    System.out.println("Student dodany.");
  }

  private static void listStudents() {
    List<Student> students = service.loadStudents();
    for (Student s : students) {
      System.out.println(s);
    }
  }

  private static void deleteStudent() {
    System.out.print("Imię: ");
    String firstName = scanner.nextLine();
    System.out.print("Nazwisko: ");
    String lastName = scanner.nextLine();

    service.deleteStudent(firstName, lastName);
    System.out.println("Operacja usuwania zakończona.");
  }

  private static void updateStudent() {
    System.out.print("Imię: ");
    String firstName = scanner.nextLine();
    System.out.print("Nazwisko: ");
    String lastName = scanner.nextLine();
    System.out.print("Nowy wiek: ");
    int newAge = Integer.parseInt(scanner.nextLine());

    service.updateStudentAge(firstName, lastName, newAge);
    System.out.println("Operacja aktualizacji zakończona.");
  }

  private static void findStudent() {
    System.out.print("Imię: ");
    String name = scanner.nextLine();
    List<Student> found = service.findStudentByName(name);
    for (Student s : found) {
      System.out.println(s);
    }
  }
}