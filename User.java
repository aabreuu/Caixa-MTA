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


public calculateAge(Integer actualYear, Integer yearBirth, Integer idade){ // NÃO É INT AGE, USAR DATA E RETORNAR IDADE  <--- como assim poura?
    System.out.println("Digite o ano atual: ");
    Integer yearNow = sc.nextInt();
    yearNow -= yearBirth;


    Integer idade = yearNow - yearBirth; // Imagine que quando a gente subtrair a data de nascimento do usuário com a data atual irá obter a idade
    return idade; // Aqui a gente retorna a idade que O USUÁRIO NÃO DEVE VER NO SISTEMA
 // ano de nascimento - ano atual = idade ? usar o ano como para calcular a idade?
}
}
