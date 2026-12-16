public class WatchQueue {

    public static void main(String[] args) {
        String[] titles = {"Pilot", "The Lake", "Night Shift"};
        var queue = new StringBuilder();
        for (String t : titles) {
            queue.append(t).append(" > ");
        }
        System.out.println("[" + queue + "] " + queue.length());
        queue.delete(queue.length() - 3, queue.length());
        queue.insert(0, "Up next: ");
        System.out.println(queue);
        String line = queue.toString();
        queue.replace(0, 7, "Now playing");
        System.out.println(line);
        System.out.println(queue);
        System.out.println(queue.reverse());
    }
}
