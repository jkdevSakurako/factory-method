public class FabriqueProduit {
    public static final String TYPE_A = "A";
    public static final String TYPE_B = "B";
    public static final String TYPE_C = "C";
    public static final String TYPE_D = "D";

    public Produit createProduit(String type) {
        if (TYPE_A.equals(type)) {
            return new ProduitA();
        }
        if (TYPE_B.equals(type)) {
            return new ProduitB();
        }
        if (TYPE_C.equals(type)) {
            return new ProduitC();
        }
        if (TYPE_D.equals(type)) {
            return new ProduitD();
        }
        throw new IllegalArgumentException("Type de produit inconnu: " + type);
    }
}
