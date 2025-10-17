import java.util.Scanner;

public class ZooManagement {
    int nbrCages;
    String zooName ;
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        ZooManagement myZoo = new ZooManagement() ;
         do {
             System.out.print("entrer le nombre de cages");
             while (!scanner.hasNextInt()){
                 System.out.println("entree invlide ! entrez un nombre entier positif :");
                 scanner.next();
             }
             myZoo.nbrCages = scanner.nextInt();
         } while(myZoo.nbrCages<=0);
         do {
             System.out.print("entrer le nom de zoo");
             myZoo.zooName= scanner.nextLine();
             if (myZoo.zooName.trim().isEmpty()) {
                 System.out.println("le nom du zoo ne peut pas etre vide");
             }

         } while (myZoo.zooName.trim().isEmpty());
         System.out.println(  myZoo.zooName  + "Comporte"+ myZoo.nbrCages +"cages");
    }
}
