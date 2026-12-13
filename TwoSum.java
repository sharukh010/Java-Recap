// Two Sum: given an int array and a target, return the indices of the two numbers that add up to the target. Aim for O(n). Example: [2,7,11,15], target 9 → [0,1].
import java.util.*;

class TwoSum{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = sc.nextInt(); 
        int nums[] = new int[n]; 
        for(int i = 0;i<n;i++){
            nums[i] = sc.nextInt();
            map.put(nums[i],i);
        }
        int sum = sc.nextInt();
        int result[] = {-1,-1}; 
        for(int i = 0;i<nums.length;i++){
            int other = Math.abs(sum-nums[i]);
            if(map.get(other) != null){
                result[0] = i;
                result[1] = map.get(other);
                break;  
            }
        }
        System.out.println("["+result[0]+","+result[1]+"]");
    }
}