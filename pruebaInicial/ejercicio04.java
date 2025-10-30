package pruebaInicial;

import java.util.ArrayList;
import java.util.HashMap;

public class ejercicio04 {
    public static void main(String[] args) {
        ArrayList<Integer> muestra = new ArrayList<>(); 
        for (int i = 0; i < 100000; i++) {
            muestra.add((int) (Math.random() * 10));
        }

        HashMap<Integer,Float> resultados = new HashMap<Integer,Float>();
        int counter = 1;
        
        for (Integer number : muestra) {
            if(resultados.containsKey(number)) {
                float aux = resultados.get(number);
                resultados.put(number, ((aux+1)/counter)*100);
            } else {
                resultados.put(number, (float) (1/counter)*100);
            }
            counter++;
        }
        
        System.out.println(resultados);
    }
}
