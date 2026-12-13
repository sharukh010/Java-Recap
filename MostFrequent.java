import java.util.*; 

public class MostFrequent {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in); 
        HashMap<String,Integer> map = new HashMap<>();
        int n = sc.nextInt(); 
        String[] chars = new String[n];
        for(int i = 0;i<n;i++){
            chars[i] = sc.next(); 
        } 

        for(String c: chars){
            if(map.get(c) == null){
                map.put(c,1);
            }else{
                map.put(c,map.get(c)+1); 
            }
        }

        List<Map.Entry<String,Integer>> entries = new ArrayList<>(map.entrySet());
        entries.sort((e1,e2)-> e2.getValue() - e1.getValue()); 
        // negative: e1 comes first 
        // positive: e2 comes first 
        for(int i = 0;i<Math.min(3,entries.size());i++){
            Map.Entry entry = entries.get(i);
            System.out.printf("%s = %d\n",entry.getKey(),entry.getValue()); 
        }
    }    
}
