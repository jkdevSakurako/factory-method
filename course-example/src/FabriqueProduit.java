public class FabriqueProduit {
    public static final String TYPE_A = "A";
    public static final String TYPE_B = "B";
    public static final String TYPE_C = "C";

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
        throw new IllegalArgumentException("Type de produit inconnu: " + type);
    }
}
