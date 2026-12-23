public class Song {

    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays;
    private int likes;
    Song(String title, Artist artist, int seconds){
    this.title = (title == null || title.isBlank()) ? "Untitled" : title ;
    this.artist = (artist == null)? artist = new Artist(null, null, 0) : artist;
    this.seconds = (seconds>=1 && seconds<=3600) ? seconds : 0;
    this.plays = 0;
    this.likes = 0;
    }

    public Artist getArtist() {
        return artist;
    }

    public int getLikes() {

    return likes;
    }

    public int getPlays() {
        return plays;
    }

    public int getSeconds() {
        return seconds;
    }

    public String getTitle() {
        return title;
    }
    public void play(){
        plays++;
    }
    public boolean like(){
        if(plays==likes){
            return false;
        }
        likes++;
        return true;
    }
    public double likeRate(){
        if(plays==0){
            return 0;
        }
        return (double) likes / plays;
    }

    public String duration() {
        if (seconds == 0) {
            return "-:--";
        }
        int m = seconds / 60;
        int s = seconds % 60;
        return String.format("%d:%02d", m, s);
    }
    @Override public String toString(){
       return title + " by " + getArtist() + " [ " + duration() + "] plays: " + plays + ", likes: " + likes;
    }
}
