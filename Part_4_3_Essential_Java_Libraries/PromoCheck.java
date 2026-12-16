public class PromoCheck {

    public static void main(String[] args) {
        String code = "WATCH30";
        String typed = "  watch30 ".trim().toUpperCase();
        System.out.println("[" + typed + "]");
        System.out.println(code == typed);
        System.out.println(code.equals(typed));
        System.out.println(code == typed.intern());
        var built = new StringBuilder("WATCH").append(30);
        System.out.println(code.equals(built));
        System.out.println(code.equals(built.toString()));
        String joined = "WATCH" + "30";
        String copy = new String("WATCH30");
        System.out.println(code == joined);
        System.out.println(code == copy);
    }
}
