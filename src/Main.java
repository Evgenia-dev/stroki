public class Main {
    public static void main(String[] args) {
        String phone = "79046758767";
        phone = phone.replace(" ", "");
        phone = phone.replace(" + ", "");
        phone = phone.replace("-", "");
        if (phone.length() == 10) {
            phone = '7' + phone;
        } else if (phone.length() > 11) {
            throw new RuntimeException("Телефон слишком длинный");
        } else if (phone.length() < 10) {
            throw new RuntimeException("Телефон слишком короткий");
        } else if (phone.length() == 11 && phone.charAt(0) != '7') {
            throw new RuntimeException("Среди нас посторонний!");
        }
        System.out.println("phone = " + phone);
        String expectingPhone = "79046758767";
        if (phone.equals(expectingPhone)) {
            System.out.println("Успех");
        } else {
            System.out.println("Неудача");
        }
//        task1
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