public class Main {

    static boolean isStrobogrammatic(String num) {

        HashMap<Character, Character> map = new HashMap<>();

        map.put('0', '0');
        map.put('1', '1');
        map.put('6', '9');
        map.put('8', '8');
        map.put('9', '6');

        int left = 0;
        int right = num.length() - 1;

        while (left <= right) {

            char a = num.charAt(left);
            char b = num.charAt(right);

            // Check if digit has a valid mapping
            if (!map.containsKey(a)) {
                return false;
            }

            // Compare rotated left digit with right digit
            if (map.get(a) != b) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
