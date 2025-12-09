import java.lang.reflect.Field;
import java.util.Scanner;

class MyString {
    private char[] value;

    public MyString(String s) {
        value = s.toCharArray();
    }

    @Override
    public String toString() {
        return new String(value);
    }
}

public class ReflectionStringDemo {
    public static void modifyString(MyString str, String newValue) throws Exception {
        Field valueField = MyString.class.getDeclaredField("value");
        valueField.setAccessible(true);
        char[] value = (char[]) valueField.get(str);

        int len = Math.min(value.length, newValue.length());
        for (int i = 0; i < len; i++) value[i] = newValue.charAt(i);
        for (int i = len; i < value.length; i++) value[i] = '\0';
    }
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        // Літерал
        MyString literal = new MyString("Hello literal");
        System.out.println("Лiтеральний рядок ДО: " + literal);
        System.out.print("Введiть нове значення для лiтерала: ");
        modifyString(literal, sc.nextLine());
        System.out.println("Лiтеральний рядок ПIСЛЯ: " + literal);
        System.out.println("\n----------------------\n");
        // Ввід користувача
        System.out.print("Введiть будь-який рядок: ");
        MyString userStr = new MyString(sc.nextLine());
        System.out.println("Ваш рядок ДО: " + userStr);
        System.out.print("Введiть нове значення для нього: ");
        modifyString(userStr, sc.nextLine());
        System.out.println("Ваш рядок ПIСЛЯ: " + userStr);
        sc.close();
    }
}
