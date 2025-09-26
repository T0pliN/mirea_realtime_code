package pack_2;

import java.lang.*;
import java.util.Scanner;

public class TestAuthor {
    public static void main(String[] args) {
        String email;
        Author v1 = new Author ("Fedor", "fedor.by@gmail.com", 'm');
        Scanner new_mail = new Scanner(System.in);
        System.out.println("Author {" + " name= " + v1.getName() + " email= " + v1.getEmail() +  " gender " + v1.getGender() + '}');
        System.out.println("Введите новый email: ");
        email = new_mail.nextLine();
        v1.setEmail(email);
        System.out.println("Author {" +  "name= " + v1.getName() + " email= " + v1.getEmail() + " gender " + v1.getGender() + '}');
    }
}
