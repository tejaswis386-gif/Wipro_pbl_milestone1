import java.util.*;

public class map3 {
    public static void main(String[] args) {
        Properties states = new Properties();
        
        states.put("Andhra Pradesh", "Amaravati");
        states.put("Telangana", "Hyderabad");
        states.put("Karnataka", "Bengaluru");
        states.put("Tamil Nadu", "Chennai");
        
        System.out.println("States and Capitals:");
        Iterator<Map.Entry<Object, Object>> itr = states.entrySet().iterator();
        while(itr.hasNext()) {
            Map.Entry<Object, Object> entry = itr.next();
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}