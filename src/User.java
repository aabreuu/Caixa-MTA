import java.util.Scanner;
import java.time.chronos;

private char year_actual = Year.now();// testes https://medium.com/@gui.dani13/trabalhando-com-datas-em-java-9ae035c80707

public class User {
    String name;
    String cpf;
    Integer yearBirth; // data ou ano de nascimento

    Scanner sc = new Scanner (System.in);

    User(String name, String cpf, Integer yearBirth) {
        this.name = name;
        this.cpf = cpf;
        this.yearBirth = yearBirth;
    }


    public int calculateAge(Integer actualYear, Integer yearBirth, Integer idade){ 
        System.out.println("Digite o ano atual: ");
        Integer yearNow = sc.nextInt();
        yearNow -= yearBirth;


        idade = yearNow - yearBirth;
        return idade;
    }
}
