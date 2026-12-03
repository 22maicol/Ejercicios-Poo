import java.util.HashMap;

public class Paises {
    public static void main(String[] args) {
        HashMap<String, String>Capitales= new HashMap<>();
        
        Capitales.put("colombia" ," bogota");
        Capitales.put("Perú", "Lima");
        Capitales.put("Chile", "Santiago");

        System.out.println(Capitales.get("colombia"));


    }
    
}
