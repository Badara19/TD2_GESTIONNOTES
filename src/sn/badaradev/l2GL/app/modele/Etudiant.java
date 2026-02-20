package sn.badaradev.l2GL.app.modele;

public class Etudiant {
    private String nom; 
    private String matricule ;
    private static int compteur = 0;

    public Etudiant(String matricule){
        if (matricule==""){
            throw new IllegalArgumentException("Le matricule ne peut pas etre null");
        }
        this(matricule,"Inconnue");
        compteur++;
    }
    public Etudiant(String matricule, String nom){
       if(matricule=="" || nom==""){
           throw new IllegalArgumentException("Tout les champs doivent etre remplis");
       }
        this.matricule=matricule;
        this.nom=nom;
        compteur++;
    }
    public String GetMatricule(){
        return this.matricule;
    }
    public String GetNom(){
        return this.nom;
    }
    public void setNom(String nom){
        if(nom==""){
            throw new IllegalArgumentException("Le nom ne peut pas etre null");
        }
        this.nom=nom;
    }
    public void afficher(){
        System.out.println("Matricule : "+this.matricule);
        System.out.println("Nom : "+this.nom);
    }
    @Override
        public String toString() {
        return "Etudiant{matricule=" + matricule + ", nom=" + nom + "}";
    }
    public static int getCompteur(){
        return compteur;
    }
}
