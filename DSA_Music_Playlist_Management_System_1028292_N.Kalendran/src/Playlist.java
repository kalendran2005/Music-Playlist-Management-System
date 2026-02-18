import java.util.*;

public class Playlist {
    private String name;
    private Node head;

    public Playlist(String name) {
        this.name = name;
        this.head = null;
    }

    public void addSong(Song song) {
        Node newNode = new Node(song);
        if (head == null) {
            head = newNode;
        } else {
            Node curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = newNode;
        }
        System.out.println("Added: " + song);
    }

    public void removeSong(String title) {
        if (head == null) {
            System.out.println("Playlist is empty.");
            return;
        }

        if (head.song.getTitle().equalsIgnoreCase(title)) {
            head = head.next;
            System.out.println("Removed: " + title);
            return;
        }

        Node curr = head;
        while (curr.next != null && !curr.next.song.getTitle().equalsIgnoreCase(title)) {
            curr = curr.next;
        }

        if (curr.next != null) {
            curr.next = curr.next.next;
            System.out.println("Removed: " + title);
        } else {
            System.out.println("Song not found.");
        }
    }

    public void moveSong(String title, int newPosition) {
        if (head == null || newPosition < 1) {
            System.out.println("Invalid operation.");
            return;
        }

        Node prev = null, curr = head;
        while (curr != null && !curr.song.getTitle().equalsIgnoreCase(title)) {
            prev = curr;
            curr = curr.next;
        }

        if (curr == null) {
            System.out.println("Song not found.");
            return;
        }


        if (prev == null) {
            head = head.next;
        } else {
            prev.next = curr.next;
        }


        if (newPosition == 1) {
            curr.next = head;
            head = curr;
        } else {
            Node temp = head;
            for (int i = 1; i < newPosition - 1 && temp.next != null; i++) {
                temp = temp.next;
            }
            curr.next = temp.next;
            temp.next = curr;
        }

        System.out.println("Moved song to position " + newPosition);
    }

    public void displayPlaylist() {
        if (head == null) {
            System.out.println("Playlist is empty.");
            return;
        }

        Node curr = head;
        int index = 1;
        System.out.println("Playlist: " + name);
        while (curr != null) {
            System.out.println(index++ + ". " + curr.song);
            curr = curr.next;
        }
    }

    public void playSequential() {
        System.out.println("Playing songs sequentially:");
        Node curr = head;
        while (curr != null) {
            System.out.println("Now playing: " + curr.song);
            curr = curr.next;
        }
    }

    public void playShuffled() {
        List<Song> songs = new ArrayList<>();
        Node curr = head;
        while (curr != null) {
            songs.add(curr.song);
            curr = curr.next;
        }

        Collections.shuffle(songs);
        System.out.println("Playing songs in shuffled order:");
        for (Song s : songs) {
            System.out.println("Now playing: " + s);
        }
    }
}
