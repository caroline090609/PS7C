import java.util.ArrayList;

public class Eratosthenes {
   public static void main (String [] args) {
       ArrayList<Integer> primes = prime(100);
       System.out.println(primes);
       
       conject(100);
       
       System.out.println("Primes < 30:");
       System.out.println(prime(30));
       
       conject(100);
       
       ArrayList<Integer> a = new ArrayList<Integer>();
       a.add(9);
       a.add(8);
       a.add(0);
       a.add(1);
       
       ArrayList<Integer> b = new ArrayList<Integer>();
       b.add(2);
       b.add(3);
       b.add(9);
       
       System.out.println(sum(a, b));
       
   }
   
   public static ArrayList<Integer> prime (int n) {
       ArrayList<Integer> nums = new ArrayList();
       int p = 2;
       for (int i = 2; i < n; i++) {
           nums.add(i);
       }
       for (int i = p; i < nums.size(); i++) {
           for (int j = nums.size() - 1; j > 0; j--) {
                if(nums.get(j) % i == 0) {
                    if(nums.get(j) != i) {
                        nums.remove(j);
                    }
                }
           }
        
       }
       return nums;
   }
   
   public static void conject(int even) {
       ArrayList<Integer> primes = prime(even);
       for (int i = 0; i < primes.size(); i++) {
           int rest = even - primes.get(i); 
           if(primes.contains(rest)){
               System.out.println(even + " = " + primes.get(i) + " + " + rest);
               break;
           }
       }
   }
   
   public static ArrayList<Integer> sum (ArrayList<Integer> nums1, ArrayList<Integer> nums2) {
       ArrayList<Integer> sums = new ArrayList();
       int size1 = nums1.size()-1;
       int size2 = nums2.size()-1;
       int big = Math.max(size1, size2);
       int rest = 0;
       while(size1 >= 0 || size2 >=0 || rest > 0) {
           int ans = rest;
           if(size1 >= 0) {
               ans += nums1.get(size1);
               size1--;
           }
           if(size2 >= 0) {
               ans += nums2.get(size2);
               size2--;
           }
           
           if(ans >= 10) {
               sums.add(0, ans - 10);
               rest = 1;
           } else {
               sums.add(0, ans);
               rest = 0;
           }
       }
       return sums;
   } 
}