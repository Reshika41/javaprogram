public class ReverseString {

    public static void main(String[] args) {
        String input = "HelloWorld";
        System.out.println("Reversed String: " + reverseString(input));
    }

    public static String reverseString(String str) {
        if(str==null || str.isEmpty()){
            return str;
        }
        char[] chars = str.toCharArray();
        int left = 0, right = chars.length - 1;

        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        return new String(chars);
    }
}
