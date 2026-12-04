public class StringDemo {
    public static void main(String[] args) {
        String str = "Java";
        StringBuffer sb = new StringBuffer("Java");

        System.out.println("1. String length: " + str.length());
        System.out.println("2. String charAt(2): " + str.charAt(2));
        System.out.println("3. String substring: " + str.substring(1, 3));
        System.out.println("4. String concat: " + str.concat(" Programming"));
        System.out.println("5. String uppercase: " + str.toUpperCase());
        System.out.println("6. String lowercase: " + str.toLowerCase());

        System.out.println("\nStringBuffer methods:");
        System.out.println("7. StringBuffer length: " + sb.length());
        System.out.println("8. StringBuffer capacity: " + sb.capacity());
        sb.append(" Programming");
        System.out.println("9. After append: " + sb);
        sb.insert(4, " is");
        System.out.println("10. After insert: " + sb);
        sb.reverse();
        System.out.println("11. After reverse: " + sb);
        sb.reverse();
        sb.delete(4, 7);
        System.out.println("12. After delete: " + sb);
        sb.replace(0, 4, "Java");
        System.out.println("13. After replace: " + sb);
    }
}
