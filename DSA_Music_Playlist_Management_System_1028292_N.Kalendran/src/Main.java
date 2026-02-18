import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter playlist name: ");
        String name = sc.nextLine();
        Playlist playlist = new Playlist(name);

        while (true) {
            System.out.println("\n--- Music Playlist Menu ---");
            System.out.println("1. Add Song");
            System.out.println("2. Remove Song");
            System.out.println("3. Move Song");
            System.out.println("4. Display Playlist");
            System.out.println("5. Play Sequentially");
            System.out.println("6. Play Shuffled");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter song title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter artist name: ");
                    String artist = sc.nextLine();
                    System.out.print("Enter duration (in minutes): ");
                    double duration = sc.nextDouble();
                    sc.nextLine();
                    playlist.addSong(new Song(title, artist, duration));
                    break;
                case 2:
                    System.out.print("Enter song title to remove: ");
                    String removeTitle = sc.nextLine();
                    playlist.removeSong(removeTitle);
                    break;
                case 3:
                    System.out.print("Enter song title to move: ");
                    String moveTitle = sc.nextLine();
                    System.out.print("Enter new position: ");
                    int newPosition = sc.nextInt();
                    sc.nextLine();
                    playlist.moveSong(moveTitle, newPosition);
                    break;
                case 4:
                    playlist.displayPlaylist();
                    break;
                case 5:
                    playlist.playSequential();
                    break;
                case 6:
                    playlist.playShuffled();
                    break;
                case 7:
                    System.out.println("Exiting Playlist Manager.");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
