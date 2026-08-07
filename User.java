import java.util.Scanner;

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


void calculateAge(Integer actualYear, Integer yearBirth){ // NÃO É INT AGE, USAR DATA E RETORNAR IDADE  <--- como assim poura?
    System.out.println("Digite o ano atual: ");
    Integer yearNow = sc.nextInt();
    yearNow -= yearBirth;
 // ano de nascimento - ano atual = idade ? usar o ano como para calcular a idade?
}
}