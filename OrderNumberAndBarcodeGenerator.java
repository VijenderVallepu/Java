import java.util.*;

public class OrderNumberAndBarcodeGenerator {
    public static void main(String[] args) {
        // Input
        String[] allProducts = {"tshirt", "cargos", "Sweatshirt", "covers", "handBags", "denims", "cleaner"};
        String[] cart = {"tshirt", "10-cargos", "#sweatSHirt", "Denims", "chips", "cleaner"};
        
        // Step 1: Data Pre-processing
        List<String> cleanCart = new ArrayList<>();
        Set<String> allProductsSet = new HashSet<>();
        for (String product : allProducts) {
            allProductsSet.add(product.toLowerCase());
        }
        
        for (String item : cart) {
            String cleanItem = item.replaceAll("[^a-zA-Z]", "").toLowerCase();
            if (allProductsSet.contains(cleanItem)) {
                cleanCart.add(cleanItem);
            }
        }

        // Step 2: Generate ORDER_NUMBER
        StringBuilder cartStr = new StringBuilder();
        for (String item : cleanCart) {
            cartStr.append(item);
        }

        String lngStr1 = findLongestUniqueSubstring(cartStr.toString());
        String remainder = cartStr.toString().replaceFirst(lngStr1, "");
        String lngStr2 = findLongestUniqueSubstring(remainder);
        
        String concatStr = lngStr1 + lngStr2;
        StringBuilder concatNumStr = new StringBuilder();
        
        for (char c : concatStr.toCharArray()) {
            concatNumStr.append(c - 'a' + 1);
        }
        
        String numStr = concatNumStr.toString();
        char[] digits = numStr.toCharArray();
        Arrays.sort(digits);
        
        String orderNumber = new StringBuilder(new String(digits))
                .reverse().toString().substring(0, 5);

        // Step 3: Generate BAR_CODE
        Collections.sort(cleanCart);
        List<Integer> modularCart = new ArrayList<>();
        
        for (String item : cleanCart.subList(0, Math.min(5, cleanCart.size()))) {
            int sum = 0;
            for (char c : item.toCharArray()) {
                sum += (c - 'a');
            }
            int modValue = sum % 5;
            modularCart.add(modValue == 0 ? 1 : modValue);
        }
        
        StringBuilder barCode = new StringBuilder();
        for (int mod : modularCart) {
            for (int i = 0; i < mod; i++) {
                barCode.append("|");
            }
            barCode.append(" ");
        }

        // Output
        System.out.println(orderNumber.trim());
        System.out.println(barCode.toString().trim());
    }

    private static String findLongestUniqueSubstring(String s) {
        Map<Character, Integer> seen = new HashMap<>();
        int maxLen = 0, start = 0;
        String result = "";
        
        for (int end = 0; end < s.length(); end++) {
            char current = s.charAt(end);
            if (seen.containsKey(current)) {
                start = Math.max(start, seen.get(current) + 1);
            }
            seen.put(current, end);
            if (maxLen < end - start + 1) {
                maxLen = end - start + 1;
                result = s.substring(start, end + 1);
            }
        }
        return result;
    }
}
