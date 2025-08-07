public class Main {
    public static void main(String[] args) {
//       task1
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф.И.О. сотрудника - " + fullName);
    }

//    task 2
         String fullName = "Ivanov Ivan Ivanovich";
         String upperCaseFullName = fullName.toUpperCase();
         System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — "+upperCaseFullName);
    }

//    task 3
          String fullName = "Иванов Семён Семёнович";
          String modifiedFullName = fullName.replace('ё', 'е');
          System.out.println("Данные Ф. И. О. сотрудника — " + modifiedFullName);
    }
}
