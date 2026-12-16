public class CatalogCleaner {

    public static void main(String[] args) {
        String raw = "  the NIGHT archive | s02e05  ";
        String clean = raw.strip();
        System.out.println("[" + raw + "] " + raw.length());
        System.out.println("[" + clean + "] " + clean.length());
        int bar = clean.indexOf('|');
        String show = clean.substring(0, bar).strip().toLowerCase();
        String code = clean.substring(bar + 1).strip().toUpperCase();
        System.out.println("%s [%s]".formatted(show, code));
        String search = "The Night Archive";
        System.out.println(show.equals(search));
        System.out.println(show.equalsIgnoreCase(search));
        String empty = "   ";
        System.out.println(empty.isEmpty() + " " + empty.isBlank());
    }
}
