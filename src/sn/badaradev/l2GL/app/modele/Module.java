package sn.badaradev.l2GL.app.modele;

public class Module{
    private String code; 
    private String  libelle;
    private double coefficient;

    public Module(String code, String libelle, double coefficient){
        if(code=="" || libelle=="" || coefficient<=0){
            throw new IllegalArgumentException("Tout les champs doivent etre remplis et le coefficient doit etre superieur a 0");
        }
        this.code=code;
        this.libelle=libelle;
        this.coefficient=coefficient;
    }
    public Module(String code, String libelle) {
        if(code=="" || libelle==""){
            throw new IllegalArgumentException("Tout les champs doivent etre remplis");
        }
        this.code=code;
        this.libelle=libelle;
        this.coefficient=1.0;
    }
    public void afficherModule(){
        System.out.println("Code : "+this.code);
        System.out.println("Libelle : "+this.libelle);
        System.out.println("Coefficient : "+this.coefficient);
    }
    public double getCoefficient(){
        return this.coefficient ;
    }
    @Override
public String toString() {
    return "Module{code=" + code + ", libelle=" + libelle + ", coefficient=" + coefficient + "}";
}

    
}
