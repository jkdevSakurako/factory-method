public class Client {
    public static void main(String[] args) {
        FabriqueProduit fabrique = new FabriqueProduit();
        for (String type : new String[] {
                FabriqueProduit.TYPE_A,
                FabriqueProduit.TYPE_B,
                FabriqueProduit.TYPE_C,
                FabriqueProduit.TYPE_D}) {
            Produit produit = fabrique.createProduit(type);
            produit.methodeproduit();
        }

        try {
            fabrique.createProduit("X");
            throw new AssertionError("Un type inconnu doit etre refuse");
        } catch (IllegalArgumentException expected) {
            System.out.println(expected.getMessage());
        }
    }
}
