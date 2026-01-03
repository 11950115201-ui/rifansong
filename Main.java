public class PlaylistApp {

    static class Song {
        String title;
        Song next;

        Song(String title) {
            this.title = title;
            this.next = null;
        }
    }

    static class Playlist {
        Song head;

        void addSong(String title) {
            Song newSong = new Song(title);

            if (head == null) {
                head = newSong;
            } else {
                Song current = head;
                while (current.next != null) {
                    current = current.next;
                }
                current.next = newSong;
            }
        }

        void displayPlaylist() {
            Song current = head;
            while (current != null) {
                System.out.println(current.title);
                current = current.next;
            }
        }
    }

    public static void main(String[] args) {
        Playlist playlist = new Playlist();

        playlist.addSong("Hymne Guru");
        playlist.addSong("Indonesia Raya");
        playlist.addSong("Tanah Airku");

        playlist.displayPlaylist();
    }
}
