class Video {

    private String videoName;
    private boolean checkout;
    private int rating;

    public Video(String name) {
        videoName = name;
        checkout = false;
        rating = 0;
    }

    public String getName() {
        return videoName;
    }

    public void doCheckout() {
        checkout = true;
    }

    public void doReturn() {
        checkout = false;
    }

    public void receiveRating(int rating) {
        this.rating = rating;
    }

    public int getRating() {
        return rating;
    }

    public boolean getCheckout() {
        return checkout;
    }
}

class VideoStore {

    private Video[] store = new Video[10];
    private int count = 0;

    public void addVideo(String name) {
        store[count++] = new Video(name);
    }

    public void doCheckout(String name) {
        for (int i = 0; i < count; i++) {
            if (store[i].getName().equalsIgnoreCase(name)) {
                store[i].doCheckout();
            }
        }
    }

    public void doReturn(String name) {
        for (int i = 0; i < count; i++) {
            if (store[i].getName().equalsIgnoreCase(name)) {
                store[i].doReturn();
            }
        }
    }

    public void receiveRating(String name, int rating) {
        for (int i = 0; i < count; i++) {
            if (store[i].getName().equalsIgnoreCase(name)) {
                store[i].receiveRating(rating);
            }
        }
    }

    public void listInventory() {
        System.out.println("Video Name\tStatus\tRating");

        for (int i = 0; i < count; i++) {
            System.out.println(
                store[i].getName() + "\t" +
                store[i].getCheckout() + "\t" +
                store[i].getRating()
            );
        }
    }
}

public class Project2 {

    public static void main(String[] args) {

        VideoStore store = new VideoStore();

        store.addVideo("Titanic");
        store.addVideo("Avatar");

        store.doCheckout("Titanic");
        store.receiveRating("Titanic", 4);
        store.receiveRating("Avatar", 5);

        store.listInventory();
    }
}