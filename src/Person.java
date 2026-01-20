public class Person {
    private int identifiant ;
    private String nomComplet;

    public Person(String nomComplet , int identifiant) {
        this.nomComplet = nomComplet;
        this.identifiant = identifiant;
    }

    public String getNomComplet() {
        return nomComplet;
    }

    public void setNomComplet(String nomComplet) {
        this.nomComplet = nomComplet;
    }

    public int getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(int identifiant) {
        this.identifiant = identifiant;
    }

}
