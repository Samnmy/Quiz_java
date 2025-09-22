import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<String, Integer> puntuaciones = new HashMap<>();

        puntuaciones.put("Kevin", 85);
        puntuaciones.put("Robin", 85);
        puntuaciones.put("Kevin", 95);

        System.out.println(puntuaciones.get("Robin"));
    }
}
