package sn.badaradev.l2GL.app.modele;

public class Note {
   private  Etudiant etudiant;
   private Module module;
   private double valeur ; 
   public Note (Etudiant e, Module m, double valeur){
        if((e!=null && m!=null) && (0 <= valeur && valeur <= 20)){
            this.etudiant = e;
            this.module = m;
            this.valeur = valeur;
        } else {
            throw new IllegalArgumentException("Etudiant et module ne doivent pas etre null et la valeur doit etre comprise entre 0 et 20");
        }

   }
   public Module getModdule(){
      return this.module;
   }
   public Etudiant getEtudiant(){
      return this.etudiant;
   }
   public double getValeur(){
      return this.valeur;
   }
   public void setValeur(double valeur){
      if(0 <= valeur && valeur <= 20){
         this.valeur=valeur;
      }else{
         throw new IllegalArgumentException("Note doit etre comprise entre 0 et 20");
      }

   }
   public double points(){
      return this.valeur*this.module.getCoefficient();
   }
   @Override
   public String toString() {
       return "Note{etudiant=" + etudiant + ", module=" + module + ", valeur=" + valeur + "}";
   }
}
