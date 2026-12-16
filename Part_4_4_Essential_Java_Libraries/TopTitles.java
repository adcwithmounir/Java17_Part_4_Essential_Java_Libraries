import java.util.Arrays;

public class TopTitles {

    public static void main(String[] args) {
        String[] titles = {"Ozark", "Dune", "Loki"};
        Arrays.sort(titles);
        System.out.println(Arrays.toString(titles));
        System.out.println(Arrays.binarySearch(titles, "Loki"));
        System.out.println(Arrays.binarySearch(titles, "Arcane"));
        int[][] views = {{120, 95}, {80}, {60, 70, 90}};
        for (int i = 0; i < views.length; i++) {
            System.out.print(titles[i] + ":");
            for (int count : views[i]) {
                System.out.print(" " + count);
            }
            System.out.println();
        }
        int[] lastWeek = {3, 1, 2};
        int[] thisWeek = {3, 2, 1};
        System.out.println(Arrays.equals(lastWeek, thisWeek));
        System.out.println(Arrays.mismatch(lastWeek, thisWeek));
    }
}
