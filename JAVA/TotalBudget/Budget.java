// package TotalBudget;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Budget {

    public static void helper(int numDays,int totalBudget,Map<String,int[]> priceperC,List<Integer> ans,String country,int day,int currentExp,Set<String> ss){
          int[] arr = priceperC.get(country);

    int totalExpense = 0;
    for (int i = day; i < day + numDays && i < arr.length; i++) {
        totalExpense += arr[i];
    }

    int newExp = currentExp + totalExpense;
    if (newExp > totalBudget) {
        return;
    }

    if (day + numDays >= arr.length) {
        ans.add(newExp);
        return;
    }

    for (String s : priceperC.keySet()) {
        if (!ss.contains(s)) {
            ss.add(s);
            helper(numDays, totalBudget, priceperC, ans, s, day + numDays, newExp, ss);
            ss.remove(s);
        }
    }
    }

    public static List<Integer> findAllExp(int numDays,int totalBudget,Map<String,int[]> priceperC){
        List<Integer> ans = new ArrayList<>();
        Set<String> ss=new HashSet<>();
        for(String s:priceperC.keySet()){
            ss.add(s);
            helper(numDays,totalBudget,priceperC,ans,s,0,0,ss);
            ss.remove(s);
        }
        return ans;
    }
    public static void main(String[] args) {
        Map<String, int[]> pricesPerCity = new LinkedHashMap<>();

        pricesPerCity.put("Paris",
                new int[]{10, 20, 50, 80, 100, 20});

        pricesPerCity.put("LA",
                new int[]{90, 10, 40, 90, 12, 11});

        pricesPerCity.put("Amsterdam",
                new int[]{70, 20, 10, 30, 20, 80});

        List<Integer> result = findAllExp(
                2,
                390,
                pricesPerCity
        );

        System.out.println(result);
    }
}
