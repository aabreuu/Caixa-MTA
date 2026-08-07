public class Main{

    public static void main(String [] args){

        System.out.print("Carregando...");
        User user1 = new User("João", "123.456.789-00", 1999);
        int year = user1.calculateAge();           // <-- não está implementado
        System.out.println(year); // acho que está muito errado isso :p


    }

   
}

