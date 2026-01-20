public class Client extends Person{
    private int nbClient;

    public Client(int identifiant, String nomComplet , int nbClient) {
        super(nomComplet , identifiant);
        this.nbClient = nbClient;
    }

    public int getNbClient() {
        return nbClient;
    }

    public void setNbClient(int nbClient) {
        this.nbClient = nbClient;
    }

}
