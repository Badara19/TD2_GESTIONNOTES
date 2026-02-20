package sn.badaradev.l2GL;
import sn.badaradev.l2GL.app.modele.Etudiant;
import sn.badaradev.l2GL.app.modele.Module;
import sn.badaradev.l2GL.app.modele.Note;
public class Main {
     public static void main(String[] args){
    
    //     System.out.println("Ok java fonctionne!");
    // }
    //     Etudiant etu1=new Etudiant( "", "frgrgg");
    //     etu1.afficher();
    // 
    //     
    //     Etudiant etu1=new Etudiant( "2022-001", "Aliou");
    //     Etudiant etu2=new Etudiant( "2022-002");
    //     etu1.afficher();
    //     etu2.afficher();
    //
//    
//         Module m1 = new Module("INFO1","Informatique 1", 3.0);
//         Module m2 = new Module("ANG1","Anglais");
//         m1.afficherModule();
//         m2.afficherModule();

        // Etudiant etu1=new Etudiant( "2022-001", "Aliou");
        // Module m1 = new Module("INFO1","Informatique 1", 3.0);
        // Note n1 = new Note(etu1, m1, 15.5);
        // //Note n1 = new Note(etu1, m1, 24.5);
        // System.out.println(n1.points());

        Etudiant etu1 =new Etudiant( "2022-001", "Aliou");
        Module m1 = new Module("INFO1","Informatique 1", 3.0);
        Note n1 = new Note(etu1, m1, 15.5);
        System.out.println(etu1);
        System.out.println(m1);
        System.out.println(n1);

        System.out.println("Bilan TD2: Nombre d'etudiants créés: "+Etudiant.getCompteur() +" Derniere note:"+n1.getValeur()+ " Points:"+n1.points());
      

     } 

}