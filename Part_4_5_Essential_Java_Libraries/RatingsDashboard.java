public class RatingsDashboard {

    public static void main(String[] args) {
        int monday = 1200, tuesday = 950;
        int best = Math.max(monday, tuesday);
        int worst = Math.min(monday, tuesday);
        System.out.println("Best day: " + best + " views");
        System.out.println("Worst day: " + worst + " views");
        double average = 4.35;
        double shown = Math.round(average * 10) / 10.0;
        System.out.println("Rating: " + shown);
        int stars = (int) Math.floor(shown);
        System.out.println("Full stars: " + stars);
        int reviews = 23;
        int pages = (int) Math.ceil(reviews / 10.0);
        System.out.println("Review pages: " + pages);
        long growth = Math.round(1000 * Math.pow(1.1, 2));
        System.out.println("Views in two weeks: " + growth);
    }
}
