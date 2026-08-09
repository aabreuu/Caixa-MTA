import java.util.Scanner;

// POR FAVOR NÃO ALTERE! (assinado: arthur)
public class Menu {

    public static void main(String[] args) {

            Scanner menu = new Scanner (System.in);

            while (true) {

                System.out.println("Menu\n\n");
                System.out.println("------------------------------\n");
                System.out.println("Opção 1\n");
                System.out.println("Opção 2\n");
                System.out.println("Opção 3\n");
                System.out.println("Opção 4\n");
                System.out.println("------------------------------\\n");
                System.out.println("Digite uma opção: ");

                int opcao = menu.nextInt();

                switch (opcao) { // Break temporário ;w;
                    case 1:
                        break;

                    case 2:
                        break;

                    case 3:
                        break;

                    default: // Caso o usuário digite algo fora das opções
                        break;
                }
            }
    }
}
