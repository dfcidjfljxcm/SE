public class Test14 {
    public static void main(String[] args) {
        //回文，例如abcba
//        String str = "abcbaf";

//        char[] chars = new char[str.length()];
//        for (int i = str.length() - 1; i >= 0; i--) {
//            chars[str.length() - i - 1] = str.charAt(i);
//        }
//        String str2 = new String(chars);
//        System.out.println(str2.equals(str));
        //
        int[] arr = {1, 2, 3, 4};//--->[1,2,3,4]
        System.out.println(arrToString(arr));
    }

    public static String arrToString(int[] a) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < a.length; i++) {
            if (i == a.length - 1) {
                sb.append(a[i]);
            } else {
                sb.append(a[i] + " ,");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}